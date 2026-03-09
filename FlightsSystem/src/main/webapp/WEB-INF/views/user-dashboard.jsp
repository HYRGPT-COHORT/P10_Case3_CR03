<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"   uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    <title>My Dashboard — SkyReserve</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/style.css"/>
</head>
<body>

<%@ include file="includes/header.jsp" %>

<div class="container section">
    <h2 class="mb-3">👋 Welcome, ${sessionScope.userEmail}</h2>

    <c:if test="${not empty success}">
        <div class="alert alert-success">✔ ${success}</div>
    </c:if>

    <!-- Quick action cards -->
    <div class="stats-row">
        <div class="stat-card">
            <a href="${pageContext.request.contextPath}/home">
                <div class="stat-number">🔍</div>
                <div class="stat-label">Search Flights</div>
            </a>
        </div>
        <div class="stat-card">
            <a href="${pageContext.request.contextPath}/user/my-bookings">
                <div class="stat-number">📋</div>
                <div class="stat-label">My Bookings</div>
            </a>
        </div>
        <div class="stat-card">
            <a href="${pageContext.request.contextPath}/user/my-tickets">
                <div class="stat-number">🎫</div>
                <div class="stat-label">My Tickets</div>
            </a>
        </div>
    </div>

    <!-- Inline search -->
    <div class="card">
        <h3 class="card-title">✈ Quick Flight Search</h3>
        <form:form method="POST" action="${pageContext.request.contextPath}/flights/search"
                   modelAttribute="searchForm">
            <div class="search-grid user-dashboard-search-grid">
                <div class="form-group">
                    <label>From</label>
                    <form:input path="source" cssClass="form-control" placeholder="Departure city" />
                </div>
                <div class="form-group">
                    <label>To</label>
                    <form:input path="destination" cssClass="form-control" placeholder="Arrival city" />
                </div>
                <div class="form-group">
                    <label>&nbsp;</label>
                    <button type="submit" class="btn btn-primary">Search</button>
                </div>
            </div>
        </form:form>
    </div>
</div>

<%@ include file="includes/footer.jsp" %>
</body>
</html>
