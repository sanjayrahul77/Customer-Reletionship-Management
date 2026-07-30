<%@ page import="java.util.*,com.college.crm.model.Customer" %>
<%@ include file="WEB-INF/jspf/head.jspf" %>
<%@ include file="WEB-INF/jspf/nav.jspf" %>

<% Customer edit = (Customer) request.getAttribute("editCustomer"); %>

<div class="d-flex justify-content-between align-items-center mb-3">
  <h3>Customers</h3>
  <button class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#customerModal">Add Customer</button>
</div>

<form class="input-group mb-3" method="get">
  <input class="form-control" name="search" value="<%= request.getParameter("search") == null ? "" : request.getParameter("search") %>" placeholder="Search name, email, or phone">
  <button class="btn btn-outline-primary">Search</button>
</form>

<div class="card shadow-sm border-0 table-responsive">
  <table class="table table-hover mb-0">
    <thead>
      <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Email</th>
        <th>Phone</th>
        <th>Location</th>
        <th>Actions</th>
      </tr>
    </thead>
    <tbody>
      <% 
        List<Customer> customers = (List<Customer>) request.getAttribute("customers");
        if (customers != null) {
          for (Customer c : customers) {
      %>
        <tr>
          <td><%= c.getCustomerId() %></td>
          <td><%= c.getName() %></td>
          <td><%= c.getEmail() %></td>
          <td><%= c.getPhone() %></td>
          <td><%= c.getCity() %>, <%= c.getState() %></td>
          <td>
            <a class="btn btn-sm btn-outline-primary" href="customers?action=edit&id=<%= c.getCustomerId() %>">Edit</a>
            <a class="btn btn-sm btn-outline-danger" data-confirm="Delete this customer?" href="customers?action=delete&id=<%= c.getCustomerId() %>">Delete</a>
          </td>
        </tr>
      <% 
          }
        }
      %>
    </tbody>
  </table>
</div>

<div class="modal fade" id="customerModal">
  <div class="modal-dialog">
    <form class="modal-content" method="post" action="customers">
      <div class="modal-header">
        <h5><%= edit == null ? "Add" : "Edit" %> Customer</h5>
        <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
      </div>
      <div class="modal-body">
        <input type="hidden" name="id" value="<%= edit == null ? "" : edit.getCustomerId() %>">
        <input class="form-control mb-2" name="name" required placeholder="Full name" value="<%= edit == null ? "" : edit.getName() %>">
        <input class="form-control mb-2" name="email" required type="email" placeholder="Email" value="<%= edit == null ? "" : edit.getEmail() %>">
        <input class="form-control mb-2" name="phone" required placeholder="Phone" value="<%= edit == null ? "" : edit.getPhone() %>">
        <input class="form-control mb-2" name="address" placeholder="Address" value="<%= edit == null ? "" : edit.getAddress() %>">
        <div class="row">
          <div class="col">
            <input class="form-control" name="city" required placeholder="City" value="<%= edit == null ? "" : edit.getCity() %>">
          </div>
          <div class="col">
            <input class="form-control" name="state" required placeholder="State" value="<%= edit == null ? "" : edit.getState() %>">
          </div>
        </div>
      </div>
      <div class="modal-footer">
        <button class="btn btn-primary">Save Customer</button>
      </div>
    </form>
  </div>
</div>

<% if (edit != null) { %>
  <script>
    window.addEventListener('load', () => new bootstrap.Modal('#customerModal').show());
  </script>
<% } %>

<%@ include file="WEB-INF/jspf/footer.jspf" %>
