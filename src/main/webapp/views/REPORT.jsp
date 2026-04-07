<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%-- 1. Khai báo thư viện JSTL để dùng các thẻ c: --%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Báo cáo kết quả học tập</title>
    <style>
        .pass { color: green; font-weight: bold; }
        .fail { color: red; }
    </style>
</head>
<body>
<%-- 2. Chú thích nội bộ bằng JSP Comment (An toàn, không lộ ở Client) --%>
<h2>Bảng Điểm Sinh Viên</h2>

<table border="1" cellpadding="10">
    <thead>
    <tr>
        <th>Họ và Tên</th>
        <th>Điểm Số</th>
        <th>Xếp Loại</th>
    </tr>
    </thead>
    <tbody>
    <%-- 3. Sử dụng c:forEach thay thế hoàn toàn vòng lặp Java --%>
    <c:forEach var="student" items="${studentList}">
        <tr>
            <td>
                    <%-- 4. Dùng c:out để tự động mã hóa HTML, chống tấn công XSS --%>
                <c:out value="${student.name}" />
            </td>
            <td>
                    <%-- 5. Sử dụng EL ${} để lấy dữ liệu ngắn gọn --%>
                    ${student.score}
            </td>
            <td>
                    <%-- 6. Sử dụng c:choose/c:when thay cho if-else Java --%>
                <c:choose>
                    <c:when test="${student.score >= 5}">
                        <span class="pass">ĐẠT</span>
                    </c:when>
                    <c:otherwise>
                        <span class="fail">HỌC LẠI</span>
                    </c:otherwise>
                </c:choose>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

<p>Tổng số bản ghi: <strong>${studentList.size()}</strong></p>
</body>
</html>