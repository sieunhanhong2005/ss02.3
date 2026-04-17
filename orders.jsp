<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<html>
<head>
    <title>Danh sách đơn hàng</title>
</head>
<body>
    <header>
        <h3>Xin chào, ${sessionScope.loggedUser}!</h3>
        <p>Vai trò: <strong>${sessionScope.role}</strong></p>
        <a href="<c:url value='/logout'/>">Đăng xuất</a>
    </header>

    <hr>

    <table border="1" style="width: 100%; text-align: left;">
        <tr>
            <th>Mã đơn</th>
            <th>Sản phẩm</th>
            <th>Tổng tiền</th>
            <th>Ngày đặt</th>
        </tr>
        <c:forEach var="order" items="${orderList}">
            <tr>
                <td>${order.id}</td>
                <td><c:out value="${order.productName}" /></td>
                <td>
                    <fmt:formatNumber value="${order.amount}" type="currency" currencySymbol="VNĐ" />
                </td>
                <td>
                    <fmt:formatDate value="${order.orderDate}" pattern="dd/MM/yyyy" />
                </td>
            </tr>
        </c:forEach>
    </table>

    <footer>
        <p style="color: blue;">
            Tổng lượt xem đơn hàng toàn hệ thống: <strong>${applicationScope.totalViewCount}</strong>
        </p>
    </footer>
</body>
</html>