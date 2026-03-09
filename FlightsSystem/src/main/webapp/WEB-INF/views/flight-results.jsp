<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"   uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    <title>Search Results — SkyReserve</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/style.css"/>
</head>
<body>

<%@ include file="includes/header.jsp" %>

<div class="hero" style="padding:40px;">
    <h1>✈ ${source} → ${destination}</h1>
</div>

<div class="container section">

    <!-- Inline search bar for quick re-search -->
    <div class="card mb-3">
        <form:form method="POST" action="${pageContext.request.contextPath}/flights/search"
                   modelAttribute="searchForm" cssClass="search-grid">
            <div class="form-group">
                <label>From</label>
                <form:input path="source" cssClass="form-control" value="${source}" />
            </div>
            <div class="form-group">
                <label>To</label>
                <form:input path="destination" cssClass="form-control" value="${destination}" />
            </div>
            <div class="form-group">
                <label>&nbsp;</label>
                <button type="submit" class="btn btn-accent">Search Again</button>
            </div>
        </form:form>
    </div>

    <!-- Results -->
    <c:choose>
        <c:when test="${empty flights}">
            <div class="empty-state">
                <div class="icon">🔍</div>
                <p>No flights found for <strong>${source} → ${destination}</strong>.</p>
                <a href="${pageContext.request.contextPath}/home" class="btn btn-primary mt-2">
                    Back to Search
                </a>
            </div>
        </c:when>
        <c:otherwise>
            <h3 class="mb-2">${flights.size()} flight(s) found</h3>

            <c:forEach var="f" items="${flights}">
                <div class="flight-card">
                    <div>
                        <div class="flight-route">
                            <div>
                                <div class="city">${f.source}</div>
                                <div class="time">${f.departureFormatted}</div>
                            </div>
                            <div class="arrow">→</div>
                            <div>
                                <div class="city">${f.destination}</div>
                                <div class="time">${f.arrivalFormatted}</div>
                            </div>
                        </div>
                        <div class="flight-meta mt-1">
                            ✈ ${f.flightNumber} &nbsp;|&nbsp; 💺 Capacity: ${f.capacity}
                        </div>
                    </div>
                    <div class="text-right">
                        <div class="flight-price">₹${f.pricePerSeat}</div>
                        <div class="flight-meta">per seat</div>
                        <c:choose>
                            <c:when test="${not empty sessionScope.userId}">
                                          <a href="${pageContext.request.contextPath}/bookings/book/${f.flightId}"
                                              class="btn btn-primary btn-sm mt-1">Book Now</a>
                            </c:when>
                            <c:otherwise>
                                <a href="${pageContext.request.contextPath}/login"
                                   class="btn btn-outline btn-sm mt-1">Login to Book</a>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
            </c:forEach>
        </c:otherwise>
    </c:choose>
</div>

<%@ include file="includes/footer.jsp" %>
</body>
</html>
