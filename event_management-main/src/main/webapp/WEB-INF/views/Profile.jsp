<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="user" value="${requestScope.user}" />

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Profile</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css?v=2">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/profile.css?v=2">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
</head>
<body>

<div class="profile-card">

   <div class="top-banner">

       <a href="${pageContext.request.contextPath}/index"
          class="close-profile">
           <i class="fa-solid fa-xmark"></i>
       </a>

   </div>

    <div class="profile-header">
        <div class="profile-image">
            <c:choose>
                <c:when test="${not empty user.profilePic}">
                    <img src="${pageContext.request.contextPath}/uploads/${user.profilePic}" alt="Profile">
                </c:when>
                <c:otherwise>
                    <img src="${pageContext.request.contextPath}/assets/default-avatar.png" alt="Profile">
                </c:otherwise>
            </c:choose>
        </div>

        <h2>${user.fullName}</h2>
        <p>${user.email}</p>
    </div>

    <c:if test="${not empty sessionScope.success}">
        <p class="profile-msg success">${sessionScope.success}</p>
    </c:if>

    <c:if test="${not empty sessionScope.error}">
        <p class="profile-msg error">${sessionScope.error}</p>
    </c:if>

    <form action="${pageContext.request.contextPath}/UpdateProfile"
          method="post"
          enctype="multipart/form-data">

        <div class="profile-info">

            <!-- FULL NAME -->
            <input type="checkbox" id="editFullName" class="edit-check">
            <div class="info-row">
                <div class="info-left">
                    <div class="icon-box"><i class="fa-solid fa-user"></i></div>

                    <div class="info-text">
                        <span>FULL NAME</span>
                        <p class="display-val">${user.fullName}</p>
                        <input class="edit-input" type="text" name="fullName" value="${user.fullName}">
                    </div>
                </div>

                <div class="action-area">
                    <label for="editFullName" class="edit-link">Edit</label>
                    <div class="edit-actions">
                        <label for="editFullName" class="mini-btn cancel-btn">
                            <i class="fa-solid fa-xmark"></i>
                        </label>
                        <button type="submit" class="mini-btn ok-btn">OK</button>
                    </div>
                </div>
            </div>

            <!-- EMAIL -->
            <input type="checkbox" id="editEmail" class="edit-check">
            <div class="info-row">
                <div class="info-left">
                    <div class="icon-box"><i class="fa-solid fa-envelope"></i></div>

                    <div class="info-text">
                        <span>EMAIL</span>
                        <p class="display-val">${user.email}</p>
                        <input class="edit-input" type="email" name="email" value="${user.email}">
                    </div>
                </div>

                <div class="action-area">
                    <label for="editEmail" class="edit-link">Edit</label>
                    <div class="edit-actions">
                        <label for="editEmail" class="mini-btn cancel-btn">
                            <i class="fa-solid fa-xmark"></i>
                        </label>
                        <button type="submit" class="mini-btn ok-btn">OK</button>
                    </div>
                </div>
            </div>

            <!-- PHONE -->
            <input type="checkbox" id="editPhone" class="edit-check">
            <div class="info-row">
                <div class="info-left">
                    <div class="icon-box"><i class="fa-solid fa-phone"></i></div>

                    <div class="info-text">
                        <span>PHONE</span>
                        <p class="display-val">${user.phone}</p>
                        <input class="edit-input" type="text" name="phone" value="${user.phone}">
                    </div>
                </div>

                <div class="action-area">
                    <label for="editPhone" class="edit-link">Edit</label>
                    <div class="edit-actions">
                        <label for="editPhone" class="mini-btn cancel-btn">
                            <i class="fa-solid fa-xmark"></i>
                        </label>
                        <button type="submit" class="mini-btn ok-btn">OK</button>
                    </div>
                </div>
            </div>

            <!-- GENDER -->
            <input type="checkbox" id="editGender" class="edit-check">
            <div class="info-row">
                <div class="info-left">
                    <div class="icon-box"><i class="fa-solid fa-venus-mars"></i></div>

                    <div class="info-text">
                        <span>GENDER</span>
                        <p class="display-val">${user.gender}</p>

                        <select class="edit-input" name="gender">
                            <option value="Male" <c:if test="${user.gender == 'Male'}">selected</c:if>>Male</option>
                            <option value="Female" <c:if test="${user.gender == 'Female'}">selected</c:if>>Female</option>
                            <option value="Other" <c:if test="${user.gender == 'Other'}">selected</c:if>>Other</option>
                        </select>
                    </div>
                </div>

                <div class="action-area">
                    <label for="editGender" class="edit-link">Edit</label>
                    <div class="edit-actions">
                        <label for="editGender" class="mini-btn cancel-btn">
                            <i class="fa-solid fa-xmark"></i>
                        </label>
                        <button type="submit" class="mini-btn ok-btn">OK</button>
                    </div>
                </div>
            </div>

            <!-- ADDRESS -->
            <input type="checkbox" id="editAddress" class="edit-check">
            <div class="info-row">
                <div class="info-left">
                    <div class="icon-box"><i class="fa-solid fa-location-dot"></i></div>

                    <div class="info-text">
                        <span>ADDRESS</span>
                        <p class="display-val">
                            <c:choose>
                                <c:when test="${not empty user.address}">${user.address}</c:when>
                                <c:otherwise>-</c:otherwise>
                            </c:choose>
                        </p>
                        <input class="edit-input" type="text" name="address" value="${user.address}">
                    </div>
                </div>

                <div class="action-area">
                    <label for="editAddress" class="edit-link">Edit</label>
                    <div class="edit-actions">
                        <label for="editAddress" class="mini-btn cancel-btn">
                            <i class="fa-solid fa-xmark"></i>
                        </label>
                        <button type="submit" class="mini-btn ok-btn">OK</button>
                    </div>
                </div>
            </div>

            <!-- PROFILE IMAGE -->
            <input type="checkbox" id="editImage" class="edit-check">
            <div class="info-row">
                <div class="info-left">
                    <div class="icon-box"><i class="fa-solid fa-image"></i></div>

                    <div class="info-text">
                        <span>PROFILE IMAGE</span>
                        <p class="display-val">
                            <c:choose>
                                <c:when test="${not empty user.profilePic}">${user.profilePic}</c:when>
                                <c:otherwise>-</c:otherwise>
                            </c:choose>
                        </p>
                        <input class="edit-input" type="file" name="profilePic" accept="image/*">
                    </div>
                </div>

                <div class="action-area">
                    <label for="editImage" class="edit-link">Edit</label>
                    <div class="edit-actions">
                        <label for="editImage" class="mini-btn cancel-btn">
                            <i class="fa-solid fa-xmark"></i>
                        </label>
                        <button type="submit" class="mini-btn ok-btn">OK</button>
                    </div>
                </div>
            </div>

        </div>

            <a href="${pageContext.request.contextPath}/Activity"
               class="recent-activity-btn">
                <i class="fa-solid fa-clock-rotate-left"></i>
                <span>Track Recent Activity</span>
            </a>


        <div class="save-btn-box">
            <button type="submit" class="logout-btn save-btn">
                <i class="fa-solid fa-floppy-disk"></i> Save Changes
            </button>
        </div>

    </form>

    <form action="${pageContext.request.contextPath}/Logout" method="post">
        <button type="submit" class="logout-btn">
            <i class="fa-solid fa-right-from-bracket"></i> Logout
        </button>
    </form>

</div>

</body>
</html>