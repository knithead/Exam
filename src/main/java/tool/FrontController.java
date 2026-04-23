package tool;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// 「.action」で終わるURLすべてをこのサーブレットで処理する設定
@WebServlet(urlPatterns = { "*.action" })
public class FrontController extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		try {
			// URLのパスから、実行すべきアクションクラスの名前を自動生成する
			// 例: /scoremanager/Login.action → scoremanager.LoginAction に変換
			String path = request.getServletPath().substring(1);
			String name = path.replace(".a", "A").replace('/', '.');

			// 文字列からクラスを特定し、インスタンス（実体）を作る
			Action action = (Action) Class.forName(name).getDeclaredConstructor().newInstance();

			// そのクラスの execute メソッドを実行する
			action.execute(request, response);

		} catch (Exception e) {
			e.printStackTrace(out); // エラー時は画面にエラー内容を表示
		}
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doPost(request, response);
	}
}