<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:import url="/common/base.jsp">
	<c:param name="title">成績管理 - 得点管理システム</c:param>
	<c:param name="content">

		<h2 class="h3 mb-3">成績管理</h2>

		<form action="TestList.action" method="get" class="mb-4">
			<div class="row g-3 align-items-center">
				<div class="col-auto"><label class="col-form-label">入学年度：</label></div>
				<div class="col-auto">
					<select name="f1" class="form-select">
						<option value="0">--------</option>
						<c:forEach var="year" items="${ent_year_set}">
							<option value="${year}" <c:if test="${year == f1}">selected</c:if>>${year}</option>
						</c:forEach>
					</select>
				</div>

				<div class="col-auto"><label class="col-form-label">クラス：</label></div>
				<div class="col-auto">
					<select name="f2" class="form-select">
						<option value="0">--------</option>
						<c:forEach var="num" items="${class_num_set}">
							<option value="${num}" <c:if test="${num == f2}">selected</c:if>>${num}</option>
						</c:forEach>
					</select>
				</div>

				<div class="col-auto"><label class="col-form-label">科目：</label></div>
				<div class="col-auto">
					<select name="f3" class="form-select">
						<option value="0">--------</option>
						<c:forEach var="subject" items="${subject_set}">
							<option value="${subject.cd}" <c:if test="${subject.cd == f3}">selected</c:if>>${subject.name}</option>
						</c:forEach>
					</select>
				</div>

				<div class="col-auto"><label class="col-form-label">回数：</label></div>
				<div class="col-auto">
					<select name="f4" class="form-select">
						<option value="0">--------</option>
						<c:forEach var="num" items="${num_set}">
							<option value="${num}" <c:if test="${num == f4}">selected</c:if>>${num}</option>
						</c:forEach>
					</select>
				</div>

				<div class="col-auto">
					<input type="submit" value="検索" class="btn btn-primary">
				</div>
			</div>
		</form>

		<hr>

		<c:if test="${not empty tests}">
			<form action="TestRegistExecute.action" method="post">
				<table class="table table-hover table-bordered text-center mt-3 shadow-sm">
					<thead class="table-light">
						<tr>
							<th>学生番号</th>
							<th>氏名</th>
							<th>点数</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="test" items="${tests}">
							<tr>
								<td class="align-middle">${test.student.no}</td>
								<td class="align-middle">${test.student.name}</td>
								<td>
									<div class="input-group justify-content-center">
										<input type="number" name="point_${test.student.no}" 
										       value="<c:if test='${test.point != -1}'>${test.point}</c:if>" 
										       min="0" max="100" class="form-control" style="max-width: 100px;">
										<span class="input-group-text">点</span>
									</div>
								</td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
				
				<div class="text-end mt-3">
					<input type="hidden" name="f2" value="${f2}">
					<input type="hidden" name="f3" value="${f3}">
					<input type="hidden" name="f4" value="${f4}">
					<input type="submit" value="登録して保存する" class="btn btn-success">
				</div>
			</form>
		</c:if>

	</c:param>
</c:import>