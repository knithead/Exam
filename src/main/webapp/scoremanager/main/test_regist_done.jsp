<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:import url="/common/base.jsp">
	<c:param name="title">成績登録完了 - 得点管理システム</c:param>
	<c:param name="content">
		
		<h2 class="h3 mb-3">成績の登録が完了しました</h2>
		
		<div class="alert alert-success mt-4" role="alert">
			入力された点数をデータベースに正常に保存しました。
		</div>
		
		<div class="mt-4">
			<a href="TestList.action" class="btn btn-primary">成績管理（検索画面）へ戻る</a>
		</div>

	</c:param>
</c:import>