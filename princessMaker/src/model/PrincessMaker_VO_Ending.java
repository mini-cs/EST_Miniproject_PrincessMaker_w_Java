package model;

public class PrincessMaker_VO_Ending {
	private String user_ID;
	private int ending_ID;
	private int end_NO;
	
	
	public String getUser_ID() {
		return user_ID;
	}
	public void setUser_ID(String user_ID) {
		this.user_ID = user_ID;
	}
	public int getEnding_ID() {
		return ending_ID;
	}
	public void setEnding_ID(int ending_ID) {
		this.ending_ID = ending_ID;
	}
	public int getEnd_No() {
		return end_NO;
	}
	public void setEnd_No(int end_No) {
		this.end_NO = end_No;
	}
	

	@Override
	public String toString() {
		return "PrincessMaker_VO_Ending [user_ID=" + user_ID + ", ending_ID=" + ending_ID + ", end_NO=" + end_NO + "]";
	}
	
	
	// 생성자
	public PrincessMaker_VO_Ending() {
		
	}
	
	public PrincessMaker_VO_Ending(String user_ID, int ending_ID, int end_NO) {
		super();
		this.user_ID = user_ID;
		this.ending_ID = ending_ID;
		this.end_NO = end_NO;
	}
	
	}
	


