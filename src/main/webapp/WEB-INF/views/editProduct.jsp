<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: dogia
  Date: 9/18/2025
  Time: 2:19 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Thêm mới sản phẩm</title>
    <link rel="stylesheet" href="/css/add-product.css">
</head>
<body>
<div class="container">
    <h1>Cập nhật sản phẩm</h1>
    <c:if test="${not empty existError}">
        <div class="success-message">
            Tên sản phẩm đã tồn tại.
        </div>
    </c:if>
    <c:if test="${not empty emptyError}">
        <div class="success-message">
            Tên sản phẩm không được để trống.
        </div>
    </c:if>

    <form method="post" action="/products/edit/${product.productId}">
        <div class="form-group">
            <label for="product-name">Tên sản phẩm:</label>
            <input type="text" id="product-name" name="productName" value="${product.productName}">
        </div>

        <div class="form-group">
            <label for="description">Mô tả:</label>
            <input type="text" id="description" name="description" value="${product.description}">
        </div>

        <div class="form-group">
            <label for="price">Giá:</label>
            <input type="number" id="price" name="price" value="${product.price}">
        </div>
        <input name="productId" type="hidden" value="${product.productId}">
        <div class="form-group">
            <label for="cateId">Danh mục:</label>
            <select id="cateId" name="category.cateId">
                <option value="${product.category.cateId}">${product.category.cateName}</option>
                <c:forEach items="${categories}" var="c">
                    <option value="${c.cateId}">${c.cateName}</option>
                </c:forEach>

            </select>
        </div>
        <div class="button-group">
            <button type="submit" class="btn btn-primary">Cập nhật</button>
            <a href="/products" class="btn btn-secondary">Quay lại</a>
        </div>
    </form>
</div>
</body>
</html>