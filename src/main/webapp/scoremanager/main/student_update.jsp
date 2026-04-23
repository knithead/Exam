<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>学生変更 - 得点管理システム</title>
</head>
<body>
	<h2>学生情報変更</h2>

	<form action="StudentUpdateExecute.action" method="post">
		学生番号：${student.no}
		<input type="hidden" name="no" value="${student.no}">
		<br><br>
		
		氏名：
		<input type="text" name="name" value="${student.name}" required>
		<br><br>
		
		クラス：
		<select name="class_num">
			<c:forEach var="num" items="${class_num_set}">
				<option value="${num}" <c:if test="${num == student.classNum}">selected</c:if>>${num}</option>
			</c:forEach>
		</select>
		<br><br>
		
		在学中：
		<input type="checkbox" name="is_attend" value="t" <c:if test="${student.attend}">checked</c:if>>
		<br><br>
		
		<input type="submit" value="変更して次へ">
	</form>

	<br>
	<a href="StudentList.action">戻る</a>
</body>
</html>