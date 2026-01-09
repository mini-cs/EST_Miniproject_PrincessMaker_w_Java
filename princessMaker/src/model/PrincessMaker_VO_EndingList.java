package model;

public class PrincessMaker_VO_EndingList {
	private int ending_ID;
	private String end_NAME;
	private String end_ACSIIART;
	
	
	public int getEnding_ID() {
		return ending_ID;
	}
	public void setEnding_ID(int ending_ID) {
		this.ending_ID = ending_ID;
	}
	public String getEnd_NAME() {
		return end_NAME;
	}
	public void setEnd_NAME(String end_NAME) {
		this.end_NAME = end_NAME;
	}
	public String getEnd_ACSIIART() {
		return end_ACSIIART;
	}
	public void setEnd_ACSIIART(String end_ACSIIART) {
		this.end_ACSIIART = end_ACSIIART;
	}
	
	@Override
	public String toString() {
		return "PrincessMaker_VO_EndingList [ending_ID=" + ending_ID + ", end_NAME=" + end_NAME + ", end_ACSIIART="
				+ end_ACSIIART + "]";
	}
	
	// 생성자
	public PrincessMaker_VO_EndingList() {
	}
	
	public PrincessMaker_VO_EndingList(String end_ACSIIART) {
		this.end_ACSIIART = end_ACSIIART;
	}
	
	public PrincessMaker_VO_EndingList(int ending_ID, String end_NAME, String end_ACSIIART) {
		this.ending_ID = ending_ID;
		this.end_NAME = end_NAME;
		this.end_ACSIIART = end_ACSIIART;
	}
	
	
	
	
	
	
}
