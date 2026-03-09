<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    <title>Booking Confirmed — SkyReserve</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/style.css"/>
    <style>
        .confirmation-banner {
            background: linear-gradient(135deg,#1d9e4b,#28a745);
            color:#fff; text-align:center; padding:50px 20px;
        }
        .confirmation-banner h1 { font-size:42px; }
        .confirmation-banner p  { font-size:18px; opacity:.9; margin-top:10px; }
    </style>
</head>
<body>

<%@ include file="includes/header.jsp" %>

<!-- Success Banner -->
<div class="confirmation-banner">
    <div style="font-size:64px;">🎉</div>
    <h1>Booking Confirmed!</h1>
    <p>Booking ID: <strong>#${booking.bookingId}</strong></p>
</div>

<div class="container section">

    <!-- Booking summary -->
    <div class="card mb-3">
        <h3 class="card-title">Booking Summary</h3>
        <div class="form-row">
            <div>
                <p><strong>Route:</strong> ${booking.source} → ${booking.destination}</p>
                <p><strong>Flight:</strong> ${booking.flightNumber}</p>
                <p><strong>Journey Date:</strong> ${booking.journeyDate}</p>
            </div>
            <div>
                <p><strong>Seats Booked:</strong> ${booking.seats}</p>
                <p><strong>Total Price:</strong> ₹${booking.totalPrice}</p>
                <p><strong>Status:</strong>
                    <span class="badge badge-success">${booking.status}</span>
                </p>
            </div>
        </div>
    </div>

    <!-- Tickets -->
    <h3 class="mb-2">🎫 Your Tickets</h3>
    <c:forEach var="t" items="${tickets}">
        <div class="ticket-card">
            <div class="d-flex justify-between">
                <div>
                    <strong>PNR: ${t.pnrNo}</strong> &nbsp;&mdash;&nbsp; ${t.passengerName}
                </div>
                <span class="badge badge-success">${t.status}</span>
            </div>
            <div class="flight-meta mt-1">
                Seat: ${t.seatNo} &nbsp;|&nbsp; Gender: ${t.gender} &nbsp;|&nbsp; Age: ${t.age}
            </div>
        </div>
    </c:forEach>

    <div class="d-flex gap-2 mt-3">
        <a href="${pageContext.request.contextPath}/user/my-bookings" class="btn btn-primary">
            My Bookings
        </a>
        <a href="${pageContext.request.contextPath}/home" class="btn btn-outline">
            Search More Flights
        </a>
    </div>
</div>

<%@ include file="includes/footer.jsp" %>
</body>
</html>
