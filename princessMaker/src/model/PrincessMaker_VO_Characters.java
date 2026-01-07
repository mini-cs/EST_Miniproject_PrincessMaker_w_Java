package model;

public class PrincessMaker_VO_Characters {
	private String name;
	private int age;
	private int stamina;
	private int iq;
	private int stress;
	private String condition;
	private int month;
	private int money;
	private int char_ID;
	private String user_ID;
	private String recent_DATE;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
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
	public int getChar_ID() {
		return char_ID;
	}
	public void setChar_ID(int char_ID) {
		this.char_ID = char_ID;
	}
	public String getUser_ID() {
		return user_ID;
	}
	public void setUser_ID(String user_ID) {
		this.user_ID = user_ID;
	}
	public String getRecent_DATE() {
		return recent_DATE;
	}
	public void setRecent_DATE(String recent_DATE) {
		this.recent_DATE = recent_DATE;
	}
	@Override
	public String toString() {
		return "PrincessMaker_VO_Characters [name=" + name + ", age=" + age + ", stamina=" + stamina + ", iq=" + iq
				+ ", stress=" + stress + ", condition=" + condition + ", month=" + month + ", money=" + money
				+ ", char_ID=" + char_ID + ", user_ID=" + user_ID + ", recent_DATE=" + recent_DATE + "]";
	}
	
	
	// 생성자
	public PrincessMaker_VO_Characters() {
		
	}
	
	
	public PrincessMaker_VO_Characters(String name, int age, int stamina, int iq, int stress, String condition,
			int month, int money, int char_ID, String user_ID, String recent_DATE) {
		super();
		this.name = name;
		this.age = age;
		this.stamina = stamina;
		this.iq = iq;
		this.stress = stress;
		this.condition = condition;
		this.month = month;
		this.money = money;
		this.char_ID = char_ID;
		this.user_ID = user_ID;
		this.recent_DATE = recent_DATE;
	}
	
}