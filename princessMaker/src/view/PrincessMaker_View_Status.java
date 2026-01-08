package view;

import model.PrincessMaker_VO_Characters;

public class PrincessMaker_View_Status extends PrincessMaker_View_ScheduleMenu {
	/**
	 * 캐릭터 정보를 출력하고 메뉴 선택값을 받아 반환
	 */
	public int displayStatusAndMenu(PrincessMaker_VO_Characters character) {
		System.out.println("\n==================================================");
		System.out.println("   ✨ " + character.getChar_NAME() + "의 정보 (" + character.getAge() + "세 / "
				+ character.getMonth() + "개월차) ✨");
		System.out.println("==================================================");
		System.out.printf("  🧠 지  능 : %-5d   🔋 체  력 : %-5d\n", character.getIq(), character.getStamina());
		System.out.printf("  🔥 스트레스: %-5d   💰 소지금 : %-5d G\n", character.getStress(), character.getMoney());
		System.out.println("  📜 상  태 : " + (character.getCondition() == null ? "정상" : character.getCondition()));
		System.out.println("==================================================");

		// 상속받은 메뉴 출력 메서드 호출
		return showScheduleMenu();
	}
}