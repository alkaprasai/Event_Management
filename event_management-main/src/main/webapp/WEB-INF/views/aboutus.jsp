<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>About Us</title>

  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css?v=1">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pages.css?v=1">

  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
  <link href="https://fonts.googleapis.com/css2?family=Tangerine:wght@400;700&display=swap" rel="stylesheet">
</head>
<body class="about-page">

<header>
    <nav class="nav-bar">

        <div class="logo">
            <a href="${pageContext.request.contextPath}/index">EventBridge</a>
        </div>

        <ul class="navbarclicks">
            <li><a href="${pageContext.request.contextPath}/index">Home</a></li>
            <li><a href="${pageContext.request.contextPath}/Venue">Venues</a></li>
            <li><a href="${pageContext.request.contextPath}/aboutus" class="active">About Us</a></li>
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

<section class="about-intro">
  <div class="about-intro-text">
    <p class="section-tag">OUR MISSION</p>
    <h1>Creating Beautiful Event Experiences</h1>
    <p>
      We believe every celebration deserves the perfect setting. EventBridge helps people
      discover elegant venues for weddings, parties, and special events with ease, clarity,
      and confidence.
    </p>
    <p>
      Our goal is to make event planning simple and stress-free by connecting clients with
      trusted spaces, thoughtful service, and memorable experiences.
    </p>
  </div>

  <div class="about-intro-image">
    <img src="${pageContext.request.contextPath}/assets/Weddinghall.jpg" alt="event venue">
  </div>
</section>

<section class="story-section">
  <div class="story-heading">
    <p class="section-tag">OUR STORY</p>
    <h2>Built to Make Planning Easier</h2>
  </div>

  <div class="story-content">
    <div class="story-image">
      <img src="${pageContext.request.contextPath}/assets/weddinghall2.jpg" alt="Event planning story">
    </div>

    <div class="story-text">
      <p>
        EventBridge was created with a simple idea: finding the right venue should feel exciting,
        not overwhelming. We saw how much time people spend searching for spaces, comparing details,
        and trying to imagine whether a venue would truly fit their event.
      </p>
      <p>
        That is why we built a platform that brings beautiful venues, clear information, and easy
        booking support together in one place. From intimate gatherings to large celebrations, we
        help turn ideas into unforgettable moments.
      </p>
    </div>
  </div>
</section>

<section class="team-section">
  <div class="team-heading">
    <p class="section-tag">OUR TEAM</p>
    <h2>Meet the Team</h2>
    <p>
      We plan, design, and support events with care, creativity, and attention to detail.
    </p>
  </div>

  <div class="team-grid">
    <div class="team-card">
      <img src="${pageContext.request.contextPath}/assets/Ankit Pyakurel.jpeg" alt="Ankit Pyakurel">
      <h3>Ankit Pyakurel</h3>
      <span>Team Leader</span>
    </div>

    <div class="team-card">
      <img src="${pageContext.request.contextPath}/assets/Dipti Subedi.jpeg" alt="Dipti Subedi">
      <h3>Dipti Subedi</h3>
      <span>Team Member</span>
    </div>

    <div class="team-card">
      <img src="${pageContext.request.contextPath}/assets/Prajita Simkhada.jpeg" alt="Prajita Simkhada">
      <h3>Prajita Simkhada</h3>
      <span>Team Member</span>
    </div>

    <div class="team-card">
      <img src="${pageContext.request.contextPath}/assets/Jayant Subedi.jpeg" alt="Jayant Subedi">
      <h3>Jayant Subedi</h3>
      <span>Team Member</span>
    </div>

    <div class="team-card">
      <img src="${pageContext.request.contextPath}/assets/Alaka Prasai.jpeg" alt="Alaka Prasai">
      <h3>Alaka Prasai</h3>
      <span>Team Member</span>
    </div>

    <div class="team-card">
      <img src="${pageContext.request.contextPath}/assets/Aashutosh Basnet.jpeg" alt="Aashutosh Basnet">
      <h3>Aashutosh Basnet</h3>
      <span>Team Member</span>
    </div>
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