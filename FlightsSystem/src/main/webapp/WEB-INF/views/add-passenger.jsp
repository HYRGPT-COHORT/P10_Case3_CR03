<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    <title>Passenger Details — SkyReserve</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/style.css"/>
</head>
<body>

<%@ include file="includes/header.jsp" %>

<div class="container section">

    <!-- Step indicator -->
    <div class="steps mb-3">
        <div class="step done">1. Select Seats</div>
        <div class="step active">2. Passenger Details</div>
        <div class="step">3. Confirmation</div>
    </div>

    <!-- Flight summary -->
    <div class="flight-card mb-3">
        <div>
            <div class="flight-route">
                <div class="city">${flight.source}</div>
                <div class="arrow">→</div>
                <div class="city">${flight.destination}</div>
            </div>
            <div class="flight-meta mt-1">
                ✈ ${flight.flightNumber} &nbsp;|&nbsp; Journey: ${journeyDate}
            </div>
        </div>
        <div class="text-right">
            <div class="flight-price">₹${flight.pricePerSeat} × ${seats}</div>
            <div class="flight-meta">= ₹${estimatedTotal}</div>
        </div>
    </div>

    <form method="POST" action="${pageContext.request.contextPath}/bookings/confirm">
        <input type="hidden" name="flightId"    value="${flight.flightId}" />
        <input type="hidden" name="seats"       value="${seats}" />
        <input type="hidden" name="journeyDate" value="${journeyDate}" />

        <c:forEach var="i" begin="0" end="${seats - 1}">
            <div class="passenger-section">
                <h4>Passenger ${i + 1}</h4>
                <div class="form-row">
                    <div class="form-group">
                        <label>Full Name *</label>
                        <input type="text" name="passengerNames"
                               class="form-control" placeholder="e.g. Navya Sharma" required />
                    </div>
                    <div class="form-group">
                        <label>Age *</label>
                        <input type="number" name="ages"
                               class="form-control" min="1" max="120" required />
                    </div>
                </div>
                <div class="form-group">
                    <label>Gender</label>
                    <select name="genders" class="form-control">
                        <option value="MALE">Male</option>
                        <option value="FEMALE">Female</option>
                        <option value="OTHER">Other</option>
                    </select>
                </div>
            </div>
        </c:forEach>

        <div class="d-flex gap-2 mt-3">
            <button type="submit" class="btn btn-primary">Confirm Booking →</button>
            <a href="javascript:history.back()" class="btn btn-secondary">← Back</a>
        </div>
    </form>
</div>

<%@ include file="includes/footer.jsp" %>
</body>
</html>
