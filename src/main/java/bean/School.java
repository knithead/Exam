package bean;

import java.io.Serializable;

public class School implements Serializable {
	
	// 属性（フィールド）
	private String cd;
	private String name;
	
	// ゲッターとセッター（操作）
	public String getCd() {
		return cd;
	}
	
	public void setCd(String cd) {
		this.cd = cd;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
}