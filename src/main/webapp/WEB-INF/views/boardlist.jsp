<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>게시판</title>
</head>
<body>
	<h2>게시판</h2>
	<h3>총 게시글 수 : <span style="color: green;">${bcount}</span>개</h3>
	<hr>
	<c:forEach items="${boardDtos}" var="boardDto">
	글번호 : ${boardDto.bnum} / 글제목 : <a href="content_view?bnum=${boardDto.bnum}">${boardDto.btitle}</a> / 글쓴이 : ${boardDto.bname} / 조회수 : ${boardDto.bhit} / 작성일 : ${boardDto.bdate} <br>
	
	</c:forEach>
	<input type="button" value="글쓰기" onclick="javascript:window.location.href='boardWrite'">
	<input type="button" value="글삭제" onclick="javascript:window.location.href='deleteForm'">
	
</body>
</html>