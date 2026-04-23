package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.School;
import bean.Student;

public class StudentDao extends Dao {

	// 共通のベースSQL（クラス図の baseSql）
	private String baseSql = "select * from student where school_cd = ?";

	// ResultSetからStudentのListを作成する共通メソッド（クラス図の postFilter）
	private List<Student> postFilter(ResultSet rSet, School school) throws Exception {
		List<Student> list = new ArrayList<>();
		while (rSet.next()) {
			Student student = new Student();
			student.setNo(rSet.getString("student_no"));
			student.setName(rSet.getString("student_name"));
			student.setEntYear(rSet.getInt("ent_year"));
			student.setClassNum(rSet.getString("class_num"));
			student.setAttend(rSet.getBoolean("is_attend"));
			student.setSchool(school);
			list.add(student);
		}
		return list;
	}

	// 学生番号で1件取得
	public Student get(String no) throws Exception {
		Student student = null;
		Connection connection = getConnection();
		PreparedStatement statement = null;
		ResultSet rs = null;
		try {
			statement = connection.prepareStatement("select * from student where student_no = ?");
			statement.setString(1, no);
			rs = statement.executeQuery();

			SchoolDao schoolDao = new SchoolDao();

			if (rs.next()) {
				student = new Student();
				student.setNo(rs.getString("student_no"));
				student.setName(rs.getString("student_name"));
				student.setEntYear(rs.getInt("ent_year"));
				student.setClassNum(rs.getString("class_num"));
				student.setAttend(rs.getBoolean("is_attend"));
				// 学校コードからSchoolオブジェクトを取得してセット
				student.setSchool(schoolDao.get(rs.getString("school_cd")));
			}
		} catch (Exception e) {
			throw e;
		} finally {
			if (rs != null) rs.close();
			if (statement != null) statement.close();
			if (connection != null) connection.close();
		}
		return student;
	}

	// フィルター (学校、入学年度、クラス番号、在学フラグ)
	public List<Student> filter(School school, int entYear, String classNum, boolean isAttend) throws Exception {
		List<Student> list = new ArrayList<>();
		Connection connection = getConnection();
		PreparedStatement statement = null;
		ResultSet rs = null;
		try {
			String sql = baseSql + " and ent_year = ? and class_num = ? and is_attend = ? order by student_no";
			statement = connection.prepareStatement(sql);
			statement.setString(1, school.getCd());
			statement.setInt(2, entYear);
			statement.setString(3, classNum);
			statement.setBoolean(4, isAttend);
			rs = statement.executeQuery();
			list = postFilter(rs, school);
		} catch (Exception e) {
			throw e;
		} finally {
			if (rs != null) rs.close();
			if (statement != null) statement.close();
			if (connection != null) connection.close();
		}
		return list;
	}

	// フィルター (学校、入学年度、在学フラグ)
	public List<Student> filter(School school, int entYear, boolean isAttend) throws Exception {
		List<Student> list = new ArrayList<>();
		Connection connection = getConnection();
		PreparedStatement statement = null;
		ResultSet rs = null;
		try {
			String sql = baseSql + " and ent_year = ? and is_attend = ? order by student_no";
			statement = connection.prepareStatement(sql);
			statement.setString(1, school.getCd());
			statement.setInt(2, entYear);
			statement.setBoolean(3, isAttend);
			rs = statement.executeQuery();
			list = postFilter(rs, school);
		} catch (Exception e) {
			throw e;
		} finally {
			if (rs != null) rs.close();
			if (statement != null) statement.close();
			if (connection != null) connection.close();
		}
		return list;
	}

	// フィルター (学校、在学フラグ)
	public List<Student> filter(School school, boolean isAttend) throws Exception {
		List<Student> list = new ArrayList<>();
		Connection connection = getConnection();
		PreparedStatement statement = null;
		ResultSet rs = null;
		try {
			String sql = baseSql + " and is_attend = ? order by student_no";
			statement = connection.prepareStatement(sql);
			statement.setString(1, school.getCd());
			statement.setBoolean(2, isAttend);
			rs = statement.executeQuery();
			list = postFilter(rs, school);
		} catch (Exception e) {
			throw e;
		} finally {
			if (rs != null) rs.close();
			if (statement != null) statement.close();
			if (connection != null) connection.close();
		}
		return list;
	}

	// 保存（新規登録 または 更新）
	public boolean save(Student student) throws Exception {
		Connection connection = getConnection();
		PreparedStatement statement = null;
		int count = 0;
		try {
			// 同じ学生番号が存在するか確認
			Student old = get(student.getNo());
			if (old == null) {
				// 存在しない場合は新規登録 (INSERT)
				statement = connection.prepareStatement("insert into student (student_no, student_name, ent_year, class_num, is_attend, school_cd) values (?, ?, ?, ?, ?, ?)");
				statement.setString(1, student.getNo());
				statement.setString(2, student.getName());
				statement.setInt(3, student.getEntYear());
				statement.setString(4, student.getClassNum());
				statement.setBoolean(5, student.isAttend());
				statement.setString(6, student.getSchool().getCd());
			} else {
				// 存在する場合は更新 (UPDATE)
				statement = connection.prepareStatement("update student set student_name = ?, ent_year = ?, class_num = ?, is_attend = ? where student_no = ?");
				statement.setString(1, student.getName());
				statement.setInt(2, student.getEntYear());
				statement.setString(3, student.getClassNum());
				statement.setBoolean(4, student.isAttend());
				statement.setString(5, student.getNo());
			}
			count = statement.executeUpdate();
		} catch (Exception e) {
			throw e;
		} finally {
			if (statement != null) statement.close();
			if (connection != null) connection.close();
		}
		return count > 0;
	}
}