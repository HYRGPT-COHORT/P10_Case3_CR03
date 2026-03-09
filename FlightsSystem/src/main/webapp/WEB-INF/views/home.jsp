<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"   uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    <title>SkyReserve — Find & Book Flights</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/style.css"/>
</head>
<body>

<%@ include file="includes/header.jsp" %>

<!-- Hero Banner -->
<section class="hero">
    <h1>✈ Your Journey Starts Here</h1>
    <p>Search hundreds of flights and book instantly at the best prices.</p>
</section>

<!-- Search Card -->
<div class="container">
    <div class="card search-card">
        <h2 class="card-title text-center">🔍 Search Flights</h2>

        <c:if test="${not empty param.error}">
            <div class="alert alert-danger">⚠ ${param.error}</div>
        </c:if>

        <form:form method="POST" action="${pageContext.request.contextPath}/flights/search"
                   modelAttribute="searchForm">
            <div class="search-grid home-search-grid">
                <div class="form-group">
                    <label for="source">From</label>
                    <form:input path="source" id="source" cssClass="form-control"
                                placeholder="e.g. Delhi" />
                    <form:errors path="source" cssClass="error-msg" />
                </div>
                <div class="form-group">
                    <label for="destination">To</label>
                    <form:input path="destination" id="destination" cssClass="form-control"
                                placeholder="e.g. Mumbai" />
                    <form:errors path="destination" cssClass="error-msg" />
                </div>
                <div class="form-group">
                    <label>&nbsp;</label>
                    <button type="submit" class="btn btn-primary">Search</button>
                </div>
            </div>
        </form:form>
    </div>

    <!-- Feature strip -->
    <div class="stats-row">
        <div class="stat-card">
            <div class="stat-number">🛫</div>
            <div class="stat-label">100+ Flights Daily</div>
        </div>
        <div class="stat-card">
            <div class="stat-number">🌍</div>
            <div class="stat-label">50+ Destinations</div>
        </div>
        <div class="stat-card">
            <div class="stat-number">⚡</div>
            <div class="stat-label">Instant Booking</div>
        </div>
        <div class="stat-card">
            <div class="stat-number">🔒</div>
            <div class="stat-label">Secure Payments</div>
        </div>
    </div>
</div>

<%@ include file="includes/footer.jsp" %>
</body>
</html>
