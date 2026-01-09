package view;

public class PrincessMaker_View_ScheduleMenu extends PrincessMaker_View{
	public int showScheduleMenu() {
//		super.clearScreen();
		
		System.out.println("\n[ 🗓️ 이번 달 일정을 선택해 주세요 ]");
        System.out.println("------------------------------------");
        System.out.println(" 1. 교육 받기  (💰 30G 소모 / 🧠 지능 상승!!)");
        System.out.println(" 2. 알바 하기 (🔋 체력 소모 / 💰 골드 획득!!)");
        System.out.println(" 3. 휴식 하기  (💰 비용 FREE / 🔥 스트레스 감소↓)");
        System.out.println(" 4. 왕궁 무도회 (👗 드레스 100G / ✨ 스트레스 0!!!)");
        System.out.println(" 0. 저장 및 종료");
        System.out.println("------------------------------------");
        System.out.print(">> 선택: ");

        return sc.nextInt();
	}
	
	
	// 저장 및 종료
	public int showSave() {
		System.out.println("=========");
		System.out.println("   저장   ");
		System.out.println("=========");
		System.out.println("1. 새로저장");
		System.out.println("2. 덮어쓰기");
		System.out.println("=========");
		System.out.print(">> 선택: ");
		return sc.nextInt();
	}
	
	
}
