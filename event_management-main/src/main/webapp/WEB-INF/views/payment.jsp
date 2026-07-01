<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>


<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Payment</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css?v=1">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pages.css?v=1">
</head>

<body class="payment-page-body">

<div class="payment-page">

    <div class="payment-header">
        <p class="section-label">COMPLETE YOUR BOOKING</p>

        <h1>Payment Details</h1>

        <p class="payment-subtitle">
            Your booking is saved. Review the summary and continue to payment.
        </p>
    </div>

    <div class="step-bar">

        <div class="step-item done-step">
            <span class="step-number">01</span>

            <div>
                <h3>Booking</h3>
                <p>Completed</p>
            </div>
        </div>

        <div class="step-line"></div>

        <div class="step-item done-step">
            <span class="step-number">02</span>

            <div>
                <h3>Services</h3>
                <p>Completed</p>
            </div>
        </div>

        <div class="step-line"></div>

        <div class="step-item active-step">
            <span class="step-number">03</span>

            <div>
                <h3>Payment</h3>
                <p>Complete payment</p>
            </div>
        </div>

    </div>

    <form action="${pageContext.request.contextPath}/success"
          method="post"
          class="payment-wrapper">

        <div class="payment-methods-card">

            <div class="card-top">
                <h2>Select Payment Method</h2>
                <p>Choose one payment option below.</p>
            </div>

            <input type="radio" name="payment_method" id="card" value="Card Payment" class="method-radio" checked>
            <input type="radio" name="payment_method" id="esewa" value="Esewa" class="method-radio">
            <input type="radio" name="payment_method" id="khalti" value="Khalti" class="method-radio">
            <input type="radio" name="payment_method" id="fonepay" value="Fonepay" class="method-radio">

            <div class="method-grid">
                <label for="card" class="method-box">Card Payment</label>
                <label for="esewa" class="method-box">eSewa</label>
                <label for="khalti" class="method-box">Khalti</label>
                <label for="fonepay" class="method-box">Fonepay</label>
            </div>

            <div class="payment-content">

                <div class="payment-panel card-panel">

                    <div class="payment-details-box">

                        <h3>Card Details</h3>

                        <div class="input-group">
                            <label>Card Holder Name</label>

                            <input type="text"
                                   name="card_name"
                                   placeholder="Enter card holder name">
                        </div>

                        <div class="input-group">
                            <label>Card Number</label>

                            <input type="text"
                                   name="card_number"
                                   placeholder="1234 5678 9012 3456">
                        </div>

                        <div class="card-row">

                            <div class="input-group">
                                <label>Expiry Date</label>

                                <input type="text"
                                       name="expiry"
                                       placeholder="MM/YY">
                            </div>

                            <div class="input-group">
                                <label>CVV</label>

                                <input type="password"
                                       name="cvv"
                                       placeholder="***">
                            </div>

                        </div>

                    </div>

                </div>

                <div class="payment-panel esewa-panel">

                    <div class="payment-details-box">
                        <h3>eSewa Payment</h3>

                        <p><strong>eSewa ID:</strong> royalweddinghall@esewa</p>
                        <p><strong>Mobile Number:</strong> 9800000000</p>
                        <p><strong>Instructions:</strong> Use your booking ID as reference.</p>

                        <div class="qr-box">eSewa QR</div>
                    </div>

                </div>

                <div class="payment-panel khalti-panel">

                    <div class="payment-details-box">
                        <h3>Khalti Payment</h3>

                        <p><strong>Khalti Number:</strong> 9800000000</p>
                        <p><strong>Wallet Name:</strong> Royal Wedding Hall</p>
                        <p><strong>Instructions:</strong> Use your booking ID as reference.</p>

                        <div class="qr-box">Khalti QR</div>
                    </div>

                </div>

                <div class="payment-panel fonepay-panel">

                    <div class="payment-details-box">
                        <h3>Fonepay Payment</h3>

                        <p><strong>Merchant Name:</strong> Royal Wedding Hall Pvt. Ltd.</p>
                        <p><strong>Bank:</strong> Nepal Investment Mega Bank</p>
                        <p><strong>Instructions:</strong> Scan the QR and complete payment.</p>

                        <div class="qr-box">Fonepay QR</div>
                    </div>

                </div>

            </div>

        </div>

        <div class="payment-summary-card">

            <div class="card-top">
                <h2>Payment Summary</h2>
                <p>Review your booking details.</p>
            </div>

            <div class="summary-row">
                <span>Booking ID</span>

                <strong>
                    <c:out value="${sessionScope.bookingId}" default="0"/>
                </strong>
            </div>

            <div class="summary-row">
                <span>Theme Name</span>

                <strong>
                    <c:out value="${sessionScope.themeName}" default="-"/>
                </strong>
            </div>

            <div class="summary-row">
                <span>Event Type</span>

                <strong>
                    <c:out value="${sessionScope.eventType}" default="-"/>
                </strong>
            </div>

            <div class="summary-row">
                <span>Booking Date</span>

                <strong>
                    <c:out value="${sessionScope.bookingDate}" default="-"/>
                </strong>
            </div>

            <div class="summary-row">
                <span>Selected Services</span>

                <strong>
                    <c:out value="${sessionScope.selectedServices}" default="No extra services selected"/>
                </strong>
            </div>

            <c:set var="serviceCharge" value="${sessionScope.bookingTotal * 0.10}" />
            <c:set var="finalTotal" value="${sessionScope.bookingTotal + serviceCharge}" />

            <div class="summary-row">
                <span>Base Price</span>

                <strong>
                    NPR ${sessionScope.bookingTotal.intValue()}
                </strong>
            </div>

            <div class="summary-row">
                <span>10% Service Charge</span>

                <strong>
                    NPR ${serviceCharge.intValue()}
                </strong>
            </div>

            <div class="summary-row total-row">
                <span>Total Amount</span>

                <strong>
                    NPR ${finalTotal.intValue()}
                </strong>
            </div>

            <div class="confirm-btn-box">
                <button type="submit" class="confirm-btn">
                    Confirm Payment
                </button>
                <p class="hold-payment-text">
                    Not ready yet?
                    <a href="${pageContext.request.contextPath}/hold-payment">Hold Payment</a>
                </p>
            </div>

        </div>

    </form>

</div>

</body>
</html>