<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
Boolean saved = (Boolean) request.getAttribute("saved");
%>

<h2>
<%= (saved != null && saved)
    ? "User Inserted Successfully. Password Stored as SHA-256 Hash."
    : "Insert Failed." %>
</h2>

<a href="register.jsp">Back to Registration</a>
