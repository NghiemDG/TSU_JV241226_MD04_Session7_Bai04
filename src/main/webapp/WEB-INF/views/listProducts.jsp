<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: dogia
  Date: 9/18/2025
  Time: 2:13 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Danh sách sản phẩm</title>
<link rel="stylesheet" href="/css/product-style.css">
</head>
<body>
<div class="container">
    <a href="/categories">Hiển thị danh sách danh mục</a>
    <br>
    <h1>Danh sách sản phẩm</h1>
    <a href="/products/add" class="subtitle">Thêm mới sản phẩm</a>

    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Tên sản phẩm</th>
            <th>Mô tả</th>
            <th>Giá</th>
            <th>Danh mục ID</th>
            <th>Thao tác</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${products}" var="p">
            <tr>
                <td>${p.productId}</td>
                <td>${p.productName}</td>
                <td>${p.description}</td>
                <td class="price">${p.price} đ</td>
                <td class="center">${p.category.cateId}</td>
                <td>
                    <a href="/products/edit/${p.productId}" class="action-link">Sửa</a> |
                    <a href="/products/delete/${p.productId}" onclick="return confirm('Bạn có chắc muốn xóa sản phẩm ${p.productName} không?')" class="action-link">Xóa</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>