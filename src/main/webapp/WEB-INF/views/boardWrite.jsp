<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="boardWriteOk">
		제목 : <input type="text" name="btitle"><br>
		작성자 : <input type="text" name="bname"><br>
		내용 : <textarea rows="15" cols="40" name="bcontent"></textarea><br>
		<input type="submit" value="등록">
		<input type="button" value="취소" onclick="javascript:window.location.href='boardlist'">
	</form>
</body>
</html>