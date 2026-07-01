<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>EventBridge</title>

  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css?v=2">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pages.css?v=2">

  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
  <link href="https://fonts.googleapis.com/css2?family=Tangerine:wght@400;700&display=swap" rel="stylesheet">
</head>
<body class="home-page">

<header>
    <nav class="nav-bar">

        <div class="logo">
            <a href="${pageContext.request.contextPath}/index">EventBridge</a>
        </div>

        <ul class="navbarclicks">
            <li><a href="${pageContext.request.contextPath}/index" class="active">Home</a></li>
            <li><a href="${pageContext.request.contextPath}/Venue">Venues</a></li>
            <li><a href="${pageContext.request.contextPath}/aboutus">About Us</a></li>
            <li><a href="${pageContext.request.contextPath}/contactus">Contact Us</a></li>
        </ul>

        <div class="nav-buttons">
            <c:choose>
                <c:when test="${not empty sessionScope.user}">
                    <a href="${pageContext.request.contextPath}/Profile"
                       class="nav-profile-pic"
                       title="Profile">

                        <c:choose>
                            <c:when test="${not empty sessionScope.user.profilePic}">
                                <img src="${pageContext.request.contextPath}/uploads/${sessionScope.user.profilePic}"
                                     alt="Profile">
                            </c:when>

                            <c:otherwise>
                                <i class="fa-solid fa-circle-user"></i>
                            </c:otherwise>
                        </c:choose>

                    </a>
                </c:when>

                <c:otherwise>
                    <a href="${pageContext.request.contextPath}/Login"
                       class="login-button">Login</a>

                    <a href="${pageContext.request.contextPath}/Register"
                       class="register-button">Register</a>
                </c:otherwise>
            </c:choose>
        </div>

    </nav>
</header>

<section class="hero">

  <div class="front-img">

    <img src="${pageContext.request.contextPath}/assets/indexpage.jpg" alt="Event Venue">

    <div class="overlay-text">

      <h1>
        Find Your Perfect Venue
      </h1>

      <p>
        Book beautiful venues for your special events
      </p>

      <a href="${pageContext.request.contextPath}/Venue"
         class="explore-btn">

        Explore

      </a>

    </div>

  </div>

</section>

<section class="venues-section">
  <div class="section-top">
    <div>
      <p class="section-label">THE COLLECTION</p>
      <h2>Featured Venues</h2>
    </div>
    <a href="${pageContext.request.contextPath}/Venue" class="view-all">View All</a>
  </div>

  <div class="venue-container">

      <c:forEach var="venue" items="${featuredVenues}">
          <div class="card">
              <img src="${pageContext.request.contextPath}/${venue.venueImage}"
                   alt="${venue.venueName}"
                   onerror="this.src='${pageContext.request.contextPath}/assets/default_venue.png'">

              <h3>${venue.venueName}</h3>
              <p>${venue.venueLocation}</p>

              <a href="${pageContext.request.contextPath}/venuedetails?venue_id=${venue.venueId}"
                 class="card-btn">
                  View Details
              </a>
          </div>
      </c:forEach>

  </div>
</section>

<section class="features">
  <div class="features-left">
    <p class="section-label">THE ADVANTAGE</p>
    <h2>Why Choose EventBridge?</h2>
    <p class="features-text">
      We bridge the gap between imagination and reality by providing a simple
      platform to discover and book exclusive venues globally.
    </p>

    <div class="feature-box">
      <div class="feature-item">
        <h4>Easy Booking</h4>
        <p>Simple venue booking process in just a few clicks.</p>
      </div>

      <div class="feature-item">
        <h4>Verified Venues</h4>
        <p>Every venue is carefully checked for quality and trust.</p>
      </div>

      <div class="feature-item">
        <h4>Affordable Pricing</h4>
        <p>Transparent rates for every budget and occasion.</p>
      </div>

      <div class="feature-item">
        <h4>24/7 Support</h4>
        <p>Our team is always ready to help whenever you need it.</p>
      </div>
    </div>
  </div>

  <div class="features-right">
    <img src="${pageContext.request.contextPath}/assets/homepg.jpg" alt="Picture">
    <div class="stats-box">
      <h3>12k+</h3>
      <p>EVENTS HOSTED</p>
    </div>
  </div>
</section>

<section class="cta">
  <div class="cta-box">
    <h2>Plan Your Perfect Event Today</h2>
    <p>
      Whether it's a dream wedding or a corporate gathering, let us help you
      find the right venue.
    </p>
    <a href="${pageContext.request.contextPath}/Venue" class="cta-btn">Book Now</a>
  </div>
</section>

<footer class="footer">
  <div class="footer-container">
    <div class="footer-section">
      <h2 class="footer-logo">EventBridge</h2>
      <p>
        EventBridge helps you discover and book the perfect venues for weddings,
        parties, and corporate events. We make event planning simple, elegant, and stress-free.
      </p>
    </div>

    <div class="footer-section">
      <h3>Explore</h3>
      <ul>
        <li><a href="${pageContext.request.contextPath}/index">Home</a></li>
        <li><a href="${pageContext.request.contextPath}/Venue">Venues</a></li>
        <li><a href="${pageContext.request.contextPath}/aboutus">About Us</a></li>
        <li><a href="${pageContext.request.contextPath}/contactus">Contact Us</a></li>
      </ul>
    </div>

    <div class="footer-section">
      <h3>Support</h3>
      <ul>
        <li><a href="#">Help Center</a></li>
        <li><a href="#">FAQs</a></li>
        <li><a href="#">Terms & Conditions</a></li>
        <li><a href="#">Privacy Policy</a></li>
      </ul>
    </div>

    <div class="footer-section">
      <h3>Contact Us</h3>
      <p>Email: eventbridge@gmail.com</p>
      <p>Phone: +977 9809195050</p>
      <p>Location: Kamalpokhari, Kathmandu</p>

      <div class="social-icons">
        <i class="fa-brands fa-instagram"></i>
        <i class="fa-brands fa-twitter"></i>
        <i class="fa-brands fa-facebook"></i>
        <i class="fa-brands fa-tiktok"></i>
      </div>
    </div>
  </div>

  <div class="footer-bottom">
    <p>© 2026 EventBridge. All rights reserved.</p>
  </div>
</footer>

</body>
</html>