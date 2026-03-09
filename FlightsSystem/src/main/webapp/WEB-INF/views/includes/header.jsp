<%--
    header.jsp -a reusable top navigation bar.
    Include in every page with: <%@ include file="includes/header.jsp" %>
    Requires the page to have:  <%@ taglib prefix="c" uri="jakarta.tags.core" %>
--%>

<header>
    <nav class="navbar">
        <a href="${pageContext.request.contextPath}/home" class="navbar-brand">
            <span class="plane-icon">&#9992;</span>FlightHub
        </a>

        <div class="navbar-nav">
            <c:choose>
                <c:when test="${not empty sessionScope.userId}">
                    <%-- Logged-in navigation --%>
                    <span style="color:rgba(255,255,255,0.7);font-size:13px;margin-right:6px;">
                        &#9993; ${sessionScope.userEmail}
                    </span>

                    <c:choose>
                        <c:when test="${sessionScope.userRole == 'ADMIN'}">
                            <a href="${pageContext.request.contextPath}/admin/dashboard">Dashboard</a>
                            <a href="${pageContext.request.contextPath}/admin/flights">Flights</a>
                            <a href="${pageContext.request.contextPath}/admin/bookings">Bookings</a>
                        </c:when>
                        <c:otherwise>
                            <a href="${pageContext.request.contextPath}/user/dashboard">Dashboard</a>
                            <a href="${pageContext.request.contextPath}/home">Search Flights</a>
                            <a href="${pageContext.request.contextPath}/user/my-bookings">My Bookings</a>
                            <a href="${pageContext.request.contextPath}/user/my-tickets">My Tickets</a>
                        </c:otherwise>
                    </c:choose>

                    <a href="${pageContext.request.contextPath}/logout" class="btn-nav-danger">Logout</a>
                </c:when>
                <c:otherwise>
                    <%-- Guest navigation --%>
                    <a href="${pageContext.request.contextPath}/home">Home</a>
                    <a href="${pageContext.request.contextPath}/login" class="btn-nav-primary">Login</a>
                    <a href="${pageContext.request.contextPath}/signup">Sign Up</a>
                </c:otherwise>
            </c:choose>
        </div>
    </nav>
</header>
