package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import bean.School;

public class SchoolDao extends Dao {
	
	public School get(String cd) throws Exception {
		School school = null;
		Connection connection = getConnection();
		PreparedStatement statement = null;
		ResultSet rs = null;
		
		try {
			// データベースから学校コードを条件に検索
			statement = connection.prepareStatement("select * from school where school_cd = ?");
			statement.setString(1, cd);
			rs = statement.executeQuery();
			
			// 見つかったらBeanにデータをセット
			if (rs.next()) {
				school = new School();
				school.setCd(rs.getString("school_cd"));
				school.setName(rs.getString("school_name"));
			}
		} catch (Exception e) {
			throw e;
		} finally {
			// 使い終わったリソースを解放
			if (rs != null) rs.close();
			if (statement != null) statement.close();
			if (connection != null) connection.close();
		}
		return school;
	}
}