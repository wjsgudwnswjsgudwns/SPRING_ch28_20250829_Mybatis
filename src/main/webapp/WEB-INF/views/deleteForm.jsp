<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>글 삭제</title>
</head>
<body>
	<h2>글 삭제</h2>
	<hr>
	<form action="deleteOk">
		글 번호 : <input type="text" name="bnum">
		<input type="submit" value="삭제">
		<input type="button" value="취소" onclick="javascript:window.location.href='boardlist'">
	</form>
	<c:if test="${not empty error}">
		<h3 style="color: red;">해달 글번호는 존재하지 않습니다</h3>
	</c:if>
</body>
</html>