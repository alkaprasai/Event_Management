<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>EventBridge - Venues</title>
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
            <a class="brand" href="${pageContext.request.contextPath}/admin/dashboard">
                <img src="${pageContext.request.contextPath}/assets_a/logo-eventbridge.png" alt="EventBridge logo">
            </a>

            <nav class="side-nav">
                <a class="nav-link" href="${pageContext.request.contextPath}/admin/dashboard">
                    <img src="${pageContext.request.contextPath}/assets_a/nav-dashboard-active.png" alt="">
                    <span>Dashboard</span>
                </a>

                <a class="nav-link" href="${pageContext.request.contextPath}/admin/users">
                    <img src="${pageContext.request.contextPath}/assets_a/nav-users.png" alt="">
                    <span>Users</span>
                </a>

                <a class="nav-link active" href="${pageContext.request.contextPath}/admin/venues">
                    <img src="${pageContext.request.contextPath}/assets_a/nav-venues.png" alt="">
                    <span>Venues</span>
                </a>

                <a class="nav-link" href="${pageContext.request.contextPath}/admin/bookings">
                    <img src="${pageContext.request.contextPath}/assets_a/nav-bookings.png" alt="">
                    <span>Bookings</span>
                </a>

                <a class="nav-link" href="${pageContext.request.contextPath}/admin/expenses">
                    <img src="${pageContext.request.contextPath}/assets_a/nav-expenses.png" alt="">
                    <span>Expenses</span>
                </a>

                <a class="nav-link" href="${pageContext.request.contextPath}/admin/payments">
                    <img src="${pageContext.request.contextPath}/assets_a/nav-payments.png" alt="">
                    <span>Payments</span>
                </a>

                <a class="nav-link" href="${pageContext.request.contextPath}/admin/profile">
                    <img src="${pageContext.request.contextPath}/assets_a/nav-profile.png" alt="">
                    <span>Profile</span>
                </a>
            </nav>
        </div>

        <a class="logout-link" href="${pageContext.request.contextPath}/admin/logout">
            <img src="${pageContext.request.contextPath}/assets_a/nav-logout.png" alt="">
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
                       placeholder="Search Venues...">
            </form>
            <a href="${pageContext.request.contextPath}/admin/venue-form"
               class="btn btn-primary"
               style="text-decoration:none;">
                Add Venue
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
                <h1>Venues</h1>
                <p>Add, update, delete and view venue records.</p>
            </div>

            <div class="head-actions">
                <div class="summary-card">
                    <div class="icon-wrap">
                        <img src="${pageContext.request.contextPath}/assets_a/icon-venues-card.png" alt="">
                    </div>
                    <div>
                        <small>TOTAL VENUES</small>
                        <strong>${venueCount}</strong>
                    </div>
                </div>
            </div>
        </section>

        <section class="table-card">
            <div class="table-head venues-head">
                <div>VENUE ID</div>
                <div>TYPE</div>
                <div>VENUE NAME</div>
                <div>LOCATION</div>
                <div>CAPACITY</div>
                <div>CHARGE</div>
                <div>ACTION</div>
            </div>

            <div class="table-body">

                <c:forEach var="v" items="${venues}">
                    <article class="table-row venues-row">
                        <strong class="id">#VN-${v.venueId}</strong>
                        <div class="cell">${v.venueType}</div>
                        <div class="cell">${v.venueName}</div>
                        <div class="cell">${v.venueLocation}</div>
                        <div class="cell">${v.capacity}</div>
                        <div class="cell">NPR ${v.venueCharge}</div>
                        <div class="action-btn-group">

                            <a class="edit-action-btn"
                               href="${pageContext.request.contextPath}/admin/venue-form?id=${v.venueId}">
                                Edit
                            </a>

                            <a class="delete-action-btn"
                               onclick="return confirm('Delete venue ${v.venueName}?')"
                               href="${pageContext.request.contextPath}/admin/venues?action=delete&id=${v.venueId}">
                                Delete
                            </a>

                        </div>
                    </article>
                </c:forEach>

                <c:if test="${empty venues}">
                    <article class="table-row venues-row">
                        <div class="cell">No venues found.</div>
                    </article>
                </c:if>

            </div>

            <div class="table-foot">
                <div class="total">Total venues: <span>${venueCount}</span></div>
            </div>
        </section>

    </main>
</div>
</body>
</html>