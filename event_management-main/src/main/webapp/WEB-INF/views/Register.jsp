<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Create Profile – EventBridge</title>

    <link rel="stylesheet"
          href="/event_management/css/register.css?v=1">

    <link rel="stylesheet"
          href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

    <link rel="preconnect"
          href="https://fonts.googleapis.com">

    <link rel="preconnect"
          href="https://fonts.gstatic.com"
          crossorigin>

    <link href="https://fonts.googleapis.com/css2?family=Cormorant+Garamond:ital,wght@1,500&family=Poppins:wght@300;400;500;600;700&display=swap"
          rel="stylesheet">
</head>

<body>

<div class="register-bg" id="registerBg"></div>

<div class="container">

    <div class="register-box">

        <a href="${pageContext.request.contextPath}/index" class="close-btn">
            <i class="fa-solid fa-xmark"></i>
        </a>

        <h1>Create Your Profile</h1>

        <p class="brand">EventBridge</p>

        <c:if test="${not empty sessionScope.error}">
            <p class="error-msg">
                ${sessionScope.error}
            </p>

            <c:remove var="error" scope="session"/>
        </c:if>

        <div class="profile-upload">

            <label class="profile-circle" for="profilePicInput">

                <i class="fa-solid fa-user user-icon" id="userIcon"></i>

                <img id="preview" src="#" alt="Preview">

                <div class="camera-icon">
                    <i class="fa-solid fa-camera"></i>
                </div>

            </label>

            <p class="upload-text">Upload Profile</p>

        </div>

        <form id="registerForm"
              action="Register"
              method="post"
              enctype="multipart/form-data">

            <input type="file"
                   id="profilePicInput"
                   name="profilePic"
                   accept="image/*">

            <div class="row">

                <div class="input-group">

                    <label for="firstName">First Name</label>

                    <input type="text"
                           id="firstName"
                           name="firstName"
                           placeholder="Ankit"
                           required>

                </div>

                <div class="input-group">

                    <label for="lastName">Last Name</label>

                    <input type="text"
                           id="lastName"
                           name="lastName"
                           placeholder="Sharma"
                           required>

                </div>

            </div>

            <div class="input-group full">

                <label for="email">Email Address</label>

                <input type="email"
                       id="email"
                       name="email"
                       placeholder="ankitsharma@gmail.com"
                       required>

            </div>

            <div class="row">

                <div class="input-group">

                    <label for="phone">Phone Number</label>

                    <input type="text"
                           id="phone"
                           name="phone"
                           maxlength="10"
                           pattern="[0-9]{10}"
                           placeholder="9845000000"
                           required>
                </div>

                <div class="input-group">

                    <label for="gender">Gender</label>

                    <select id="gender"
                            name="gender"
                            required>

                        <option value="">Select Gender</option>
                        <option value="Male">Male</option>
                        <option value="Female">Female</option>
                        <option value="Other">Other</option>

                    </select>

                </div>

            </div>

            <div class="input-group full">

                <label for="address">Mailing Address</label>

                <input type="text"
                       id="address"
                       name="address"
                       placeholder="eg: Kamalpokhari, Kathmandu">

            </div>

            <div class="row">

                <div class="input-group">

                    <label for="password">Password</label>

                    <input type="password"
                           id="password"
                           name="password"
                           required>

                </div>

                <div class="input-group">

                    <label for="confirmPassword">Confirm Password</label>

                    <input type="password"
                           id="confirmPassword"
                           name="confirmPassword"
                           required>

                </div>

            </div>

            <button type="submit" class="create-btn">
                Create Account
            </button>

            <p class="login-text">
                Already have an account?
                <a href="Login">Login</a>
            </p>

        </form>

    </div>

</div>

<script>
    const contextPath = "<%= request.getContextPath() %>";
    const referrer = document.referrer;
    const bg = document.getElementById("registerBg");

    let bgImage = contextPath + "/assets/homepg.jpg";

    if (referrer.includes("Venue")) {
        bgImage = contextPath + "/assets/venuebg.jpg";
    } else if (referrer.includes("aboutus")) {
        bgImage = contextPath + "/assets/aboutbg.jpg";
    } else if (referrer.includes("contactus")) {
        bgImage = contextPath + "/assets/contactbg.jpg";
    } else if (referrer.includes("index")) {
        bgImage = contextPath + "/assets/homepg.jpg";
    }

    bg.style.backgroundImage = "url('" + bgImage + "')";
</script>

<script>
    const fileInput = document.getElementById("profilePicInput");
    const preview = document.getElementById("preview");
    const userIcon = document.getElementById("userIcon");

    fileInput.addEventListener("change", function () {
        const file = this.files[0];

        if (!file) {
            return;
        }

        const reader = new FileReader();

        reader.onload = function (e) {
            preview.src = e.target.result;
            preview.style.display = "block";
            userIcon.style.display = "none";
        };

        reader.readAsDataURL(file);
    });
</script>

<script>
    document.getElementById("registerForm")
        .addEventListener("submit", function (e) {

            const pw = document.getElementById("password").value;
            const cpw = document.getElementById("confirmPassword").value;

            if (pw !== cpw) {
                e.preventDefault();
                alert("Passwords do not match");
            }
        });
</script>

</body>
</html>