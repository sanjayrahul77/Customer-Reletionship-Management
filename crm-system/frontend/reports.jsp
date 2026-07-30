<%@ include file="WEB-INF/jspf/head.jspf" %>
<%@ include file="WEB-INF/jspf/nav.jspf" %>

<h3 class="mb-4">Reports</h3>

<div class="row g-3">
  <div class="col-md-6 col-xl-3">
    <div class="stat-card primary">
      <span>Total Customers</span>
      <strong>${customers}</strong>
    </div>
  </div>
  <div class="col-md-6 col-xl-3">
    <div class="stat-card success">
      <span>Total Sales</span>
      <strong>${sales}</strong>
    </div>
  </div>
  <div class="col-md-6 col-xl-3">
    <div class="stat-card warning">
      <span>Sales Revenue</span>
      <strong>₹${revenue}</strong>
    </div>
  </div>
  <div class="col-md-6 col-xl-3">
    <div class="stat-card danger">
      <span>Pending Complaints</span>
      <strong>${pending}</strong>
    </div>
  </div>
</div>

<div class="card shadow-sm border-0 mt-4">
  <div class="card-body">
    <h5>Report Notes</h5>
    <p class="mb-0">These live summaries are generated from customer, sales, and complaint records. Use your browser’s print option to save this report as PDF.</p>
  </div>
</div>

<%@ include file="WEB-INF/jspf/footer.jspf" %>
