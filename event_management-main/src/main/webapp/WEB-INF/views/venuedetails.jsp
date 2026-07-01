<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">

    <title>${venue.venueName}</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/common.css?v=3">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/pages.css?v=3">
</head>

<body class="details-page">

<header>

    <nav class="nav-bar">

        <div class="logo">
            <a href="${pageContext.request.contextPath}/index">
                EventBridge
            </a>
        </div>

        <ul class="navbarclicks">

            <li>
                <a href="${pageContext.request.contextPath}/index">
                    Home
                </a>
            </li>

            <li>
                <a href="${pageContext.request.contextPath}/Venue"
                   class="active">
                    Venues
                </a>
            </li>

            <li>
                <a href="${pageContext.request.contextPath}/aboutus">
                    About Us
                </a>
            </li>

            <li>
                <a href="${pageContext.request.contextPath}/contactus">
                    Contact Us
                </a>
            </li>

        </ul>

    </nav>

</header>

<section class="details-section">

    <div class="details-container">

        <div class="details-image">

            <img src="${pageContext.request.contextPath}/${venue.venueImage}"
                 alt="${venue.venueName}"
                 onerror="this.src='${pageContext.request.contextPath}/assets/default_venue.png'">

        </div>

        <div class="details-info">

            <h1>${venue.venueName}</h1>

            <p>
                <strong>Location:</strong>
                ${venue.venueLocation}
            </p>

            <p>
                <strong>Capacity:</strong>
                ${venue.capacity} Guests
            </p>

            <p>
                <strong>Venue Type:</strong>
                ${venue.venueType}
            </p>

            <p>
                <strong>Contact Number:</strong>
                ${venue.contactNumber}
            </p>

            <p>
                <strong>Status:</strong>
                ${venue.status}
            </p>

            <p>
                <strong>Price:</strong>
                Rs. ${venue.venueCharge.intValue()} / day
            </p>

            <h3>Description</h3>

            <div class="description">

                <c:choose>

                    <c:when test="${not empty venue.description}">
                        <p>${venue.description}</p>
                    </c:when>

                    <c:otherwise>
                        <p>No description added.</p>
                    </c:otherwise>

                </c:choose>

            </div>

            <h3>Features</h3>

            <c:choose>

                <c:when test="${not empty venue.features}">

                    <ul class="features-list">

                        <c:forTokens var="feature"
                                     items="${venue.features}"
                                     delims="
">

                            <c:if test="${not empty fn:trim(feature)}">

                                <li>${fn:trim(feature)}</li>

                            </c:if>

                        </c:forTokens>

                    </ul>

                </c:when>

                <c:otherwise>

                    <p>No features added.</p>

                </c:otherwise>

            </c:choose>

            <a href="${pageContext.request.contextPath}/Booknow?venue_id=${venue.venueId}"
               class="book-btn">

                Book Now

            </a>

        </div>

    </div>

</section>

</body>

</html>