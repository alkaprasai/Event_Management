<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>


<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>EventBridge Venues</title>

  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css?v=3">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pages.css?v=3">

  <link rel="stylesheet"
        href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>

  <link href="https://fonts.googleapis.com/css2?family=Tangerine:wght@400;700&display=swap"
        rel="stylesheet">
</head>

<body class="venue-page">

<!-- NAVBAR -->
<header>
    <nav class="nav-bar">

        <div class="logo">
            <a href="${pageContext.request.contextPath}/index">EventBridge</a>
        </div>

        <ul class="navbarclicks">
            <li><a href="${pageContext.request.contextPath}/index">Home</a></li>
            <li><a href="${pageContext.request.contextPath}/Venue" class="active">Venues</a></li>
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

<!-- HERO -->
<section class="hero">

  <div class="hero-left">

    <p class="welcome">
      Welcome
    </p>

    <h1>
      Choose the perfect <br>
      place for your special <br>
      day with EventBridge
    </h1>

    <p class="hero-text">
      From grand banquet halls to intimate luxury gardens,
      our curated selection of venues helps you celebrate
      your special event beautifully.
    </p>

  </div>

</section>

<!-- SEARCH -->
<section class="search-box">

   <form class="search-filter-form"
         action="${pageContext.request.contextPath}/Venue"
         method="get">

       <div class="search-item">
           <label>Location</label>
           <input type="text"
                  name="location"
                  value="${param.location}"
                  placeholder="Search destinations...">
       </div>

       <div class="search-item">
           <label>Event Type</label>

           <select name="eventType" class="custom-dropdown">
               <option value="">All Event Types</option>
               <option value="Hotel Hall" ${param.eventType == 'Hotel Hall' ? 'selected' : ''}>Hotel Hall</option>
               <option value="Indoor Hall" ${param.eventType == 'Indoor Hall' ? 'selected' : ''}>Indoor Hall</option>
               <option value="Banquet" ${param.eventType == 'Banquet' ? 'selected' : ''}>Banquet</option>
               <option value="Outdoor" ${param.eventType == 'Outdoor' ? 'selected' : ''}>Outdoor</option>
               <option value="Party Hall" ${param.eventType == 'Party Hall' ? 'selected' : ''}>Party Hall</option>
           </select>
       </div>

       <div class="search-item">
           <label>Guest Capacity</label>

           <select name="capacity" class="custom-dropdown">
               <option value="">All Capacities</option>
               <option value="50-100" ${param.capacity == '50-100' ? 'selected' : ''}>50 - 100 Guests</option>
               <option value="100-500" ${param.capacity == '100-500' ? 'selected' : ''}>100 - 500 Guests</option>
               <option value="500+" ${param.capacity == '500+' ? 'selected' : ''}>500+ Guests</option>
           </select>
       </div>

       <div class="search-button">
           <button type="submit">Find Venues</button>
       </div>

   </form>

</section>

<!-- VENUES -->
<section class="venues-section">

  <div class="venues-grid">

      <c:forEach var="venue" items="${venues}">

          <div class="venue-card">

              <img src="${pageContext.request.contextPath}/${venue.venueImage}"
                   alt="${venue.venueName}"
                   onerror="this.src='${pageContext.request.contextPath}/assets/default_venue.png'">

              <div class="venue-card-content">

                  <h2>${venue.venueName}</h2>

                  <p>Location: ${venue.venueLocation}</p>

                  <p>
                      Price: Rs.
                      ${venue.venueCharge.intValue()}/day
                  </p>

                  <p>
                      Capacity:
                      ${venue.capacity} Guests
                  </p>

                  <a href="${pageContext.request.contextPath}/venuedetails?venue_id=${venue.venueId}">
                      View Details
                  </a>

              </div>

          </div>

      </c:forEach>

  </div>

</section>

<!-- FOOTER -->
<footer class="footer">

  <div class="footer-container">

    <div class="footer-section">

      <h2 class="footer-logo">
        EventBridge
      </h2>

      <p>
        EventBridge helps you discover and book the perfect venues
        for weddings, parties, and corporate events.
        We make event planning simple, elegant, and stress-free.
      </p>

    </div>

    <div class="footer-section">

      <h3>Explore</h3>

      <ul>

        <li>
          <a href="${pageContext.request.contextPath}/index">
            Home
          </a>
        </li>

        <li>
          <a href="${pageContext.request.contextPath}/Venue">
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

    <p>
      © 2026 EventBridge. All rights reserved.
    </p>

  </div>

</footer>

</body>
</html>