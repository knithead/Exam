package scoremanager.main;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import bean.Student;
import bean.Subject;
import bean.Teacher;
import bean.Test;
import dao.ClassNumDao;
import dao.StudentDao;
import dao.SubjectDao;
import dao.TestDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class TestListAction implements Action {
	@Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
		HttpSession session = request.getSession();
		Teacher teacher = (Teacher) session.getAttribute("user");

		// --- ① プルダウンの準備 ---
		int year = LocalDate.now().getYear();
		List<Integer> entYearSet = new ArrayList<>();
		for (int i = year - 10; i < year + 1; i++) {
			entYearSet.add(i);
		}
		ClassNumDao cNumDao = new ClassNumDao();
		List<String> classNumSet = cNumDao.filter(teacher.getSchool());
		
		SubjectDao sDao = new SubjectDao();
		List<Subject> subjectSet = sDao.filter(teacher.getSchool());
		
		// 新しく「回数（1回目、2回目）」のプルダウン用データを追加
		List<Integer> numSet = new ArrayList<>();
		numSet.add(1);
		numSet.add(2);

		request.setAttribute("ent_year_set", entYearSet);
		request.setAttribute("class_num_set", classNumSet);
		request.setAttribute("subject_set", subjectSet);
		request.setAttribute("num_set", numSet);

		// --- ② 検索ボタンが押された時の処理 ---
		String entYearStr = request.getParameter("f1");
		String classNum = request.getParameter("f2");
		String subjectCd = request.getParameter("f3");
		String numStr = request.getParameter("f4"); // 回数

		// すべての項目が選ばれて検索された場合のみ実行
		if (entYearStr != null && !entYearStr.equals("0") && 
			classNum != null && !classNum.equals("0") && 
			subjectCd != null && !subjectCd.equals("0") && 
			numStr != null && !numStr.equals("0")) {

			int entYear = Integer.parseInt(entYearStr);
			int num = Integer.parseInt(numStr);
			Subject subject = sDao.get(subjectCd, teacher.getSchool());

			// 1. 対象クラスの「在学中」の学生を全員取得
			StudentDao studentDao = new StudentDao();
			List<Student> studentList = studentDao.filter(teacher.getSchool(), entYear, classNum, true);

			// 2. すでに登録されている成績データを取得
			TestDao testDao = new TestDao();
			List<Test> existTestList = testDao.filter(teacher.getSchool(), subject, num, classNum);

			// 3. 学生リストと成績リストを合体させる（画面で表示しやすくするため）
			List<Test> displayTestList = new ArrayList<>();
			for (Student student : studentList) {
				Test test = new Test();
				test.setStudent(student);
				test.setSubject(subject);
				test.setSchool(teacher.getSchool());
				test.setNo(num);
				test.setClassNum(classNum);
				test.setPoint(-1); // まだ点数が未入力の人は目印として「-1」を入れる

				// もし既に成績が登録されていれば、その点数で上書きする
				for (Test exist : existTestList) {
					if (exist.getStudent().getNo().equals(student.getNo())) {
						test.setPoint(exist.getPoint());
						break;
					}
				}
				displayTestList.add(test);
			}
			
			// JSPへ検索結果を渡す
			request.setAttribute("tests", displayTestList);
			
			// 検索した状態のプルダウンを維持するために渡す
			request.setAttribute("f1", entYearStr);
			request.setAttribute("f2", classNum);
			request.setAttribute("f3", subjectCd);
			request.setAttribute("f4", numStr);
		}

		request.getRequestDispatcher("test_list.jsp").forward(request, response);
	}
}