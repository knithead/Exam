<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>学生登録 - 得点管理システム</title>
</head>
<body>
	<h2>学生情報登録</h2>

	<form action="StudentCreateExecute.action" method="post">
		入学年度：
		<select name="ent_year">
			<c:forEach var="year" items="${ent_year_set}">
				<option value="${year}">${year}</option>
			</c:forEach>
		</select>
		<br><br>
		
		学生番号：
		<input type="text" name="no" required>
		<br><br>
		
		氏名：
		<input type="text" name="name" required>
		<br><br>
		
		クラス：
		<select name="class_num">
			<c:forEach var="num" items="${class_num_set}">
				<option value="${num}">${num}</option>
			</c:forEach>
		</select>
		<br><br>
		
		<input type="submit" value="登録して次へ">
	</form>

	<br>
	<a href="StudentList.action">戻る</a>
</body>
</html>