<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    <title>My Tickets — SkyReserve</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/style.css"/>
</head>
<body>

<%@ include file="includes/header.jsp" %>

<div class="container section">

    <h2 class="mb-3">🎫 My Tickets</h2>

    <c:choose>
        <c:when test="${empty tickets}">
            <div class="empty-state">
                <div class="icon">🎫</div>
                <p>No tickets found. Book a flight to get your tickets.</p>
                <a href="${pageContext.request.contextPath}/home"
                   class="btn btn-primary mt-2">Search Flights</a>
            </div>
        </c:when>
        <c:otherwise>
            <c:forEach var="t" items="${tickets}">
                <div class="ticket-card">
                    <div class="d-flex justify-between align-center">
                        <div>
                            <strong>PNR: ${t.pnrNo}</strong>
                        </div>
                        <c:choose>
                            <c:when test="${t.status == 'BOOKED'}">
                                <span class="badge badge-success">${t.status}</span>
                            </c:when>
                            <c:otherwise>
                                <span class="badge badge-danger">${t.status}</span>
                            </c:otherwise>
                        </c:choose>
                    </div>
                    <div class="form-row mt-2">
                        <div>
                            <p><strong>Passenger:</strong> ${t.passengerName}</p>
                            <p><strong>Gender:</strong> ${t.gender}</p>
                            <p><strong>Age:</strong> ${t.age}</p>
                        </div>
                        <div>
                            <p><strong>Journey Date:</strong> ${t.journeyDate}</p>
                            <p><strong>Seat No:</strong> ${t.seatNo}</p>
                            <p><strong>Booking #:</strong> ${t.bookingId}</p>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </c:otherwise>
    </c:choose>

    <div class="mt-3">
        <a href="${pageContext.request.contextPath}/user/my-bookings" class="btn btn-outline">
            ← Back to Bookings
        </a>
    </div>
</div>

<%@ include file="includes/footer.jsp" %>
</body>
</html>
