<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Payment Hold</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/common.css?v=1">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/pages.css?v=1">
</head>

<body class="payment-page-body">

<div class="payment-page">

    <div class="payment-header">
        <p class="section-label">PAYMENT ON HOLD</p>

        <h1>Booking Reserved Temporarily</h1>

        <p class="payment-subtitle">
            Your venue is reserved for 1 hour.
            Complete payment before timer ends.
        </p>
    </div>

    <div class="payment-summary-card">

        <div class="card-top">
            <h2>Hold Summary</h2>
        </div>

        <div class="summary-row">
            <span>Booking ID</span>
            <strong>${sessionScope.bookingId}</strong>
        </div>

        <div class="summary-row">
            <span>Theme Name</span>
            <strong>${sessionScope.themeName}</strong>
        </div>

        <div class="summary-row">
            <span>Event Type</span>
            <strong>${sessionScope.eventType}</strong>
        </div>

        <div class="summary-row">
            <span>Booking Date</span>
            <strong>${sessionScope.bookingDate}</strong>
        </div>

        <div class="summary-row">
            <span>Selected Services</span>
            <strong>${sessionScope.selectedServices}</strong>
        </div>

        <div class="summary-row total-row">
            <span>Total Amount</span>
            <strong>NPR ${sessionScope.bookingTotal.intValue()}</strong>
        </div>

        <div class="summary-row total-row">
            <span>Time Remaining</span>
            <strong id="timer">60:00</strong>
        </div>

        <div class="confirm-btn-box">
            <a href="${pageContext.request.contextPath}/continue-payment"
               class="confirm-btn">
                Continue Payment
            </a>
        </div>

    </div>

</div>

<script>

    let seconds = 60 * 60;

    const timer = document.getElementById("timer");

    function updateTimer() {

        let minutes = Math.floor(seconds / 60);
        let remainingSeconds = seconds % 60;

        timer.innerText =
            String(minutes).padStart(2, "0")
            + ":"
            + String(remainingSeconds).padStart(2, "0");

        if (seconds <= 0) {

            window.location.href =
                "${pageContext.request.contextPath}/expire-hold-payment";

            return;
        }

        seconds--;
    }

    updateTimer();

    setInterval(updateTimer, 1000);

</script>

</body>
</html>