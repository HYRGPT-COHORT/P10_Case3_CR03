<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    <title>Admin Dashboard — SkyReserve</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/style.css"/>
</head>
<body>

<%@ include file="includes/header.jsp" %>

<div class="container section">

    <h2 class="mb-3">🔧 Admin Dashboard</h2>

    <c:if test="${not empty success}">
        <div class="alert alert-success">✔ ${success}</div>
    </c:if>

    <!-- Stats -->
    <div class="stats-row">
        <div class="stat-card">
            <div class="stat-number">${totalBookings}</div>
            <div class="stat-label">Booked Flights</div>
        </div>
        <div class="stat-card">
            <a href="${pageContext.request.contextPath}/admin/flights/add">
                <div class="stat-number">➕</div>
                <div class="stat-label">Add New Flight</div>
            </a>
        </div>
        <div class="stat-card">
            <a href="${pageContext.request.contextPath}/admin/flights">
                <div class="stat-number">✈</div>
                <div class="stat-label">View Flights</div>
            </a>
        </div>
    </div>

    <!-- Recent bookings table -->
    <div class="card">
        <div class="d-flex justify-between align-center mb-2">
            <h3 class="card-title" style="margin-bottom:0">Recent Bookings</h3>
            <a href="${pageContext.request.contextPath}/admin/bookings" class="btn btn-outline btn-sm">
                View All
            </a>
        </div>

        <c:choose>
            <c:when test="${empty recentBookings}">
                <div class="empty-state" style="padding:30px;">
                    <p>No bookings yet.</p>
                </div>
            </c:when>
            <c:otherwise>
                <div class="table-wrapper">
                    <table class="table">
                        <thead>
                            <tr>
                                <th>#</th><th>User</th><th>Flight</th>
                                <th>Route</th><th>Seats</th>
                                <th>Journey Date</th>
                                <th>Departure</th><th>Arrival</th>
                                <th>Total</th><th>Status</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="b" items="${recentBookings}">
                                <tr>
                                    <td>${b.bookingId}</td>
                                    <td>${b.userEmail}</td>
                                    <td>${b.flightNumber}</td>
                                    <td>${b.source} → ${b.destination}</td>
                                    <td>${b.seats}</td>
                                    <td>${b.journeyDate}</td>
                                    <td>${b.departureTime24}</td>
                                    <td>${b.arrivalTime24}</td>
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
                                    </td>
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
