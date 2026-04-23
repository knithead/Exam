package scoremanager.main;

import bean.Student;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Action;

public class StudentUpdateExecuteAction implements Action {
	@Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
		// 画面から送られた変更データを受け取る
		String no = request.getParameter("no");
		String name = request.getParameter("name");
		String classNum = request.getParameter("class_num");
		String isAttendStr = request.getParameter("is_attend");

		// Beanにセット
		Student student = new Student();
		student.setNo(no);
		student.setName(name);
		student.setClassNum(classNum);
		student.setAttend(isAttendStr != null); // チェックがあればtrue、無ければfalse

		// データベースを上書き保存
		StudentDao dao = new StudentDao();
		dao.save(student);

		request.getRequestDispatcher("student_update_done.jsp").forward(request, response);
	}
}