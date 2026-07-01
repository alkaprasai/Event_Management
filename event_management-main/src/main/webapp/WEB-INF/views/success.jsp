<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Booking Confirmed</title>

    <link rel="stylesheet" href="css/common.css?v=1">
    <link rel="stylesheet" href="css/pages.css?v=1">

    <style>
        .button-group{
            display: flex;
            justify-content: center;
            gap: 15px;
            margin-top: 20px;
            flex-wrap: wrap;
        }

        .home-btn,
        .cancel-btn{
            padding: 12px 28px;
            border-radius: 10px;
            text-decoration: none;
            color: white;
            font-weight: 500;
            transition: 0.3s ease;
        }

        .home-btn{
            background-color: #1d2b64;
        }

        .cancel-btn{
            background-color: #c0392b;
        }

        .home-btn:hover,
        .cancel-btn:hover{
            opacity: 0.9;

        .button-group form {
            margin: 0;
        }

        .cancel-btn {
            border: none;
            cursor: pointer;
            font-family: inherit;
            font-size: 15px;
        }
        }
    </style>
</head>

<body class="success-page-body">

    <div class="success-page">
        <div class="success-card">

            <div class="check-icon">
                <svg width="25" height="26" viewBox="0 0 25 26" fill="none" xmlns="http://www.w3.org/2000/svg">
                    <path d="M24.6963 0.760742C18.6475 9.39486 12.4316 17.3857 6.04883 24.7334C5.56641 25.29 5.14583 25.5684 4.78711 25.5684C4.37891 25.5684 3.6429 24.4922 2.5791 22.3398C0.859701 18.8639 0 16.7858 0 16.1055C0 15.8581 0.166992 15.5674 0.500977 15.2334C1.21842 14.4788 1.72559 14.1016 2.02246 14.1016C2.2946 14.1016 2.58529 14.5345 2.89453 15.4004C3.71094 17.6022 4.57064 19.5628 5.47363 21.2822C11.7327 14.9489 17.9238 7.85482 24.0469 0L24.6963 0.760742Z" fill="white"/>
                </svg>
            </div>

            <h1>Thank You!</h1>
            <h2>Your Booking is Confirmed</h2>

            <p>
                Your payment has been received successfully. We have confirmed your booking.
                Our team will contact you soon with further details.
            </p>

            <div class="button-group">
                <a href="${pageContext.request.contextPath}/index" class="home-btn">
                    Back to Home
                </a>

                <c:if test="${canCancel}">
                    <form action="${pageContext.request.contextPath}/cancel-success-booking"
                          method="post"
                          onsubmit="return confirm('Are you sure you want to cancel this booking and payment?');">

                        <input type="hidden" name="booking_id" value="${bookingId}">

                        <button type="submit" class="cancel-btn">
                            Cancel Payment
                        </button>
                    </form>
                </c:if>
            </div>

        </div>
    </div>
</body>
</html>