package dao;

import java.sql.Connection;

import javax.naming.InitialContext;
import javax.sql.DataSource;

public class Dao {
	// データソースを保持する変数
	private DataSource ds;

	// データベース接続を取得するメソッド
	public Connection getConnection() throws Exception {
		// 初回呼び出し時にデータソースを探して設定する（JNDIルックアップ）
		if (ds == null) {
			InitialContext ic = new InitialContext();
			// context.xmlで設定した jdbc/score を探す
			ds = (DataSource) ic.lookup("java:comp/env/jdbc/score");
		}
		// 接続を返す
		return ds.getConnection();
	}
}