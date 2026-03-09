<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"   uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    <title>Add Flight — SkyReserve Admin</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/style.css"/>
</head>
<body>

<%@ include file="includes/header.jsp" %>

<div class="container section">
    <div class="d-flex align-center gap-2 mb-3">
        <a href="${pageContext.request.contextPath}/admin/flights" class="btn btn-outline btn-sm">← Back</a>
        <h2>✈ Add New Flight</h2>
    </div>

    <div class="card" style="max-width:700px;margin:0 auto;">

        <c:if test="${not empty error}">
            <div class="alert alert-danger">⚠ ${error}</div>
        </c:if>

        <form:form method="POST" action="${pageContext.request.contextPath}/admin/flights/add"
                   modelAttribute="flight">

            <div class="form-row">
                <div class="form-group">
                    <label>Flight Number *</label>
                    <form:input path="flightNumber" cssClass="form-control"
                                placeholder="e.g. AI-202" />
                    <form:errors path="flightNumber" cssClass="error-msg" />
                </div>
                <div class="form-group">
                    <label>Capacity *</label>
                    <form:input path="capacity" type="number" cssClass="form-control" min="1" />
                    <form:errors path="capacity" cssClass="error-msg" />
                </div>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label>Source City *</label>
                    <form:input path="source" cssClass="form-control" placeholder="e.g. Delhi" />
                    <form:errors path="source" cssClass="error-msg" />
                </div>
                <div class="form-group">
                    <label>Destination City *</label>
                    <form:input path="destination" cssClass="form-control" placeholder="e.g. Mumbai" />
                    <form:errors path="destination" cssClass="error-msg" />
                </div>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label>Departure Time *</label>
                    <form:input path="departureTimeInput" type="time" cssClass="form-control"/>
                    <form:errors path="departureTimeInput" cssClass="error-msg" />
                </div>
                <div class="form-group">
                    <label>Arrival Time *</label>
                    <form:input path="arrivalTimeInput" type="time" cssClass="form-control"/>
                    <form:errors path="arrivalTimeInput" cssClass="error-msg" />
                </div>
            </div>

            <div class="form-group">
                <label>Price per Seat (₹) *</label>
                <form:input path="pricePerSeat" type="number" step="0.01" min="1"
                            cssClass="form-control" placeholder="e.g. 3500.00" />
                <form:errors path="pricePerSeat" cssClass="error-msg" />
            </div>

            <div class="d-flex gap-2 mt-3">
                <button type="submit" class="btn btn-primary">Add Flight</button>
                <a href="${pageContext.request.contextPath}/admin/flights"
                   class="btn btn-secondary">Cancel</a>
            </div>

        </form:form>
    </div>
</div>

<%@ include file="includes/footer.jsp" %>
</body>
</html>
