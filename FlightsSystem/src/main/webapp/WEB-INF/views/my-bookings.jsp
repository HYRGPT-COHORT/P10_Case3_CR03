<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    <c:choose>
        <c:when test="${sessionScope.userRole == 'ADMIN'}">
            <title>Sky Journey Status — SkyReserve</title>
        </c:when>
        <c:otherwise>
            <title>My Bookings — SkyReserve</title>
        </c:otherwise>
    </c:choose>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/style.css"/>
</head>
<body>

<%@ include file="includes/header.jsp" %>

<div class="container section">
    <c:choose>
        <c:when test="${sessionScope.userRole == 'ADMIN'}">
            <h2 class="mb-3">📋 Sky Journey Status</h2>
        </c:when>
        <c:otherwise>
            <h2 class="mb-3">📋 My Bookings</h2>
        </c:otherwise>
    </c:choose>

    <c:if test="${not empty success}">
        <div class="alert alert-success">✔ ${success}</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="alert alert-danger">⚠ ${error}</div>
    </c:if>

    <div class="card">
        <c:choose>
            <c:when test="${empty bookings}">
                <div class="empty-state">
                    <div class="icon">📋</div>
                    <p>You haven't made any bookings yet.</p>
                    <a href="${pageContext.request.contextPath}/home"
                       class="btn btn-primary mt-2">Search Flights</a>
                </div>
            </c:when>
            <c:otherwise>
                <div class="table-wrapper">
                    <table class="table">
                        <thead>
                            <tr>
                                <th>Booking ID</th>
                                <c:if test="${sessionScope.userRole == 'ADMIN'}">
                                    <th>User</th>
                                </c:if>
                                <th>Flight</th>
                                <th>Route</th>
                                <th>Journey Date</th>
                                <th>Seats</th>
                                <th>Total</th>
                                <th>Status</th>
                                <c:if test="${sessionScope.userRole != 'ADMIN'}">
                                    <th>Action</th>
                                </c:if>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="b" items="${bookings}">
                                <tr>
                                    <td>#${b.bookingId}</td>
                                    <c:if test="${sessionScope.userRole == 'ADMIN'}">
                                        <td>${b.userEmail}</td>
                                    </c:if>
                                    <td>${b.flightNumber}</td>
                                    <td>${b.source} → ${b.destination}</td>
                                    <td>${b.journeyDate}</td>
                                    <td>${b.seats}</td>
                                    <td>₹${b.totalPrice}</td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${b.status == 'BOOKED'}">
                                                <span class="badge badge-success">${b.status}</span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="badge badge-danger">${b.status}</span>
                                            </c:otherwise>
                                        </c:choose>
                                                     <c:if test="${sessionScope.userRole != 'ADMIN'}">
                                                          <a href="${pageContext.request.contextPath}/bookings/confirmation/${b.bookingId}"
                                                              class="btn btn-outline btn-sm" style="margin-left:8px;">View Ticket</a>
                                                     </c:if>
                                    </td>
                                    <c:if test="${sessionScope.userRole != 'ADMIN'}">
                                        <td>
                                            <c:if test="${b.status == 'BOOKED'}">
                                                <form method="POST"
                                                      action="${pageContext.request.contextPath}/bookings/cancel/${b.bookingId}"
                                                      onsubmit="return confirm('Cancel booking #${b.bookingId}?');">
                                                    <button type="submit" class="btn btn-danger btn-sm">Cancel</button>
                                                </form>
                                            </c:if>
                                            <c:if test="${b.status != 'BOOKED'}">
                                                <button type="button" class="btn btn-secondary btn-sm" disabled>Cancelled</button>
                                            </c:if>
                                        </td>
                                    </c:if>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</div>

<%@ include file="includes/footer.jsp" %>
</body>
</html>
