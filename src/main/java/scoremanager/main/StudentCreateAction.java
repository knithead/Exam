package scoremanager.main;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import bean.Teacher;
import dao.ClassNumDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentCreateAction implements Action {

	@Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
		// ログイン中の教員情報を取得
		HttpSession session = request.getSession();
		Teacher teacher = (Teacher) session.getAttribute("user");

		// クラス番号のプルダウン用データを取得
		ClassNumDao cNumDao = new ClassNumDao();
		List<String> list = cNumDao.filter(teacher.getSchool());

		// 入学年度のプルダウン用データを作成
		int year = LocalDate.now().getYear();
		List<Integer> entYearSet = new ArrayList<>();
		for (int i = year - 10; i < year + 1; i++) {
			entYearSet.add(i);
		}

		// 画面（JSP）に渡すデータをセット
		request.setAttribute("class_num_set", list);
		request.setAttribute("ent_year_set", entYearSet);

		// 新規登録画面へ進む
		request.getRequestDispatcher("student_create.jsp").forward(request, response);
	}
}