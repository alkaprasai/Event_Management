<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Recent Activity</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css?v=5">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pages.css?v=5">
</head>

<body class="activity-page-body">

<header>
    <nav class="nav-bar">
        <div class="logo">
            <a href="${pageContext.request.contextPath}/index">EventBridge</a>
        </div>

        <ul class="navbarclicks">
            <li><a href="${pageContext.request.contextPath}/index">Home</a></li>
            <li><a href="${pageContext.request.contextPath}/Venue">Venues</a></li>
            <li><a href="${pageContext.request.contextPath}/Activity" class="active">Activity</a></li>
            <li><a href="${pageContext.request.contextPath}/Profile">Profile</a></li>
        </ul>
    </nav>
</header>

<section class="activity-section">

    <div class="activity-header">
        <p class="section-label">RECENT ACTIVITY</p>
        <h1>Your Booking History</h1>
        <p>Track your bookings, venues, expenses, and payment status here.</p>
    </div>

    <div class="activity-list">

        <c:choose>
            <c:when test="${not empty activities}">

                <c:forEach var="activity" items="${activities}">

                    <div class="activity-card">

                        <div class="activity-img">
                            <img src="${pageContext.request.contextPath}/${activity.venueImage}"
                                 alt="${activity.venueName}"
                                 onerror="this.src='${pageContext.request.contextPath}/assets/default_venue.png'">
                        </div>

                        <div class="activity-content">

                            <div class="activity-top">
                                <div>
                                    <h2>${activity.venueName}</h2>
                                    <p>${activity.venueLocation}</p>
                                </div>

                                <span class="activity-status ${activity.bookingStatus}">
                                    ${activity.bookingStatus}
                                </span>
                            </div>

                            <div class="activity-grid">

                                <p><strong>Booking ID:</strong> ${activity.bookingId}</p>
                                <p><strong>Theme:</strong> ${activity.themeName}</p>
                                <p><strong>Event Type:</strong> ${activity.eventType}</p>
                                <p><strong>Booking Date:</strong> ${activity.bookingDate}</p>

                                <p><strong>Services / Expense:</strong> ${activity.expenseCategory}</p>
                                <p><strong>Expense Amount:</strong> NPR ${activity.expenseAmount.intValue()}</p>

                                <p><strong>Payment Method:</strong> ${activity.paymentMethod}</p>
                                <p><strong>Payment Status:</strong> ${activity.paymentStatus}</p>

                                <p><strong>Paid Amount:</strong> NPR ${activity.amountPaid.intValue()}</p>
                                <p><strong>Payment Date:</strong> ${activity.paymentDate}</p>

                            </div>

                            <c:if test="${not empty activity.bookingDescription}">
                                <div class="activity-description">
                                    <h3>Description</h3>
                                    <p>${activity.bookingDescription}</p>
                                </div>
                            </c:if>

                            <div class="activity-action">

                                <c:choose>

                                    <c:when test="${activity.bookingStatus == 'Pending'}">

                                        <p class="pending-note">
                                            Your payment is still pending. Please continue payment to confirm this booking.
                                        </p>

                                        <div class="activity-btn-group">

                                            <a href="${pageContext.request.contextPath}/continue-payment?booking_id=${activity.bookingId}"
                                               class="continue-payment-btn">
                                                Continue Payment
                                            </a>

                                            <form action="${pageContext.request.contextPath}/cancel-pending-booking" method="post" onsubmit="return confirm('Are you sure you want to cancel this pending payment?');">
                                                <input type="hidden" name="booking_id" value="${activity.bookingId}">
                                                <button type="submit" class="activity-cancel-btn">Cancel Payment</button>
                                            </form>

                                        </div>

                                    </c:when>

                                    <c:when test="${activity.bookingStatus == 'Confirmed' && activity.paymentStatus == 'Paid'}">

                                        <p class="completed-note">
                                            Payment completed. Your booking is confirmed.
                                        </p>

                                        <c:if test="${activity.canCancel}">

                                            <form action="${pageContext.request.contextPath}/cancel-confirmed-booking"
                                                  method="post"
                                                  onsubmit="return confirm('Are you sure you want to cancel this confirmed booking?');">

                                                <input type="hidden"
                                                       name="booking_id"
                                                       value="${activity.bookingId}">

                                                <button type="submit"
                                                        class="activity-cancel-btn">
                                                    Cancel Booking
                                                </button>

                                            </form>

                                        </c:if>

                                    </c:when>

                                    <c:when test="${activity.bookingStatus == 'Cancelled'}">

                                        <p class="cancelled-note">
                                            This booking was cancelled.
                                        </p>

                                    </c:when>

                                </c:choose>

                            </div>

                        </div>

                    </div>

                </c:forEach>

            </c:when>

            <c:otherwise>
                <div class="empty-activity">
                    <h2>No recent activity found</h2>
                    <p>Your bookings and payments will appear here.</p>
                    <a href="${pageContext.request.contextPath}/Venue">Browse Venues</a>
                </div>
            </c:otherwise>
        </c:choose>

    </div>

</section>

</body>
</html>