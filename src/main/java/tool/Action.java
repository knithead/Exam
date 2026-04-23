package tool;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface Action {
	// 各アクションクラスがこのメソッドを実装する
	public abstract void execute(HttpServletRequest request, HttpServletResponse response) throws Exception;
}