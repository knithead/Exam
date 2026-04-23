<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:import url="/common/base.jsp">
	<c:param name="title">ログイン - 得点管理システム</c:param>
	<c:param name="content">
		
		<div class="row justify-content-center mt-5">
			<div class="col-md-6">
				<div class="card shadow-sm">
					<div class="card-header bg-primary text-white text-center">
						<h4 class="mb-0">ログイン</h4>
					</div>
					<div class="card-body p-4">
						<form action="LoginExecute.action" method="post">
							<div class="mb-3">
								<label class="form-label">教員ID：</label>
								<input type="text" name="id" class="form-control" required autofocus>
							</div>
							<div class="mb-4">
								<label class="form-label">パスワード：</label>
								<input type="password" name="password" class="form-control" required>
							</div>
							<div class="d-grid">
								<input type="submit" value="ログイン" class="btn btn-primary btn-lg">
							</div>
						</form>
					</div>
				</div>
			</div>
		</div>
		
	</c:param>
</c:import>