package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.School;
import bean.Subject;
import bean.Test;

public class TestDao extends Dao {

	// 共通のベースSQL
	private String baseSql = "select * from test where school_cd = ?";

	// ResultSetからTestのListを作成する共通メソッド
	private List<Test> postFilter(ResultSet rSet, School school) throws Exception {
		List<Test> list = new ArrayList<>();
		while (rSet.next()) {
			Test test = new Test();
			
			// Student, Subjectの取得はそれぞれのDaoを使用
			StudentDao studentDao = new StudentDao();
			SubjectDao subjectDao = new SubjectDao();
			
			test.setStudent(studentDao.get(rSet.getString("student_no")));
			test.setSubject(subjectDao.get(rSet.getString("subject_cd"), school));
			test.setSchool(school);
			test.setNo(rSet.getInt("no"));
			test.setPoint(rSet.getInt("point"));
			test.setClassNum(rSet.getString("class_num"));
			list.add(test);
		}
		return list;
	}

	// 条件を指定して成績一覧を取得 (科目、回数、クラス等)
	public List<Test> filter(School school, Subject subject, int no, String classNum) throws Exception {
		List<Test> list = new ArrayList<>();
		Connection connection = getConnection();
		PreparedStatement statement = null;
		ResultSet rs = null;
		try {
			String sql = baseSql + " and subject_cd = ? and no = ? and class_num = ? order by student_no";
			statement = connection.prepareStatement(sql);
			statement.setString(1, school.getCd());
			statement.setString(2, subject.getCd());
			statement.setInt(3, no);
			statement.setString(4, classNum);
			rs = statement.executeQuery();
			list = postFilter(rs, school);
		} finally {
			if (rs != null) rs.close();
			if (statement != null) statement.close();
			if (connection != null) connection.close();
		}
		return list;
	}

	// 成績の保存（登録または更新）
	public boolean save(Test test) throws Exception {
		Connection connection = getConnection();
		PreparedStatement statement = null;
		int count = 0;
		try {
			// 同一条件の成績があるかチェック（簡易的に直接upsert）
			statement = connection.prepareStatement(
				"merge into test (student_no, subject_cd, school_cd, no, point, class_num) key(student_no, subject_cd, school_cd, no) values (?, ?, ?, ?, ?, ?)"
			);
			statement.setString(1, test.getStudent().getNo());
			statement.setString(2, test.getSubject().getCd());
			statement.setString(3, test.getSchool().getCd());
			statement.setInt(4, test.getNo());
			statement.setInt(5, test.getPoint());
			statement.setString(6, test.getClassNum());
			count = statement.executeUpdate();
		} finally {
			if (statement != null) statement.close();
			if (connection != null) connection.close();
		}
		return count > 0;
	}
}