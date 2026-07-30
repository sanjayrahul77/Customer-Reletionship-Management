<%@ page contentType="text/html;charset=UTF-8" %>
<%
  String flash = (String) session.getAttribute("flash");
  session.removeAttribute("flash");
%>
<!doctype html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>CRM Login</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="css/style.css">
</head>
<body class="login-page">
  <form class="login-card shadow" action="login" method="post" onsubmit="return validateLogin(this)">
    <h2 class="text-primary text-center mb-1">CRM System</h2>
    <p class="text-center text-muted mb-4">Sign in to continue</p>
    
    <% if (flash != null) { %>
      <div class="alert alert-danger"><%= flash %></div>
    <% } %>
    
    <label class="form-label">Email</label>
    <input class="form-control mb-3" name="email" type="email" required placeholder="admin@crm.com">
    
    <label class="form-label">Password</label>
    <input class="form-control mb-4" name="password" type="password" required placeholder="Enter password">
    
    <button class="btn btn-primary w-100">Login</button>
    <p class="small text-muted mt-3 mb-0">Starter admin: admin@crm.com / Admin@123</p>
  </form>
  
  <script src="js/app.js"></script>
</body>
</html>
