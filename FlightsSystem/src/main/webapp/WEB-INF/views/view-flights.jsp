<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    <title>Manage Flights — SkyReserve Admin</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/style.css"/>
</head>
<body>

<%@ include file="includes/header.jsp" %>

<div class="container section">

    <div class="d-flex justify-between align-center mb-3">
        <h2>✈ View Flights</h2>
        <a href="${pageContext.request.contextPath}/admin/flights/add"
           class="btn btn-primary">+ Add New Flight</a>
    </div>

    <c:if test="${not empty success}">
        <div class="alert alert-success">✔ ${success}</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="alert alert-danger">⚠ ${error}</div>
    </c:if>

    <div class="d-flex gap-2 mb-3">
        <a href="${pageContext.request.contextPath}/admin/flights?tab=upcoming"
           class="btn ${activeTab == 'upcoming' ? 'btn-primary' : 'btn-outline'}">Upcoming Journeys</a>
        <a href="${pageContext.request.contextPath}/admin/flights?tab=completed"
           class="btn ${activeTab == 'completed' ? 'btn-primary' : 'btn-outline'}">Completed Journey</a>
    </div>

    <c:if test="${activeTab == 'upcoming'}">
        <div class="card">
            <c:choose>
                <c:when test="${empty upcomingJourneys}">
                    <div class="empty-state">
                        <div class="icon">✈</div>
                        <p>No upcoming booked journeys found.</p>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="table-wrapper">
                        <table class="table">
                            <thead>
                                <tr>
                                    <th>Booking ID</th><th>User</th><th>Flight No.</th><th>Route</th>
                                    <th>Journey Date</th><th>Seats</th><th>Total</th><th>Status</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="j" items="${upcomingJourneys}">
                                    <tr>
                                        <td>${j.bookingId}</td>
                                        <td>${j.userEmail}</td>
                                        <td><strong>${j.flightNumber}</strong></td>
                                        <td>${j.source} → ${j.destination}</td>
                                        <td>${j.journeyDate}</td>
                                        <td>${j.seats}</td>
                                        <td>₹${j.totalPrice}</td>
                                        <td><span class="badge badge-success">${j.status}</span></td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>
    </c:if>

    <c:if test="${activeTab == 'completed'}">
        <div class="card">
            <c:choose>
                <c:when test="${empty completedJourneys}">
                    <div class="empty-state">
                        <div class="icon">🛬</div>
                        <p>No completed journeys found.</p>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="table-wrapper">
                        <table class="table">
                            <thead>
                                <tr>
                                    <th>Booking ID</th><th>User</th><th>Flight No.</th><th>Route</th>
                                    <th>Journey Date</th><th>Seats</th><th>Total</th><th>Status</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="j" items="${completedJourneys}">
                                    <tr>
                                        <td>${j.bookingId}</td>
                                        <td>${j.userEmail}</td>
                                        <td><strong>${j.flightNumber}</strong></td>
                                        <td>${j.source} → ${j.destination}</td>
                                        <td>${j.journeyDate}</td>
                                        <td>${j.seats}</td>
                                        <td>₹${j.totalPrice}</td>
                                        <td><span class="badge badge-success">${j.status}</span></td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>
    </c:if>
</div>

<%@ include file="includes/footer.jsp" %>
</body>
</html>
