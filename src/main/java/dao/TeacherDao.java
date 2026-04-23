package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import bean.School;
import bean.Teacher;

public class TeacherDao extends Dao {
	
	// 教員IDから教員情報を取得するメソッド
	public Teacher get(String id) throws Exception {
		Teacher teacher = null;
		Connection connection = getConnection();
		PreparedStatement statement = null;
		ResultSet rs = null;
		
		try {
			statement = connection.prepareStatement("select * from teacher where teacher_id = ?");
			statement.setString(1, id);
			rs = statement.executeQuery();
			
			if (rs.next()) {
				teacher = new Teacher();
				teacher.setId(rs.getString("teacher_id"));
				teacher.setPassword(rs.getString("password"));
				teacher.setName(rs.getString("teacher_name"));
				
				// 学校コードからSchoolDaoを使ってSchoolオブジェクトを取得し、セットする
				SchoolDao schoolDao = new SchoolDao();
				School school = schoolDao.get(rs.getString("school_cd"));
				teacher.setSchool(school);
			}
		} catch (Exception e) {
			throw e;
		} finally {
			if (rs != null) rs.close();
			if (statement != null) statement.close();
			if (connection != null) connection.close();
		}
		return teacher;
	}
	
	// ログイン処理を行うメソッド
	public Teacher login(String id, String password) throws Exception {
		Teacher teacher = get(id);
		// IDで見つかった教員のパスワードが、入力されたパスワードと一致するか確認
		if (teacher != null && teacher.getPassword().equals(password)) {
			return teacher;
		}
		return null;
	}
}