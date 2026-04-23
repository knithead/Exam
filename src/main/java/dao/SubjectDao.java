package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.School;
import bean.Subject;

public class SubjectDao extends Dao {

	// 科目コードと学校から1件取得
	public Subject get(String cd, School school) throws Exception {
		Subject subject = null;
		Connection connection = getConnection();
		PreparedStatement statement = null;
		ResultSet rs = null;
		try {
			statement = connection.prepareStatement("select * from subject where subject_cd = ? and school_cd = ?");
			statement.setString(1, cd);
			statement.setString(2, school.getCd());
			rs = statement.executeQuery();
			
			if (rs.next()) {
				subject = new Subject();
				subject.setCd(rs.getString("subject_cd"));
				subject.setName(rs.getString("subject_name"));
				subject.setSchool(school);
			}
		} catch (Exception e) {
			throw e;
		} finally {
			if (rs != null) rs.close();
			if (statement != null) statement.close();
			if (connection != null) connection.close();
		}
		return subject;
	}

	// 学校に紐づく科目を全件取得
	public List<Subject> filter(School school) throws Exception {
		List<Subject> list = new ArrayList<>();
		Connection connection = getConnection();
		PreparedStatement statement = null;
		ResultSet rs = null;
		try {
			statement = connection.prepareStatement("select * from subject where school_cd = ? order by subject_cd");
			statement.setString(1, school.getCd());
			rs = statement.executeQuery();
			
			while (rs.next()) {
				Subject subject = new Subject();
				subject.setCd(rs.getString("subject_cd"));
				subject.setName(rs.getString("subject_name"));
				subject.setSchool(school);
				list.add(subject);
			}
		} catch (Exception e) {
			throw e;
		} finally {
			if (rs != null) rs.close();
			if (statement != null) statement.close();
			if (connection != null) connection.close();
		}
		return list;
	}

	// 科目の登録・更新
	public boolean save(Subject subject) throws Exception {
		Connection connection = getConnection();
		PreparedStatement statement = null;
		int count = 0;
		try {
			// 既に同じ科目コードが存在するかチェック
			Subject old = get(subject.getCd(), subject.getSchool());
			if (old == null) {
				// 存在しなければ新規登録 (INSERT)
				statement = connection.prepareStatement("insert into subject (school_cd, subject_cd, subject_name) values (?, ?, ?)");
				statement.setString(1, subject.getSchool().getCd());
				statement.setString(2, subject.getCd());
				statement.setString(3, subject.getName());
			} else {
				// 存在すれば名前を更新 (UPDATE)
				statement = connection.prepareStatement("update subject set subject_name = ? where subject_cd = ? and school_cd = ?");
				statement.setString(1, subject.getName());
				statement.setString(2, subject.getCd());
				statement.setString(3, subject.getSchool().getCd());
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

	// 科目の削除
	public boolean delete(Subject subject) throws Exception {
		Connection connection = getConnection();
		PreparedStatement statement = null;
		int count = 0;
		try {
			statement = connection.prepareStatement("delete from subject where subject_cd = ? and school_cd = ?");
			statement.setString(1, subject.getCd());
			statement.setString(2, subject.getSchool().getCd());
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