<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>学生管理 - 得点管理システム</title>
</head>
<body>
	<h2>学生一覧</h2>

	<form action="StudentList.action" method="get">
		入学年度：
		<select name="f1">
			<option value="0">--------</option>
			<c:forEach var="year" items="${ent_year_set}">
				<option value="${year}" <c:if test="${year == f1}">selected</c:if>>${year}</option>
			</c:forEach>
		</select>
		
		クラス：
		<select name="f2">
			<option value="0">--------</option>
			<c:forEach var="num" items="${class_num_set}">
				<option value="${num}" <c:if test="${num == f2}">selected</c:if>>${num}</option>
			</c:forEach>
		</select>
		
		<input type="checkbox" name="f3" value="t" ${f3}> 在学中のみ
		<input type="submit" value="検索">
	</form>

	<br>
	<a href="StudentCreate.action">新規登録（※これから作る）</a>
	<br><br>

	<table border="1">
		<tr>
			<th>入学年度</th>
			<th>学生番号</th>
			<th>氏名</th>
			<th>クラス</th>
			<th>在学中</th>
			<th>変更</th>
		</tr>
		<c:forEach var="student" items="${students}">
			<tr>
				<td>${student.entYear}</td>
				<td>${student.no}</td>
				<td>${student.name}</td>
				<td>${student.classNum}</td>
				<td>
					<c:choose>
						<c:when test="${student.attend}">〇</c:when>
						<c:otherwise>×</c:otherwise>
					</c:choose>
				</td>
				<td><a href="StudentUpdate.action?no=${student.no}">変更</a></td>
			</tr>
		</c:forEach>
	</table>

	<br>
	<a href="Menu.action">戻る</a>
</body>
</html>