package scoremanager.main;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Action;

public class MenuAction implements Action {
	@Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
		// メニューの画面（JSP）を表示するだけ
		request.getRequestDispatcher("menu.jsp").forward(request, response);
	}
}