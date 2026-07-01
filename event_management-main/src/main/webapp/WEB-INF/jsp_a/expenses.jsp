<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">

<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>EventBridge - Expenses</title>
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
          <a class="nav-link active" href="${pageContext.request.contextPath}/admin/expenses">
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

        <form class="searchbar" method="get">
            <span class="search-icon"></span>
            <input type="text"
                   name="search"
                   value="${param.search}"
                   placeholder="Search Expenses...">
        </form>

        <a href="${pageContext.request.contextPath}/admin/services"
           class="btn btn-primary"
           style="text-decoration:none;">
            See Service
        </a>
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
          <h1>Expenses</h1>
          <p>Manage financial records and operational overhead.</p>
        </div>
        <div class="head-actions">
          <div class="summary-card">
            <div class="icon-wrap"><img src="<%= request.getContextPath() %>/assets_a/icon-exp.png" alt=""></div>
            <div><small>TOTAL EXPENSES</small><strong>Rs. ${expenseTotal}</strong></div>
          </div>
        </div>
      </section>

      <section class="table-card">
        <div class="table-head expenses-head">
          <div>EXPENSE ID</div>
          <div>BOOKING ID</div>
          <div>CATEGORY</div>
          <div>AMOUNT</div>
          <div>DATE</div>
          <div>ACTION</div>
        </div>
        <div class="table-body">
            <c:forEach var="e" items="${expenses}">
                <article class="table-row expenses-row">
                    <strong class="id">#EXP-${e.expenseId}</strong>
                    <div class="cell">#BK-${e.bookingId}</div>
                    <div class="cell">${e.expenseCategory}</div>
                    <div class="cell">Rs. ${e.amount}</div>
                    <div class="cell">${e.expenseDate}</div>

                    <div class="cell action-btn-group">
                        <a class="delete-action-btn"
                           onclick="return confirm('Delete expense?')"
                           href="${pageContext.request.contextPath}/admin/expenses?action=delete&id=${e.expenseId}">
                            Delete
                        </a>


                        <button type="button"
                                class="view-action-btn"
                                onclick="toggleExpenseDescription('${e.expenseId}')">
                            i
                        </button>
                    </div>
                </article>

                <div class="expense-description-row"
                     id="expense-desc-${e.expenseId}">
                    <strong>Description:</strong>
                    <span>
                        <c:out value="${e.description}" default="No description provided."/>
                    </span>
                </div>
            </c:forEach>

            <c:if test="${empty expenses}">
                <article class="table-row expenses-row">
                    <div class="cell">No expenses found.</div>
                </article>
            </c:if>
        </div>
        <div class="table-foot">
          <div class="total" id="usersTotal">Total entries: <span>${expenseCount}</span></div>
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

<script>
    function toggleExpenseDescription(id) {
        const row = document.getElementById("expense-desc-" + id);

        if (row) {
            row.classList.toggle("show");
        }
    }
</script>

</body>

</html>