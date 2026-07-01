<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>EventBridge Contact</title>

  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css?v=1">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pages.css?v=1">

  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
  <link href="https://fonts.googleapis.com/css2?family=Tangerine:wght@400;700&display=swap" rel="stylesheet">
</head>
<body class="contact-page">

<header>
    <nav class="nav-bar">

        <div class="logo">
            <a href="${pageContext.request.contextPath}/index">EventBridge</a>
        </div>

        <ul class="navbarclicks">
            <li><a href="${pageContext.request.contextPath}/index">Home</a></li>
            <li><a href="${pageContext.request.contextPath}/Venue">Venues</a></li>
            <li><a href="${pageContext.request.contextPath}/aboutus">About Us</a></li>
            <li><a href="${pageContext.request.contextPath}/contactus"  class="active">Contact Us</a></li>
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
  <p class="small-title">Exclusive Service</p>
  <h1>Let's Connect</h1>
  <p class="hero-text">
    We're here to help you choose the right venue for your event. Contact us and we'll guide you every step of the way.
  </p>
</section>

<section class="contact-cards">
  <div class="contact-card">
    <div class="icon-circle">
      <i class="fa-solid fa-at"></i>
    </div>
    <h3>Email Us</h3>
    <p>For general inquiries and booking proposals.</p>
    <a href="mailto:eventbridge@gmail.com">eventbridge@gmail.com</a>
  </div>

  <div class="contact-card">
    <div class="icon-circle">
      <i class="fa-solid fa-phone"></i>
    </div>
    <h3>Call Directly</h3>
    <p>Speak with a venue specialist today.</p>
    <a href="tel:+9779809195050">+977 9809195050</a>
  </div>

  <div class="contact-card">
    <div class="icon-circle">
      <i class="fa-solid fa-location-dot"></i>
    </div>
    <h3>Our Office</h3>
    <p>Putalisadak, Kathmandu</p>
    <a href="#">Islington College<br>Kamalpokhari</a>
  </div>
</section>

<section class="map-section">
  <iframe
    src="https://www.google.com/maps/embed?pb=!1m18!1m12!1m3!1d3532.2685218313313!2d85.32261807484991!3d27.708994376181657!2m3!1f0!2f0!3f0!3m2!1i1024!2i768!4f13.1!3m3!1m2!1s0x39eb1908434cb3c5%3A0x1fdf1a6d41d2512d!2sIslington%20College!5e0!3m2!1sen!2snp!4v1776099563790!5m2!1sen!2snp"
    class="map-frame"
    allowfullscreen=""
    loading="lazy"
    referrerpolicy="no-referrer-when-downgrade">
  </iframe>
</section>

<section class="showcase">
  <img src="${pageContext.request.contextPath}/assets/Contactus.jpg" class="showcase-img" alt="Venue">

  <div class="showcase-text">
    <h2>Discover Amazing Venues</h2>
    <p>
      We make it easy to find and book the perfect place for your event.
    </p>
  </div>
</section>

<section class="social-section">
  <p class="social-title">CONNECT US</p>
  <div class="social-links">
    <a href="#">Instagram</a>
    <a href="#">LinkedIn</a>
    <a href="#">Pinterest</a>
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