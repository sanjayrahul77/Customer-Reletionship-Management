<%@ page import="java.util.*,com.college.crm.model.*" %>
<%@ include file="WEB-INF/jspf/head.jspf" %>
<%@ include file="WEB-INF/jspf/nav.jspf" %>

<div class="row g-4">
  <div class="col-lg-4">
    <div class="card shadow-sm border-0">
      <div class="card-header bg-white">
        <b>Create Sale</b>
      </div>
      <form class="card-body" method="post" action="sales">
        <label class="form-label">Customer</label>
        <select class="form-select mb-3" name="customerId" required>
          <option value="">Select customer</option>
          <% 
            List<Customer> customers = (List<Customer>) request.getAttribute("customers");
            if (customers != null) {
              for (Customer c : customers) { 
          %>
            <option value="<%= c.getCustomerId() %>"><%= c.getName() %></option>
          <% 
              }
            } 
          %>
        </select>
        
        <label class="form-label">Product</label>
        <select class="form-select mb-3" name="productId" required>
          <option value="">Select product</option>
          <% 
            List<Product> products = (List<Product>) request.getAttribute("products");
            if (products != null) {
              for (Product p : products) { 
          %>
            <option value="<%= p.getProductId() %>">
              <%= p.getProductName() %> — ₹<%= p.getPrice() %> (stock: <%= p.getStockQuantity() %>)
            </option>
          <% 
              }
            } 
          %>
        </select>
        
        <label class="form-label">Quantity</label>
        <input class="form-control mb-3" name="quantity" min="1" type="number" required>
        
        <button class="btn btn-primary w-100">Create Sale</button>
      </form>
    </div>
  </div>

  <div class="col-lg-8">
    <h3>Sales History</h3>
    <div class="card shadow-sm border-0 table-responsive">
      <table class="table mb-0">
        <thead>
          <tr>
            <th>ID</th>
            <th>Customer</th>
            <th>Product</th>
            <th>Qty</th>
            <th>Total</th>
            <th>Date</th>
          </tr>
        </thead>
        <tbody>
          <% 
            List<Sale> sales = (List<Sale>) request.getAttribute("sales");
            if (sales != null) {
              for (Sale s : sales) { 
          %>
            <tr>
              <td><%= s.getSaleId() %></td>
              <td><%= s.getCustomerName() %></td>
              <td><%= s.getProductName() %></td>
              <td><%= s.getQuantity() %></td>
              <td>₹<%= s.getTotalPrice() %></td>
              <td><%= s.getSaleDate() %></td>
            </tr>
          <% 
              }
            } 
          %>
        </tbody>
      </table>
    </div>
  </div>
</div>

<%@ include file="WEB-INF/jspf/footer.jspf" %>
