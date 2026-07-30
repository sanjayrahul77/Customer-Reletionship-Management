<%@ page import="java.util.*,com.college.crm.model.Employee" %>
<%@ include file="WEB-INF/jspf/head.jspf" %>
<%@ include file="WEB-INF/jspf/nav.jspf" %>

<div class="row g-4">
  <div class="col-lg-4">
    <div class="card shadow-sm border-0">
      <div class="card-header bg-white">
        <b>Add Employee</b>
      </div>
      <form class="card-body" method="post" action="employees">
        <input class="form-control mb-2" name="name" placeholder="Name" required>
        <input class="form-control mb-2" name="email" type="email" placeholder="Email" required>
        <input class="form-control mb-2" name="password" type="password" placeholder="Password" required>
        <select class="form-select mb-3" name="role">
          <option value="EMPLOYEE">Employee</option>
          <option value="ADMIN">Admin</option>
        </select>
        <button class="btn btn-primary w-100">Add Employee</button>
      </form>
    </div>
  </div>

  <div class="col-lg-8">
    <h3>Employees</h3>
    <div class="card shadow-sm border-0 table-responsive">
      <table class="table mb-0">
        <thead>
          <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Role</th>
            <th>Action</th>
          </tr>
        </thead>
        <tbody>
          <% 
            List<Employee> employees = (List<Employee>) request.getAttribute("employees");
            if (employees != null) {
              for (Employee e : employees) { 
          %>
            <tr>
              <td><%= e.getEmployeeId() %></td>
              <td><%= e.getName() %></td>
              <td><%= e.getEmail() %></td>
              <td><span class="badge text-bg-secondary"><%= e.getRole() %></span></td>
              <td>
                <a class="btn btn-sm btn-outline-danger" data-confirm="Delete employee?" href="employees?action=delete&id=<%= e.getEmployeeId() %>">Delete</a>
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
