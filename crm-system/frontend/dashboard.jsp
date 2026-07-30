<%@ page import="java.util.*,com.college.crm.model.Customer" %>
<%@ include file="WEB-INF/jspf/head.jspf" %>
<%@ include file="WEB-INF/jspf/nav.jspf" %>

<h3 class="mb-4">Dashboard</h3>

<div class="row g-3 mb-4">
  <div class="col-md-6 col-xl-3">
    <div class="stat-card primary">
      <span>Total Customers</span>
      <strong>${customerCount}</strong>
      <i class="bi bi-people"></i>
    </div>
  </div>
  <div class="col-md-6 col-xl-3">
    <div class="stat-card success">
      <span>Total Products</span>
      <strong>${productCount}</strong>
      <i class="bi bi-box"></i>
    </div>
  </div>
  <div class="col-md-6 col-xl-3">
    <div class="stat-card warning">
      <span>Total Sales</span>
      <strong>${saleCount}</strong>
      <i class="bi bi-cart"></i>
    </div>
  </div>
  <div class="col-md-6 col-xl-3">
    <div class="stat-card danger">
      <span>Pending Complaints</span>
      <strong>${pendingCount}</strong>
      <i class="bi bi-exclamation-circle"></i>
    </div>
  </div>
</div>

<div class="card shadow-sm border-0">
  <div class="card-header bg-white">
    <b>Recent Customers</b>
    <span class="float-end">Revenue: ₹${salesTotal}</span>
  </div>
  <div class="table-responsive">
    <table class="table mb-0">
      <thead>
        <tr>
          <th>ID</th>
          <th>Name</th>
          <th>Email</th>
          <th>Phone</th>
          <th>City</th>
        </tr>
      </thead>
      <tbody>
        <% 
          List<Customer> recentCustomers = (List<Customer>) request.getAttribute("recentCustomers");
          if (recentCustomers != null) {
            for (Customer c : recentCustomers) { 
        %>
          <tr>
            <td><%= c.getCustomerId() %></td>
            <td><%= c.getName() %></td>
            <td><%= c.getEmail() %></td>
            <td><%= c.getPhone() %></td>
            <td><%= c.getCity() %></td>
          </tr>
        <% 
            }
          } 
        %>
      </tbody>
    </table>
  </div>
</div>

<%@ include file="WEB-INF/jspf/footer.jspf" %>
