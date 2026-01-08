package model;

public class PrincessMaker_Model_Schedule {
	private PrincessMaker_Model_StatManager manager = new PrincessMaker_Model_StatManager();

	public void runSchedule(int choice, PrincessMaker_VO_Characters character) {
		switch (choice) {
		case 1:
			startStudy(character);
			break;
		case 2:
			startJob(character);
			break;
		case 3:
			startRest(character);
			break;
		default:
			System.out.println("알 수 없는 스케줄입니다.");
			break;
		}
	}

	private void startStudy(PrincessMaker_VO_Characters character) {
		if (manager.canStudy(character)) {
			manager.performStudy(character);
			System.out.println("📚 [교육] " + character.getChar_NAME() + "이(가) 열심히 공부하여 한층 더 똑똑해졌습니다!");
		} else {
			System.out.println("❌ [실패] 교육비가 부족하여 공부할 수 없습니다. 우선 일하러 가볼까요? (현재: " + character.getMoney() + "G)");
		}
	}

	private void startJob(PrincessMaker_VO_Characters character) {
		if (manager.canJob(character)) {
			manager.performJob(character);
			System.out.println("💰 [알바] " + character.getChar_NAME() + "이(가) 돈을 벌었습니다. 부자되기는 식은 죽 먹기죠!");
		} else {
			System.out.println("❌ [실패] 체력이 바닥났습니다! 이대로는 무리예요. 좀 쉬어야겠어요.");
		}
	}

	private void startRest(PrincessMaker_VO_Characters character) {
		if (manager.canRest(character)) {
			manager.performRest(character);
			System.out.println("🛌 [휴식] " + character.getChar_NAME() + "이(가) 푹 쉬고 스트레스를 풀었습니다. 너무 개운해요.");
		} else {
			System.out.println("❌ [실패] 휴식을 취하기엔 지갑이 너무 가볍습니다. 일을 해서 자금을 마련해야 해요.");
		}
	}
}
