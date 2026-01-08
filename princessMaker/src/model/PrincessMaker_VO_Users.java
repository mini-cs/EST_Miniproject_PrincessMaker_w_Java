package model;

public class PrincessMaker_VO_Users {
	protected String userId;
	private String userPw;
	private String userName;
	
	
	// getter	// setter
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getUserPw() {
		return userPw;
	}
	public void setUserPw(String userPw) {
		this.userPw = userPw;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	
	
	// toString
	@Override
	public String toString() {
		System.out.println("로그인 성공");
		return  userName + "님 환영합니다";
	}
	
	
	// 기본 생성자 
	public PrincessMaker_VO_Users(String userId, String userPw, String userName) {
		super();
		this.userId = userId;
		this.userPw = userPw;
		this.userName = userName;
	}
	
	public PrincessMaker_VO_Users() {
		super();
	}
	
}
