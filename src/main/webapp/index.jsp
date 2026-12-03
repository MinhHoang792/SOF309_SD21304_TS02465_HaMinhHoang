<%@ page contentType="text/html;charset=UTF-8" %>
<%-- Trang chủ: chuyển hướng về trang đăng nhập --%>
<% response.sendRedirect(request.getContextPath() + "/xacthuc?hanh_dong=dangnhap"); %>
