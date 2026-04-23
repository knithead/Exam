package scoremanager.main;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import bean.Student;
import bean.Teacher;
import dao.ClassNumDao;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentListAction implements Action {

	@Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
		// ログイン中の教員情報を取得
		HttpSession session = request.getSession();
		Teacher teacher = (Teacher) session.getAttribute("user");

		// ① クラス番号のプルダウン用データを取得
		ClassNumDao cNumDao = new ClassNumDao();
		List<String> list = cNumDao.filter(teacher.getSchool());

		// ② 入学年度のプルダウン用データを作成（10年前から1年後まで）
		int year = LocalDate.now().getYear();
		List<Integer> entYearSet = new ArrayList<>();
		for (int i = year - 10; i < year + 1; i++) {
			entYearSet.add(i);
		}

		// ③ 画面から送られてきた検索条件を受け取る（最初はnull）
		String entYearStr = request.getParameter("f1"); // 入学年度
		String classNum = request.getParameter("f2");   // クラス番号
		String isAttendStr = request.getParameter("f3"); // 在学フラグ

		int entYear = 0;
		if (entYearStr != null && !entYearStr.equals("0")) {
			entYear = Integer.parseInt(entYearStr);
		}
		
		boolean isAttend = false;
		if (isAttendStr != null) {
			isAttend = true;
		} else if (entYearStr == null) {
			// 画面を最初に開いた時はデフォルトで「在学中」をONにする
			isAttend = true;
		}

		// ④ 条件に合わせて学生リストをデータベースから検索
		StudentDao sDao = new StudentDao();
		List<Student> students = null;

		if (entYear != 0 && classNum != null && !classNum.equals("0")) {
			// 年度とクラス両方指定
			students = sDao.filter(teacher.getSchool(), entYear, classNum, isAttend);
		} else if (entYear != 0 && (classNum == null || classNum.equals("0"))) {
			// 年度のみ指定
			students = sDao.filter(teacher.getSchool(), entYear, isAttend);
		} else if (entYear == 0 && (classNum == null || classNum.equals("0"))) {
			// 指定なし（全件）
			students = sDao.filter(teacher.getSchool(), isAttend);
		} else {
			// クラスのみ指定の場合（Daoにメソッドがないので全件扱い）
			students = sDao.filter(teacher.getSchool(), isAttend);
		}

		// ⑤ 画面（JSP）に表示するためのデータをセット
		request.setAttribute("class_num_set", list);
		request.setAttribute("ent_year_set", entYearSet);
		request.setAttribute("students", students);
		
		// 検索条件のチェック状態を維持するためのセット
		request.setAttribute("f1", entYear);
		request.setAttribute("f2", classNum);
		request.setAttribute("f3", isAttend ? "checked" : "");

		// ⑥ 学生一覧の画面へ進む
		request.getRequestDispatcher("student_list.jsp").forward(request, response);
	}
}