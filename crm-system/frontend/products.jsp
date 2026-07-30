<%@ page import="java.util.*,com.college.crm.model.Product" %>
<%@ include file="WEB-INF/jspf/head.jspf" %>
<%@ include file="WEB-INF/jspf/nav.jspf" %>

<% Product edit = (Product) request.getAttribute("editProduct"); %>

<div class="d-flex justify-content-between mb-3">
  <h3>Products</h3>
  <button class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#productModal">Add Product</button>
</div>

<form class="input-group mb-3">
  <input class="form-control" name="search" placeholder="Search product or category">
  <button class="btn btn-outline-primary">Search</button>
</form>

<div class="card shadow-sm border-0 table-responsive">
  <table class="table table-hover mb-0">
    <thead>
      <tr>
        <th>ID</th>
        <th>Product</th>
        <th>Category</th>
        <th>Price</th>
        <th>Stock</th>
        <th>Actions</th>
      </tr>
    </thead>
    <tbody>
      <% 
        List<Product> products = (List<Product>) request.getAttribute("products");
        if (products != null) {
          for (Product x : products) {
      %>
        <tr>
          <td><%= x.getProductId() %></td>
          <td><%= x.getProductName() %></td>
          <td><%= x.getCategory() %></td>
          <td>₹<%= x.getPrice() %></td>
          <td>
            <span class="badge text-bg-<%= x.getStockQuantity() > 0 ? "success" : "danger" %>">
              <%= x.getStockQuantity() %>
            </span>
          </td>
          <td>
            <a class="btn btn-sm btn-outline-primary" href="products?action=edit&id=<%= x.getProductId() %>">Edit</a>
            <a class="btn btn-sm btn-outline-danger" data-confirm="Delete this product?" href="products?action=delete&id=<%= x.getProductId() %>">Delete</a>
          </td>
        </tr>
      <% 
          }
        }
      %>
    </tbody>
  </table>
</div>

<div class="modal fade" id="productModal">
  <div class="modal-dialog">
    <form class="modal-content" method="post" action="products">
      <div class="modal-header">
        <h5><%= edit == null ? "Add" : "Edit" %> Product</h5>
        <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
      </div>
      <div class="modal-body">
        <input type="hidden" name="id" value="<%= edit == null ? "" : edit.getProductId() %>">
        <input class="form-control mb-2" name="productName" required placeholder="Product name" value="<%= edit == null ? "" : edit.getProductName() %>">
        <input class="form-control mb-2" name="category" required placeholder="Category" value="<%= edit == null ? "" : edit.getCategory() %>">
        <input class="form-control mb-2" name="price" required min="0" step="0.01" type="number" placeholder="Price" value="<%= edit == null ? "" : edit.getPrice() %>">
        <input class="form-control" name="stock" required min="0" type="number" placeholder="Stock quantity" value="<%= edit == null ? "" : edit.getStockQuantity() %>">
      </div>
      <div class="modal-footer">
        <button class="btn btn-primary">Save Product</button>
      </div>
    </form>
  </div>
</div>

<% if (edit != null) { %>
  <script>
    window.addEventListener('load', () => new bootstrap.Modal('#productModal').show());
  </script>
<% } %>

<%@ include file="WEB-INF/jspf/footer.jspf" %>
