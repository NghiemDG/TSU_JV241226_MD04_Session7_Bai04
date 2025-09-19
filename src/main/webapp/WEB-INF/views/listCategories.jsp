<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: dogia
  Date: 9/11/2025
  Time: 1:49 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Danh Sách Danh Mục</title>
    <link rel="stylesheet" href="/css/styles.css">
</head>
<body>
<div class="container">
    <!-- Header -->
    <div class="header">
        <h1>Quản Lý Danh Mục</h1>
    </div>
    <a href="/products">Hiển thị danh sách sản phẩm</a>
    <br>

    <!-- Toolbar -->
    <div class="toolbar">
        <div class="search-box">
            <input type="text" placeholder="Tìm kiếm theo tên danh mục..." id="searchInput">
            <select id="statusFilter">
                <option value="">Tất cả trạng thái</option>
                <option value="active">Đang hoạt động</option>
                <option value="inactive">Tạm dừng</option>
            </select>
            <button class="btn btn-primary">Tìm kiếm</button>
        </div>
        <div>
            <a href="/categories/add" class="btn btn-success">+ Thêm Danh Mục Mới</a>
        </div>
    </div>

    <!-- Bảng danh sách danh mục -->
    <div class="table-container">
        <table class="table">
            <thead>
            <tr>
                <th>Mã Danh Mục</th>
                <th>Tên Danh Mục</th>
                <th>Mô Tả</th>
                <th>Trạng Thái</th>
                <th>Thao Tác</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${categories}" var="c">
                <tr>
                    <td>${c.cateId}</td>
                    <td>${c.cateName}</td>
                    <td>${c.description}</td>
                    <td><span class="status-badge ${c.status? "status-active" : "status-inactive"}">${c.status ? "Hoạt động" : "Không hoạt động"} </span></td>
                    <td>
                        <div class="action-buttons">
                            <a href="categories/edit/${c.cateId}" class="btn btn-success btn-sm">Sửa</a>
                            <a href="categories/delete/${c.cateId}" onclick="return confirm('Bạn có chắc muốn xóa danh mục ${c.cateName} không?')" class="btn btn-danger btn-sm">Xóa</a>
                        </div>
                    </td>
                </tr>
            </c:forEach>

            </tbody>
        </table>
    </div>

    <!-- Pagination -->
    <div class="pagination">
        <a href="#">&laquo; Trước</a>
        <span class="current">1</span>
        <a href="#">2</a>
        <a href="#">3</a>
        <a href="#">4</a>
        <a href="#">5</a>
        <a href="#">Tiếp &raquo;</a>
    </div>
</div>
</body>
</html>