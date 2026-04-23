package scoremanager;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class LogoutAction implements Action {
	@Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
		// セッションを無効化（記憶を消す）
		HttpSession session = request.getSession();
		session.invalidate();

		// logout.jspを表示する
		request.getRequestDispatcher("logout.jsp").forward(request, response);
	}
}