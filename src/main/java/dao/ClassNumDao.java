package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.School;

public class ClassNumDao extends Dao {

	// 学校に紐づくクラス番号の「文字列のリスト」を取得 (画面のプルダウン用)
	public List<String> filter(School school) throws Exception {
		List<String> list = new ArrayList<>();
		Connection connection = getConnection();
		PreparedStatement statement = null;
		ResultSet rs = null;
		try {
			// クラス番号順に取得
			statement = connection.prepareStatement("select class_num from classnum where school_cd = ? order by class_num");
			statement.setString(1, school.getCd());
			rs = statement.executeQuery();
			
			while (rs.next()) {
				list.add(rs.getString("class_num"));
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
}