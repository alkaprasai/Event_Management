<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Venue Booking</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css?v=1">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pages.css?v=1">
</head>

<body class="booking-page-body">

<div class="booking-page">

    <c:if test="${not empty errorMessage}">
        <div class="booking-error-message">
            ${errorMessage}
        </div>
    </c:if>

    <form action="${pageContext.request.contextPath}/Booknow"
          method="post"
          class="booking-layout">

        <input type="hidden" name="venue_id" value="${venueId}">

        <div class="booking-card">
            <div class="card-top">
                <h2>Booking Details</h2>
            </div>

            <div class="form-grid">

                <div class="input-group full-width">
                    <label>Theme Name</label>
                    <input type="text"
                           name="theme_name"
                           placeholder="Theme Name"
                           value="${themeName}"
                           required>
                </div>

                <div class="input-group">
                    <label>Event Type</label>
                    <select name="event_type" required>
                        <option value="">Select Event Type</option>
                        <option value="Wedding" ${eventType == 'Wedding' ? 'selected' : ''}>Wedding</option>
                        <option value="Engagement" ${eventType == 'Engagement' ? 'selected' : ''}>Engagement</option>
                        <option value="Birthday" ${eventType == 'Birthday' ? 'selected' : ''}>Birthday</option>
                        <option value="Corporate" ${eventType == 'Corporate' ? 'selected' : ''}>Corporate</option>
                        <option value="Concert" ${eventType == 'Concert' ? 'selected' : ''}>Concert</option>
                    </select>
                </div>

                <div class="input-group">
                    <label>Booking Date</label>
                    <input type="date"
                           name="booking_date"
                           value="${bookingDate}"
                           min="${todayDate}"
                           required>
                </div>

                <div class="input-group full-width">
                    <label>Description</label>
                    <textarea name="description"
                              rows="4"
                              placeholder="Description">${description}</textarea>
                </div>

            </div>
        </div>

        <div class="services-card">
            <div class="card-top">
                <h2>Charges & Services</h2>
            </div>

            <div class="charge-row main-charge">
                <span>Venue Charge</span>
                <strong>
                    NPR <span id="venueCharge">${venueCharge.intValue()}</span>
                </strong>
            </div>

            <div class="services-list">

                <c:choose>
                    <c:when test="${not empty services}">
                        <c:forEach var="service" items="${services}">
                            <label class="service-row">
                                <div class="service-left">
                                    <c:set var="checkedService" value="false" />

                                    <c:forEach var="selectedId" items="${selectedServiceIds}">
                                        <c:if test="${selectedId == service.serviceId}">
                                            <c:set var="checkedService" value="true" />
                                        </c:if>
                                    </c:forEach>

                                    <input type="checkbox"
                                           name="serviceIds"
                                           value="${service.serviceId}"
                                           data-price="${service.price}"
                                           class="service-checkbox"
                                           ${checkedService ? 'checked' : ''}>

                                    <span>${service.serviceName}</span>
                                </div>

                                <span>NPR ${service.price.intValue()}</span>
                            </label>
                        </c:forEach>
                    </c:when>

                    <c:otherwise>
                        <p>No extra services available.</p>
                    </c:otherwise>
                </c:choose>

            </div>
        </div>

        <div class="payment-card">
            <div class="payment-left">
                <h2>Total Amount</h2>

                <p class="total-price">
                    NPR <span id="totalAmount">${venueCharge.intValue()}</span>
                </p>
            </div>

            <div class="payment-right">
                <button type="submit" class="pay-btn">
                    Continue Payment
                </button>
            </div>
        </div>

    </form>

</div>

<script>
    const venueChargeElement = document.getElementById("venueCharge");
    const totalAmountElement = document.getElementById("totalAmount");
    const checkboxes = document.querySelectorAll(".service-checkbox");

    const venueCharge = Number(venueChargeElement.innerText) || 0;

    function updateTotal() {
        let total = venueCharge;

        checkboxes.forEach(function (checkbox) {
            if (checkbox.checked) {
                total += Number(checkbox.dataset.price) || 0;
           }
        });

        totalAmountElement.innerText = total.toFixed(0);
    }

    checkboxes.forEach(function (checkbox) {
        checkbox.addEventListener("change", updateTotal);
    });

    updateTotal();
</script>

</body>
</html>