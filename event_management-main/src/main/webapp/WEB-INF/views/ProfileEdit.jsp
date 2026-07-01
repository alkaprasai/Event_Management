<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Edit Profile</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/common.css?v=1">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/profile.css?v=1">
</head>

<body>

<div class="box">

    <h2>Edit Profile</h2>

    <form action="${pageContext.request.contextPath}/UpdateProfile"
          method="post">

        <input type="text"
               name="fullName"
               value="${sessionScope.user.fullName}"
               placeholder="Full Name"
               required>

        <input type="email"
               name="email"
               value="${sessionScope.user.email}"
               placeholder="Email"
               required>

        <input type="text"
               name="phone"
               value="${sessionScope.user.phone}"
               placeholder="Phone"
               required>

        <select name="gender" required>

            <option value="Male"
                ${sessionScope.user.gender == 'Male' ? 'selected' : ''}>
                Male
            </option>

            <option value="Female"
                ${sessionScope.user.gender == 'Female' ? 'selected' : ''}>
                Female
            </option>

        </select>

        <textarea name="address"
                  placeholder="Address"
                  required>${sessionScope.user.address}</textarea>

        <button type="submit">
            Update Profile
        </button>

    </form>

</div>

</body>
</html>