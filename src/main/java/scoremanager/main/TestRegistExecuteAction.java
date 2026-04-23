package scoremanager.main;

import bean.School;
import bean.Student;
import bean.Subject;
import bean.Teacher;
import bean.Test;
import dao.TestDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class TestRegistExecuteAction implements Action {
	@Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
		HttpSession session = request.getSession();
		Teacher teacher = (Teacher) session.getAttribute("user");
		School school = teacher.getSchool();

		// JSPのhiddenから送られてきたクラス・科目・回数を受け取る
		String classNum = request.getParameter("f2");
		String subjectCd = request.getParameter("f3");
		int num = Integer.parseInt(request.getParameter("f4"));

		TestDao testDao = new TestDao();
		Subject subject = new Subject();
		subject.setCd(subjectCd);

		// 送られてきたデータをすべて確認するループ
		java.util.Enumeration<String> paramNames = request.getParameterNames();
		while (paramNames.hasMoreElements()) {
			String paramName = paramNames.nextElement();
			
			// 「point_」から始まるデータ（点数入力枠）を見つけたら処理する
			if (paramName.startsWith("point_")) {
				String studentNo = paramName.substring(6); // "point_" の後ろの学生番号を切り出し
				String pointStr = request.getParameter(paramName);
				
				// 点数が空欄（未入力）でなければ保存する
				if (pointStr != null && !pointStr.isEmpty()) {
					int point = Integer.parseInt(pointStr);
					
					// TestDaoに渡すための箱を組み立てる
					Student student = new Student();
					student.setNo(studentNo);
					
					Test test = new Test();
					test.setStudent(student);
					test.setSubject(subject);
					test.setSchool(school);
					test.setNo(num);
					test.setPoint(point);
					test.setClassNum(classNum);
					
					// 魔法のメソッドでデータベースへ保存（無ければ追加、あれば上書き）
					testDao.save(test);
				}
			}
		}

		// 全員の保存が終わったら完了画面へ進む
		request.getRequestDispatcher("test_regist_done.jsp").forward(request, response);
	}
}