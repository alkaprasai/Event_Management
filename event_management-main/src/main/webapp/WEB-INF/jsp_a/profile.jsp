<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>EventBridge - Profile</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css_a/styles.css?v=2"/>
</head>

<body>

<input type="checkbox" id="adminMenuToggle" class="admin-menu-toggle">

<label for="adminMenuToggle" class="admin-menu-btn" aria-label="Open admin menu">
    <svg viewBox="0 0 24 24" fill="none">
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

                <a class="nav-link" href="${pageContext.request.contextPath}/admin/venues">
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

                <a class="nav-link active" href="${pageContext.request.contextPath}/admin/profile">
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
            <div></div>

            <div class="topbar-right">
                <a class="admin-chip" href="${pageContext.request.contextPath}/admin/profile">
                    <span>Admin</span>

                    <img src="${pageContext.request.contextPath}/${sessionScope.admin.profilePic}"
                         alt="Admin avatar"
                         onerror="this.src='${pageContext.request.contextPath}/assets_a/avatar-admin.png'">
                </a>
            </div>
        </header>

        <section class="page-header">
            <div class="page-title">
                <h1>Profile</h1>
                <p>View and update admin profile details.</p>
            </div>
        </section>

        <c:if test="${not empty error}">
            <p class="profile-message error">${error}</p>
        </c:if>

        <c:if test="${not empty success}">
            <p class="profile-message success">${success}</p>
        </c:if>

        <section class="profile-grid">

            <aside class="profile-card profile-sidebar">
                <div class="avatar-card">
                    <div class="profile-full-photo">
                        <img src="${pageContext.request.contextPath}/${sessionScope.admin.profilePic}"
                             alt="Admin profile"
                             onerror="this.src='${pageContext.request.contextPath}/assets_a/admin-profile-m.png'">
                    </div>

                    <h3>${adminProfile.fullName}</h3>
                    <p>Admin of EventBridge</p>
                </div>

                <div class="quick-info">
                    <div class="label">
                        <img src="${pageContext.request.contextPath}/assets_a/icon-info.png" alt="">
                        <span>Quick Stats</span>
                    </div>

                    <div class="info-row">
                        <span>Role</span>
                        <strong>${adminProfile.role}</strong>
                    </div>

                    <div class="info-row">
                        <span>Status</span>
                        <strong>Active</strong>
                    </div>
                </div>
            </aside>

            <div class="profile-main">

                <section class="info-card">
                    <div class="card-head">
                        <div class="title">
                            <img src="${pageContext.request.contextPath}/assets_a/icon-person.png" alt="">
                            <span>Personal Information</span>
                        </div>
                    </div>

                    <div class="info-grid">
                        <div class="info-item">
                            <small>FULL NAME</small>
                            <strong>${adminProfile.fullName}</strong>
                        </div>

                        <div class="info-item">
                            <small>ROLE</small>
                            <span>${adminProfile.role}</span>
                        </div>

                        <div class="info-item">
                            <small>EMAIL ADDRESS</small>
                            <span>${adminProfile.email}</span>
                        </div>

                        <div class="info-item">
                            <small>MOBILE NUMBER</small>
                            <span>${adminProfile.phone}</span>
                        </div>

                        <div class="info-item">
                            <small>GENDER</small>
                            <span>${adminProfile.gender}</span>
                        </div>

                        <div class="info-item">
                            <small>ADDRESS</small>
                            <span>${adminProfile.address}</span>
                        </div>

                        <div class="info-item">
                            <small>STATUS</small>
                            <span class="badge green">Active</span>
                        </div>
                    </div>
                </section>

                <section class="info-card profile-toggle-card">

                    <div class="profile-action-tabs">
                        <button type="button"
                                class="profile-tab-btn active"
                                onclick="showProfilePanel('editPanel', this)">
                            Edit Profile
                        </button>

                        <button type="button"
                                class="profile-tab-btn"
                                onclick="showProfilePanel('passwordPanel', this)">
                            Change Password
                        </button>
                    </div>

                    <div id="editPanel" class="profile-panel show">
                        <div class="card-head">
                            <div class="title">
                                <img src="${pageContext.request.contextPath}/assets_a/icon-edit.png" alt="">
                                <span>Edit Profile</span>
                            </div>
                        </div>

                        <form action="${pageContext.request.contextPath}/admin/update-profile"
                              method="post"
                              enctype="multipart/form-data"
                              class="profile-form-grid">

                            <div class="profile-input-group">
                                <label>Full Name</label>
                                <input type="text" name="fullName" value="${adminProfile.fullName}" required>
                            </div>

                            <div class="profile-input-group">
                                <label>Email Address</label>
                                <input type="email" name="email" value="${adminProfile.email}" required>
                            </div>

                            <div class="profile-input-group">
                                <label>Phone Number</label>
                                <input type="text" name="phone" value="${adminProfile.phone}" required>
                            </div>

                            <div class="profile-input-group">
                                <label>Address</label>
                                <input type="text" name="address" value="${adminProfile.address}" required>
                            </div>

                            <div class="profile-input-group full-width">
                                <label>Profile Image</label>
                                <input type="file" name="profileImage" accept="image/*">
                            </div>

                            <button class="btn btn-primary full-width" type="submit">
                                Update Profile
                            </button>
                        </form>
                    </div>

                    <div id="passwordPanel" class="profile-panel">
                        <div class="card-head">
                            <div class="title">
                                <img src="${pageContext.request.contextPath}/assets_a/icon-shield.png" alt="">
                                <span>Change Password</span>
                            </div>
                        </div>

                        <form action="${pageContext.request.contextPath}/admin/change-password"
                              method="post"
                              class="profile-form-grid">

                            <div class="profile-input-group">
                                <label>New Password</label>
                                <input type="password" name="newPassword" placeholder="Enter new password" required>
                            </div>

                            <div class="profile-input-group">
                                <label>Confirm Password</label>
                                <input type="password" name="confirmPassword" placeholder="Confirm password" required>
                            </div>

                            <button class="btn btn-primary full-width" type="submit">
                                Change Password
                            </button>
                        </form>
                    </div>

                </section>

                <section class="info-card logout-card">
                    <div>
                        <h3>Logout</h3>
                        <p>Logout from admin panel.</p>
                    </div>

                    <a class="btn btn-light" href="${pageContext.request.contextPath}/admin/logout">
                        Logout
                    </a>
                </section>

            </div>
        </section>

    </main>
</div>

<script>
    function showProfilePanel(panelId, button) {
        document.querySelectorAll(".profile-panel").forEach(function (panel) {
            panel.classList.remove("show");
        });

        document.querySelectorAll(".profile-tab-btn").forEach(function (btn) {
            btn.classList.remove("active");
        });

        document.getElementById(panelId).classList.add("show");
        button.classList.add("active");
    }
</script>

</body>
</html>