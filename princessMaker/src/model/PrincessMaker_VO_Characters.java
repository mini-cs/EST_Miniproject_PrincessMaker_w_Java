package model;

import java.time.LocalDateTime;

public class PrincessMaker_VO_Characters extends PrincessMaker_VO_Users {
	private String user_ID;
	private int char_ID;
	private String char_NAME;
	private int age;
	private int stamina;
	private int iq;
	private int stress;
	private String condition;
	private int month;
	private int money;
	private LocalDateTime recent_DATE;
	
	// getter	// setter
	public String getUser_ID() {
		return user_ID;
	}
	public void setUser_ID(String user_ID) {
		this.user_ID = user_ID;
	}
	public int getChar_ID() {
		return char_ID;
	}
	public void setChar_ID(int char_ID) {
		this.char_ID = char_ID;
	}
	public String getChar_NAME() {
		return char_NAME;
	}
	public void setChar_NAME(String char_NAME) {
		this.char_NAME = char_NAME;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public int getStamina() {
		return stamina;
	}
	public void setStamina(int stamina) {
		this.stamina = stamina;
	}
	public int getIq() {
		return iq;
	}
	public void setIq(int iq) {
		this.iq = iq;
	}
	public int getStress() {
		return stress;
	}
	public void setStress(int stress) {
		this.stress = stress;
	}
	public String getCondition() {
		return condition;
	}
	public void setCondition(String condition) {
		this.condition = condition;
	}
	public int getMonth() {
		return month;
	}
	public void setMonth(int month) {
		this.month = month;
	}
	public int getMoney() {
		return money;
	}
	public void setMoney(int money) {
		this.money = money;
	}
	public LocalDateTime getRecent_DATE() {
		return recent_DATE;
	}
	public void setRecent_DATE(LocalDateTime recent_DATE) {
		this.recent_DATE = recent_DATE;
	}
	
	// toString
	@Override
	public String toString() {
		return "PrincessMaker_VO_Characters [user_ID=" + user_ID + ", char_ID=" + char_ID + ", char_NAME=" + char_NAME
				+ ", age=" + age + ", stamina=" + stamina + ", iq=" + iq + ", stress=" + stress + ", condition="
				+ condition + ", month=" + month + ", money=" + money + ", recent_DATE=" + recent_DATE + "]";
	}
	
	public String toGameString() {
		return "PrincessMaker_VO_Characters [이름 = " + char_NAME
				+ ", age=" + age + ", 체력 = " + stamina + ", 지능 = " + iq + ", 스트레스 = " + stress + ", 상태 = "
				+ condition + ", " + month%12 + " 월, 자금 =" + money + "]";
	}
	
	// 기본생성자
	public PrincessMaker_VO_Characters(String user_ID, int char_ID,
			String char_NAME, int age, int stamina, int iq, int stress, String condition, int month, int money,
			LocalDateTime recent_DATE) {
		this.user_ID = user_ID;
		this.char_ID = char_ID;
		this.char_NAME = char_NAME;
		this.age = age;
		this.stamina = stamina;
		this.iq = iq;
		this.stress = stress;
		this.condition = condition;
		this.month = month;
		this.money = money;
		this.recent_DATE = recent_DATE;
	}
	
	public PrincessMaker_VO_Characters() {
	}
	
	// 캐릭터 새로 생성시 생성자
	public PrincessMaker_VO_Characters(String id, String name) {
		this.user_ID = id;
		this.char_NAME = name;
		this.age = 17;
		this.stamina = 50;
		this.iq = 40;
		this.stress = 20;
		this.condition = "보통";
		this.month = 1;
		this.money = 300;
		this.recent_DATE = LocalDateTime.now();
	}
}