package scoremanager;

import bean.Teacher;
import dao.TeacherDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class LoginExecuteAction implements Action {
	@Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
		String id = request.getParameter("id");
		String password = request.getParameter("password");

		TeacherDao dao = new TeacherDao();
		Teacher teacher = dao.login(id, password);

		if (teacher != null) {
			// ログイン成功：セッションに保存してメニューへ
			HttpSession session = request.getSession();
			session.setAttribute("user", teacher);
			response.sendRedirect("main/Menu.action");
		} else {
			// ログイン失敗
			request.getRequestDispatcher("login.jsp").forward(request, response);
		}
	}
}