<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>EventBridge - Services</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css_a/styles.css?v=2">
</head>

<body>

<div class="app-shell">

    <aside class="sidebar">
        <div class="sidebar-top">

            <a class="brand" href="${pageContext.request.contextPath}/admin/dashboard">
                <img src="${pageContext.request.contextPath}/assets_a/logo-eventbridge.png"
                     alt="EventBridge logo">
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

                <a class="nav-link" href="${pageContext.request.contextPath}/admin/venues">
                    <img src="${pageContext.request.contextPath}/assets_a/nav-venues.png" alt="">
                    <span>Venues</span>
                </a>

                <a class="nav-link" href="${pageContext.request.contextPath}/admin/bookings">
                    <img src="${pageContext.request.contextPath}/assets_a/nav-bookings.png" alt="">
                    <span>Bookings</span>
                </a>

                <a class="nav-link active" href="${pageContext.request.contextPath}/admin/expenses">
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
            <form class="searchbar" method="get" action="${pageContext.request.contextPath}/admin/services">
                <span class="search-icon"></span>
                <input type="text"
                       name="search"
                       value="${search}"
                       placeholder="Search services...">
            </form>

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
                <h1>Services</h1>
                <p>Add and edit services shown in the user Book Now page.</p>
            </div>

            <div class="head-actions">
                <a href="${pageContext.request.contextPath}/admin/expenses"
                   class="btn btn-light">
                    Back to Expenses
                </a>
            </div>
        </section>

        <section class="service-form-card">
            <h3>
                <c:choose>
                    <c:when test="${not empty service}">Edit Service</c:when>
                    <c:otherwise>Add New Service</c:otherwise>
                </c:choose>
            </h3>

            <form method="post"
                  action="${pageContext.request.contextPath}/admin/services"
                  class="service-form-grid">

                <input type="hidden" name="serviceId" value="${service.serviceId}">

                <div class="form-field">
                    <label>Service Name</label>
                    <input type="text"
                           name="serviceName"
                           value="${service.serviceName}"
                           placeholder="Decoration..."
                           required>
                </div>

                <div class="form-field">
                    <label>Price</label>
                    <input type="number"
                           name="price"
                           value="${service.price}"
                           min="500"
                           step="500"
                           placeholder="5000"
                           required>
                </div>

                <div class="service-form-actions">
                    <button type="submit" class="btn btn-primary">
                        <c:choose>
                            <c:when test="${not empty service}">Update Service</c:when>
                            <c:otherwise>Add Service</c:otherwise>
                        </c:choose>
                    </button>

                    <c:if test="${not empty service}">
                        <a href="${pageContext.request.contextPath}/admin/services"
                           class="btn btn-light">
                            Cancel Edit
                        </a>
                    </c:if>
                </div>
            </form>
        </section>

        <section class="table-card">

            <div class="table-head services-head">
                <div>SERVICE ID</div>
                <div>SERVICE NAME</div>
                <div>PRICE</div>
                <div>ACTION</div>
            </div>

            <div class="table-body">

                <c:forEach var="s" items="${services}">
                    <article class="table-row services-row">
                        <strong class="id">#SER-${s.serviceId}</strong>
                        <div class="cell">${s.serviceName}</div>
                        <div class="cell">Rs. ${s.price}</div>
                        <div class="cell action-btn-group">
                            <a class="edit-action-btn"
                               href="${pageContext.request.contextPath}/admin/services?action=edit&id=${s.serviceId}">
                                Edit
                            </a>

                            <a class="delete-action-btn"
                               href="${pageContext.request.contextPath}/admin/services?action=delete&id=${s.serviceId}"
                               onclick="return confirm('Are you sure you want to delete ${s.serviceName}?');">
                                Delete
                            </a>
                        </div>
                    </article>
                </c:forEach>

                <c:if test="${empty services}">
                    <article class="table-row expenses-row">
                        <div class="cell">No services found.</div>
                    </article>
                </c:if>

            </div>

            <div class="table-foot">
                <div class="total">
                    Total services: <span>${services.size()}</span>
                </div>
            </div>

        </section>

    </main>

</div>

</body>
</html>