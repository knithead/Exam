package scoremanager.main;

import java.util.List;

import bean.Student;
import bean.Teacher;
import dao.ClassNumDao;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentUpdateAction implements Action {
	@Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
		HttpSession session = request.getSession();
		Teacher teacher = (Teacher) session.getAttribute("user");

		// 一覧画面から送られてきた「学生番号」を受け取り、データベースから検索
		String no = request.getParameter("no");
		StudentDao sDao = new StudentDao();
		Student student = sDao.get(no);

		// クラス一覧を取得
		ClassNumDao cNumDao = new ClassNumDao();
		List<String> list = cNumDao.filter(teacher.getSchool());

		// 画面へデータを渡す
		request.setAttribute("student", student);
		request.setAttribute("class_num_set", list);
		
		request.getRequestDispatcher("student_update.jsp").forward(request, response);
	}
}