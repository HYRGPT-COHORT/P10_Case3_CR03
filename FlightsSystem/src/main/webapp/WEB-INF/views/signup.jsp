<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"   uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    <title>Sign Up — SkyReserve</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/style.css"/>
</head>
<body>

<%@ include file="includes/header.jsp" %>

<div class="auth-wrapper">
    <div class="auth-card">
        <div class="auth-logo">
            <div class="plane-icon">✈</div>
            <h2>Create Account</h2>
            <p>Join SkyReserve and start booking flights</p>
        </div>

        <c:if test="${not empty error}">
            <div class="alert alert-danger">⚠ ${error}</div>
        </c:if>

        <form:form method="POST" action="${pageContext.request.contextPath}/signup"
                   modelAttribute="signupRequest">
            <div class="form-group">
                <label for="email">Email Address</label>
                <form:input path="email" id="email" type="email" cssClass="form-control"
                            placeholder="you@example.com" />
                <form:errors path="email" cssClass="error-msg" />
            </div>
            <div class="form-group">
                <label for="password">Password</label>
                <form:password path="password" id="password" cssClass="form-control"
                               placeholder="Min. 6 characters" />
                <form:errors path="password" cssClass="error-msg" />
            </div>
            <div class="form-group">
                <label for="confirmPassword">Confirm Password</label>
                <form:password path="confirmPassword" id="confirmPassword" cssClass="form-control"
                               placeholder="Repeat password" />
                <form:errors path="confirmPassword" cssClass="error-msg" />
            </div>
            <div class="form-group">
                <label for="role">Role</label>
                <form:select path="role" id="role" cssClass="form-control">
                    <form:option value="" label="Select role" />
                    <form:option value="USER" label="User" />
                    <form:option value="ADMIN" label="Admin" />
                </form:select>
                <form:errors path="role" cssClass="error-msg" />
            </div>
            <button type="submit" class="btn btn-primary btn-block mt-2">Create Account</button>
        </form:form>

        <div class="auth-footer">
            Already have an account?
            <a href="${pageContext.request.contextPath}/login">Login</a>
        </div>
    </div>
</div>

<%@ include file="includes/footer.jsp" %>
</body>
</html>
