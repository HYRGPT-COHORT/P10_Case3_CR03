<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    <title>Book Flight — SkyReserve</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/style.css"/>
</head>
<body>

<%@ include file="includes/header.jsp" %>

<div class="container section">

    <!-- Step indicator -->
    <div class="steps mb-3">
        <div class="step active">1. Select Seats</div>
        <div class="step">2. Passenger Details</div>
        <div class="step">3. Confirmation</div>
    </div>

    <c:if test="${not empty error}">
        <div class="alert alert-danger">⚠ ${error}</div>
    </c:if>

    <!-- Flight summary card -->
    <div class="flight-card mb-3">
        <div>
            <div class="flight-route">
                <div class="city">${flight.source}</div>
                <div class="arrow">→</div>
                <div class="city">${flight.destination}</div>
            </div>
            <div class="flight-meta mt-1">
                ✈ ${flight.flightNumber} &nbsp;|&nbsp;
                🕐 ${flight.departureFormatted} &nbsp;→&nbsp; ${flight.arrivalFormatted}
            </div>
        </div>
        <div class="text-right">
            <div class="flight-price">₹${flight.pricePerSeat}<span style="font-size:14px;font-weight:400">/seat</span></div>
            <div class="flight-meta">💺 Available: ${available}</div>
        </div>
    </div>

    <!-- Booking form -->
    <div class="card" style="max-width:500px;">
        <h3 class="card-title">Select Your Seats</h3>
        <form method="POST" action="${pageContext.request.contextPath}/bookings/passengers">
            <input type="hidden" name="flightId" value="${flight.flightId}" />

            <div class="form-group">
                <label>Journey Date *</label>
                <input type="date" name="journeyDate" class="form-control" required
                       min="${minJourneyDate}"
                       value="${journeyDateValue}"/>
            </div>
            <div class="form-group">
                <label>Number of Passengers *</label>
                <input type="number" name="seats" class="form-control"
                       min="1" max="${available}" value="1" required />
                <span class="error-msg">Max: ${available} seat(s)</span>
            </div>

            <div class="d-flex gap-2 mt-3">
                <button type="submit" class="btn btn-primary">Next → Passenger Details</button>
                <a href="${pageContext.request.contextPath}/home" class="btn btn-secondary">Cancel</a>
            </div>
        </form>
    </div>
</div>

<%@ include file="includes/footer.jsp" %>
</body>
</html>
