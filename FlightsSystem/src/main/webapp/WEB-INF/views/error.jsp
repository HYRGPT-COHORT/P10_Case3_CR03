<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    <title>Error — SkyReserve</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/style.css"/>
</head>
<body>

<%@ include file="includes/header.jsp" %>

<div class="container" style="padding-top:80px;max-width:600px;text-align:center;">
    <div style="font-size:72px;">⚠</div>
    <h2 style="color:var(--danger);margin:16px 0 10px;">
        <c:out value="${errorTitle}" default="Something went wrong" />
    </h2>
    <p style="color:var(--text-muted);font-size:16px;margin-bottom:32px;">
        <c:out value="${errorMessage}" default="An unexpected error occurred. Please try again." />
    </p>
    <div class="d-flex gap-2" style="justify-content:center;">
        <a href="javascript:history.back()" class="btn btn-outline">← Go Back</a>
        <a href="${pageContext.request.contextPath}/home" class="btn btn-primary">🏠 Home</a>
    </div>
</div>

<%@ include file="includes/footer.jsp" %>
</body>
</html>
