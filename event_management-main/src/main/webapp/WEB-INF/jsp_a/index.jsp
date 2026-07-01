<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">

<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>EventBridge - Dashboard</title>
  <link rel="stylesheet"
        href="${pageContext.request.contextPath}/css_a/styles.css?v=1" />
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
        <nav class="side-nav"><a class="nav-link active" href="${pageContext.request.contextPath}/admin/dashboard">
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
          <a class="nav-link " href="${pageContext.request.contextPath}/admin/payments">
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
          <h1>Admin Dashboard</h1>
          <p>Monitor bookings, payments, users, and venue activity from one place.</p>
        </div>
      </section>

      <section class="stats-grid">
        <article class="stat-card">
          <div class="stat-icon"><img src="<%= request.getContextPath() %>/assets_a/stat-users.png" alt=""></div>
          <p>Total Users</p>
          <h3>${userCount}</h3>
        </article>
        <article class="stat-card">
          <div class="stat-icon"><img src="<%= request.getContextPath() %>/assets_a/stat-venues.png" alt=""></div>
          <p>Total Venues</p>
          <h3>${venueCount}</h3>
        </article>
        <article class="stat-card">
          <div class="stat-icon"><img src="<%= request.getContextPath() %>/assets_a/stat-bookings.png" alt=""></div>
          <p>Total Bookings</p>
          <h3>${bookingCount}</h3>
        </article>
        <article class="stat-card">
          <div class="stat-icon"><img src="<%= request.getContextPath() %>/assets_a/stat-revenue.png" alt=""></div>
          <p>Revenue Trend</p>
          <h3>Rs. ${revenueTrend}</h3>
        </article>
      </section>

      <section class="content-grid">
        <section class="panel large-panel">
          <div class="panel-head">
            <h3>Recent Bookings</h3>
            <a class="link-action" href="${pageContext.request.contextPath}/admin/bookings">View All</a>
          </div>
          <div class="table-head bookings-head">
            <div>BOOKING ID</div>
            <div>THEME NAME</div>
            <div>EVENT TYPE</div>
            <div>DATE</div>
            <div>STATUS</div>
          </div>
          <div class="table-body">
              <c:forEach var="b" items="${recentBookings}">
                  <article class="table-row bookings-row">
                      <strong class="id">#BK-${b.bookingId}</strong>
                      <div class="cell">${b.themeName}</div>
                      <div class="cell">${b.eventType}</div>
                      <div class="cell">${b.bookingDate}</div>
                      <div class="cell"><span class="badge orange">${b.bookingStatus}</span></div>
                  </article>
              </c:forEach>
          </div>
        </section>

        <aside class="panel side-panel">
          <div class="panel-head">
            <h3>Recent Payments</h3>
            <a class="link-action" href="${pageContext.request.contextPath}/admin/payments">View All</a>
          </div>
          <div class="payment-stack">
              <c:forEach var="p" items="${recentPayments}">
                  <article class="payment-card">
                      <div class="payment-top">
                          <span>#PY-${p.paymentId}</span>
                          <strong>${p.paymentStatus}</strong>
                      </div>
                      <p>Expense ID: #EXP-${p.expenseId}</p>
                      <div class="payment-bottom">
                          <h4>Rs. ${p.amountPaid}</h4>
                          <span>${p.paymentDate}</span>
                      </div>
                  </article>
              </c:forEach>
          </div>
        </aside>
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