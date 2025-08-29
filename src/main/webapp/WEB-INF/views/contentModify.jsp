<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>글 수정</title>
</head>
<body>
	<h2>글 수정</h2>
	<hr>
	<form action="contentModifyOk">
		<input type="hidden" name="bnum" value="${boardDto.bnum}">
		제목 : <input type="text" name="btitle" value="${boardDto.btitle}"><br>
		작성자 : <input type="text" name="bname" value="${boardDto.bname}" readonly="readonly"><br>
		내용 : <textarea rows="15" cols="40" name="bcontent">${boardDto.bcontent}</textarea><br>
		<input type="submit" value="등록">
		<input type="button" value="취소" onclick="javascript:window.location.href='boardlist'">
	</form>
	<c:if test="${not empty error }">
	<div style="color: red;">다시 수정해주세요</div>
	</c:if>
</body>
</html>