<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">

<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>EventBridge - Payments</title>
  <link rel="stylesheet"
        href="${pageContext.request.contextPath}/css_a/styles.css?v=2" />
</head>

<body>
<input type="checkbox" id="adminMenuToggle" class="admin-menu-toggle">

<label for="adminMenuToggle" class="admin-menu-btn" aria-label="Open admin menu">
    <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
        <path d="M4 18L20 18" stroke="#000000" stroke-width="2" stroke-linecap="round"></path>
        <path d="M4 12L20 12" stroke="#000000" stroke-width="2" stroke-linecap="round"></path>
        <path d="M4 6L20 6" stroke="#000000" stroke-width="2" stroke-linecap="round"></path>
    </svg>
</label>

<label for="adminMenuToggle" class="admin-menu-overlay"></label>

  <div class="app-shell">
    <aside class="sidebar">
      <div class="sidebar-top">
        <a class="brand" href="${pageContext.request.contextPath}/admin/dashboard"><img src="<%= request.getContextPath() %>/assets_a/logo-eventbridge.png" alt="EventBridge logo"></a>
        <nav class="side-nav"><a class="nav-link " href="${pageContext.request.contextPath}/admin/dashboard">
            <img src="<%= request.getContextPath() %>/assets_a/nav-dashboard-active.png" alt="">
            <span>Dashboard</span>
          </a>
          <a class="nav-link " href="${pageContext.request.contextPath}/admin/users">
            <img src="<%= request.getContextPath() %>/assets_a/nav-users.png" alt="">
            <span>Users</span>
          </a>
          <a class="nav-link " href="${pageContext.request.contextPath}/admin/venues">
            <img src="<%= request.getContextPath() %>/assets_a/nav-venues.png" alt="">
            <span>Venues</span>
          </a>
          <a class="nav-link " href="${pageContext.request.contextPath}/admin/bookings">
            <img src="<%= request.getContextPath() %>/assets_a/nav-bookings.png" alt="">
            <span>Bookings</span>
          </a>
          <a class="nav-link " href="${pageContext.request.contextPath}/admin/expenses">
            <img src="<%= request.getContextPath() %>/assets_a/nav-expenses.png" alt="">
            <span>Expenses</span>
          </a>
          <a class="nav-link active" href="${pageContext.request.contextPath}/admin/payments">
            <img src="<%= request.getContextPath() %>/assets_a/nav-payments.png" alt="">
            <span>Payments</span>
          </a>
          <a class="nav-link " href="${pageContext.request.contextPath}/admin/profile">
            <img src="<%= request.getContextPath() %>/assets_a/nav-profile.png" alt="">
            <span>Profile</span>
          </a>
        </nav>
      </div>
      <a class="logout-link" href="${pageContext.request.contextPath}/admin/logout">
        <img src="<%= request.getContextPath() %>/assets_a/nav-logout.png" alt="">
        <span>Logout</span>
      </a>
    </aside>

    <main class="main">
      <header class="topbar">
        <div></div>
        <div class="topbar-right">
          <a class="admin-chip" href="${pageContext.request.contextPath}/admin/profile">
              <span>Admin</span>

              <img src="${pageContext.request.contextPath}/${sessionScope.admin.profilePic}"
                   alt="Admin avatar"
                   style="border-radius:10px;"
                   onerror="this.src='${pageContext.request.contextPath}/assets_a/avatar-admin.png'">
          </a>
        </div>
      </header>



      <section class="page-header">
        <div class="page-title">
          <h1>Payments</h1>
          <p>Review transaction records, payment methods, and current statuses.</p>
        </div>
        <a class="btn btn-primary"
           href="${pageContext.request.contextPath}/admin/payments?action=downloadCsv">
            Download CSV
        </a>

      </section>

      <section class="metrics-row">
        <article class="metric-banner">
          <div class="metric-top">
            <h3>Revenue Trend</h3>
            <img src="<%= request.getContextPath() %>/assets_a/icon-trend.png" alt="" style="width:26px;height:26px;object-fit:contain">
          </div>
          <div class="metric-value">Rs. ${revenueTrend}</div>
          <div class="metric-sub">
            <span>Total Revenue of EventBridge. Expense Deducted</span>
          </div>
        </article>
      </section>

      <section class="table-card">
        <div class="table-head payments-head">
          <div>PAYMENT ID</div>
          <div>EXPENSE ID</div>
          <div>AMOUNT</div>
          <div>PAYMENT METHOD</div>
          <div>PAYMENT DATE</div>
          <div>STATUS</div>
          <div>ACTION</div>
        </div>
        <div class="table-body">
            <c:forEach var="p" items="${payments}">
                <article class="table-row payments-row">
                    <strong class="id">#PY-${p.paymentId}</strong>
                    <div class="cell">#EXP-${p.expenseId}</div>
                    <div class="cell">Rs. ${p.amountPaid}</div>
                    <div class="cell">${p.paymentMethod}</div>
                    <div class="cell">${p.paymentDate}</div>
                    <div class="cell">${p.paymentStatus}</div>
                    <div class="action-btn-group">

                        <a class="delete-action-btn"
                           onclick="return confirm('Delete payment?')"
                           href="${pageContext.request.contextPath}/admin/payments?action=delete&id=${p.paymentId}">
                            Delete
                        </a>

                    </div>
                </article>
            </c:forEach>

            <c:if test="${empty payments}">
                <article class="table-row payments-row">
                    <div class="cell">No payments found.</div>
                </article>
            </c:if>
        </div>
        <div class="table-foot">
          <div class="total" id="usersTotal">Total entries: <span>${paymentCount}</span></div>
        </div>
      </section>

    </main>
  </div>

  <div class="modal-backdrop" id="modalBackdrop">
    <div class="modal">
      <div class="modal-head">
        <h3 id="modalTitle">Edit record</h3>
        <button class="close-btn" id="modalClose" type="button">✕</button>
      </div>
      <div class="modal-body" id="modalContent"></div>
      <div class="modal-foot">
        <button class="btn btn-light" type="button">Cancel</button>
        <button class="btn btn-primary" id="modalSubmit" type="button">Save</button>
      </div>
    </div>
  </div>

</body>

</html>