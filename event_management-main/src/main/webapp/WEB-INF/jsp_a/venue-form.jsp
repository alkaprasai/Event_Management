 <%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
 <%@ taglib prefix="c" uri="jakarta.tags.core" %>

 <!DOCTYPE html>
 <html lang="en">
 <head>
     <meta charset="UTF-8">
     <title>${empty venue ? 'Add Venue' : 'Edit Venue'}</title>

     <link rel="stylesheet"
           href="${pageContext.request.contextPath}/css_a/styles.css?v=3">
 </head>

 <body>

 <main class="venue-form-page">

     <section class="venue-form-header">
         <div>
             <h1>${empty venue ? 'Add Venue' : 'Edit Venue'}</h1>
             <p>Fill venue details properly. Features can be added line by line.</p>
         </div>

         <a href="${pageContext.request.contextPath}/admin/venues"
            class="btn btn-light">
             Back
         </a>
     </section>

     <section class="venue-form-card">

         <c:if test="${not empty venue.venueImage}">
             <div class="venue-current-preview">
                 <div>
                     <span>Current Venue Image</span>
                     <h3>${venue.venueName}</h3>
                 </div>

                 <img src="${pageContext.request.contextPath}/${venue.venueImage}"
                      alt="Current venue image">
             </div>
         </c:if>

         <form action="${pageContext.request.contextPath}/admin/venues"
               method="post"
               enctype="multipart/form-data"
               class="venue-form-grid">

             <input type="hidden" name="venueId" value="${venue.venueId}">
             <input type="hidden" name="oldImage" value="${venue.venueImage}">

             <div class="form-group">
                 <label>Venue Name</label>
                 <input type="text"
                        name="venueName"
                        value="${venue.venueName}"
                        placeholder="Enter venue name"
                        required>
             </div>

             <div class="form-group">
                 <label>Location</label>
                 <input type="text"
                        name="venueLocation"
                        value="${venue.venueLocation}"
                        placeholder="Enter location"
                        required>
             </div>

             <div class="form-group">
                 <label>Capacity</label>
                 <input type="number"
                        name="capacity"
                        value="${venue.capacity}"
                        placeholder="Enter guest capacity"
                        min="1"
                        required>
             </div>

             <div class="form-group">
                 <label>Venue Charge</label>
                 <input type="number"
                        name="venueCharge"
                        value="${venue.venueCharge}"
                        placeholder="Minimum Rs. 10000"
                        min="10000"
                        required>
             </div>

             <div class="form-group">
                 <label>Venue Type</label>
                 <input type="text"
                        name="venueType"
                        value="${venue.venueType}"
                        placeholder="Indoor Hall, Hotel Hall, Banquet.."
                        required>
             </div>

             <div class="form-group">
                 <label>Contact Number</label>
                 <input type="tel"
                        name="contactNumber"
                        value="${venue.contactNumber}"
                        placeholder="98XXXXXXXX"
                        pattern="[0-9]{10}"
                        maxlength="10"
                        minlength="10"
                        required>
             </div>

             <div class="form-group full-width">
                 <label>Description</label>
                 <textarea name="description"
                           placeholder="Write venue description..."
                           required>${venue.description}</textarea>
             </div>

             <div class="form-group full-width">
                 <label>Features</label>
                 <textarea name="features"
                           placeholder="Write each feature on a new line:
 Free Parking
 Air Conditioning
 Decoration Service">${venue.features}</textarea>
                 <small>Each line represents a feature.</small>
             </div>

             <div class="form-group full-width">
                 <label>${empty venue ? 'Venue Image' : 'Change Venue Image'}</label>
                 <input type="file"
                        name="imageFile"
                        accept="image/*"
                        <c:if test="${empty venue}">required</c:if>>
             </div>

             <div class="form-actions full-width">
                 <button class="btn btn-primary" type="submit">
                     ${empty venue ? 'Add Venue' : 'Update Venue'}
                 </button>

                 <a class="btn btn-light"
                    href="${pageContext.request.contextPath}/admin/venues">
                     Cancel
                 </a>
             </div>

         </form>

     </section>

 </main>

 </body>
 </html>