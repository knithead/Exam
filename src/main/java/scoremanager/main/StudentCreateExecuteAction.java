package scoremanager.main;

import bean.Student;
import bean.Teacher;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentCreateExecuteAction implements Action {

	@Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
		// ログイン中の先生情報を取得
		HttpSession session = request.getSession();
		Teacher teacher = (Teacher) session.getAttribute("user");

		// 画面から入力されたデータ（入学年度、学生番号、氏名、クラス）を受け取る
		int entYear = Integer.parseInt(request.getParameter("ent_year"));
		String no = request.getParameter("no");
		String name = request.getParameter("name");
		String classNum = request.getParameter("class_num");

		// 学生Beanにセットしていく
		Student student = new Student();
		student.setEntYear(entYear);
		student.setNo(no);
		student.setName(name);
		student.setClassNum(classNum);
		student.setAttend(true); // 新規登録なので「在学中(true)」にする
		student.setSchool(teacher.getSchool());

		// データベースに保存
		StudentDao dao = new StudentDao();
		dao.save(student);

		// 成功したら「登録完了画面」へ進む
		request.getRequestDispatcher("student_create_done.jsp").forward(request, response);
	}
}