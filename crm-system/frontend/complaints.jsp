<%@ page import="java.util.*,com.college.crm.model.*" %>
<%@ include file="WEB-INF/jspf/head.jspf" %>
<%@ include file="WEB-INF/jspf/nav.jspf" %>

<div class="row g-4">
  <div class="col-lg-4">
    <div class="card shadow-sm border-0">
      <div class="card-header bg-white">
        <b>New Complaint</b>
      </div>
      <form class="card-body" method="post" action="complaints">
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
        
        <textarea class="form-control mb-3" name="description" required placeholder="Complaint description"></textarea>
        
        <select class="form-select mb-3" name="status">
          <option>Pending</option>
          <option>In Progress</option>
          <option>Resolved</option>
        </select>
        
        <button class="btn btn-primary w-100">Save Complaint</button>
      </form>
    </div>
  </div>

  <div class="col-lg-8">
    <h3>Complaints</h3>
    <div class="card shadow-sm border-0 table-responsive">
      <table class="table mb-0">
        <thead>
          <tr>
            <th>ID</th>
            <th>Customer</th>
            <th>Description</th>
            <th>Status</th>
            <th>Action</th>
          </tr>
        </thead>
        <tbody>
          <% 
            List<Complaint> complaints = (List<Complaint>) request.getAttribute("complaints");
            if (complaints != null) {
              for (Complaint c : complaints) { 
          %>
            <tr>
              <td><%= c.getComplaintId() %></td>
              <td><%= c.getCustomerName() %></td>
              <td><%= c.getComplaintDescription() %></td>
              <td>
                <span class="badge text-bg-<%= c.getStatus().equals("Resolved") ? "success" : c.getStatus().equals("Pending") ? "warning" : "info" %>">
                  <%= c.getStatus() %>
                </span>
              </td>
              <td>
                <a class="btn btn-sm btn-outline-danger" data-confirm="Delete complaint?" href="complaints?action=delete&id=<%= c.getComplaintId() %>">Delete</a>
              </td>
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
