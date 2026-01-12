package model;

import DAO.PrincessMaker_DAO_Char;
import view.PrincessMaker_View;
import view.View_AsciiArt;
import view.View_Ending;

public class PrincessMaker_Model_Schedule {
	private PrincessMaker_Model_StatManager manager = new PrincessMaker_Model_StatManager();
	PrincessMaker_View view = new PrincessMaker_View();
	View_AsciiArt viewA = new View_AsciiArt();
	
	public PrincessMaker_VO_Characters runSchedule(int choice, PrincessMaker_VO_Characters character) {

		// 실행 전 스트레스 체크 (이미 불량 상태라면 즉시 종료)
		if (isBadCondition(character))
			return character;

		switch (choice) {
		case 1:
			viewA.studyDisplay();
			character = startStudy(character);
			break;
		case 2:
			viewA.sideJobDisplay();
			character = startJob(character);
			break;
		case 3:
			viewA.restDisplay();
			character = startRest(character);
			break;
		case 4:
			viewA.partyDisplay();
			character = startBall(character);
			break; // 무도회
		case 5:
			character = startHarvestFestival(character);
			break; // 수확제
		case 6:
			character = startSick(character);
			break; // 아픔
		default:
			return character;
		}

		 if (character.getStress() >= 90) {
		        character.setCondition("불량");
		        showEnding(character);
		        return character;
		    }

		    if (character.getStress() >= 80) {
		        character = startSick(character);
		    }
//		// 실행 후 즉시 불량 엔딩 조건 체크 (90점 이상)
//		if (isBadCondition(character)) {
//			showEnding(character); // 엔딩 화면 출력
//			return character;
//		}

		return character;
	}

	// --- [세부 활동 로직] ---

	private PrincessMaker_VO_Characters startStudy(PrincessMaker_VO_Characters character) {
		if (manager.canStudy(character)) {
			character = manager.performStudy(character);
			System.out.println("📚 [교육] " + character.getChar_NAME() + "이(가) 공부를 통해 한층 더 똑똑해졌습니다!");
			view.delay_2();
			return character;
		}
		System.out.println("❌ " + character.getChar_NAME() + ": \"교육비가 부족한 것 같아요. 일하러 가볼까요?\"");
		view.delay_2();
		return character;
	}

	private PrincessMaker_VO_Characters startJob(PrincessMaker_VO_Characters character) {
		if (manager.canJob(character)) {
			character = manager.performJob(character);
			System.out.println("💰 [알바] " + character.getChar_NAME() + "이(가) 열심히 일해서 돈을 벌었습니다!");
			view.delay_2();
			return character;
		}
		System.out.println("❌ " + character.getChar_NAME() + ": \"체력이 바닥나서 기운이 하나도 없어요. 좀 쉬어야겠어요..\"");
		view.delay_2();
		return character;
	}

	private PrincessMaker_VO_Characters startRest(PrincessMaker_VO_Characters character) {
		if (manager.canRest(character)) {
			character = manager.performRest(character);
			System.out.println("🛌 [휴식] " + character.getChar_NAME() + "이(가) 푹 쉬고 스트레스를 풀었습니다!");
			view.delay_2();
			return character;
		}
		System.out.println("❌ [실패] 휴식을 취하기엔 지갑이 너무 가벼워요. 일하러 가볼까요?");
		view.delay_2();
		return character;
	}

	// --- [자동 발생 및 특수 이벤트] ---

	private PrincessMaker_VO_Characters startHarvestFestival(PrincessMaker_VO_Characters character) {
		System.out.println("\n🌾 [이벤트] 가을 수확제 요리대회에 참가합니다!");
		if (character.getIq() >= 90) {
			character.setMoney(character.getMoney() + 200);
			System.out.println("🏆 우승! 상금 200G를 받고 기분이 최고입니다!");
		} else {
			character.setStress(character.getStress() - 10);
			System.out.println("🍱 아쉽게 우승은 못했지만 축제를 즐겁게 즐겼습니다.");
		}
		character.setMonth(character.getMonth() + 1);
		view.delay_2();
		return character;
	}

	private PrincessMaker_VO_Characters startBall(PrincessMaker_VO_Characters character) {
		if (character.getMoney() < 100) {
			System.out.println("👗 드레스 대여비가 없어 무도회에 가지 못했습니다.");
			view.delay_2();
			return character;
		}
		System.out.println("\n✨ [이벤트] 화려한 왕궁 무도회에 참석하여 스트레스를 날렸습니다!");
		character.setMoney(character.getMoney() - 100);
		character.setStress(0);
		character.setMonth(character.getMonth() + 1);
		view.delay_2();
		return character;
	}

	public PrincessMaker_VO_Characters startSick(PrincessMaker_VO_Characters character) {
		System.out.println("\n🤒 [이벤트] 과로로 쓰러졌습니다! 병원에서 한 달간 치료받습니다.");
		character.setStamina(character.getStamina() +10);
		character.setMoney(character.getMoney() - 40);
		character.setStress(character.getStress() - 25);
		character.setMonth(character.getMonth() + 1);
		view.delay_2();
		return character;
	}

	// --- [엔딩 판독 로직] ---

	public boolean isBadCondition(PrincessMaker_VO_Characters character) {
		return character.getStress() >= 90 ;
//				|| "불량".equals(character.getCondition());
	}

	private static String loginUser;
	
	public void showEnding(PrincessMaker_VO_Characters character) {
		View_Ending ve = new View_Ending();
		System.out.println("\n========================================");
		System.out.println("         ✨ " + character.getChar_NAME() + "의 미래 ✨");
		System.out.println("========================================");

		int iq = character.getIq();
		int stamina = character.getStamina();
		int stress = character.getStress();
		int money = character.getMoney();
		
		
		
//		// 1. 스트레스 90 이상 (불량배)
//	    if (stress >= 90) {
//	        System.out.println("💀 [엔딩: 불량배] 가출하여 어둠의 세계로 떠났습니다...");
//	        // 빨간줄 방지: 본인이 원래 쓰던 ve.showEnding 코드로 숫자만 바꿔 쓰세요!
//	        ve.showEnding(1, loginUser,character.getChar_ID()); 
//
//	    // 2. 의사 (IQ 60 & 체력 50) - 똑똑한데 몸도 챙김
//	    } else if (iq >= 60 && stamina >= 50) {
//	        System.out.println("🩺 [엔딩: 의사] 지성과 강인함을 겸비한 최고의 의사가 되었습니다.");
//	        ve.showEnding(5, loginUser,character.getChar_ID());
//
//	    // 3. 학자 (IQ 60) - 공부에 올인
//	    } else if (iq >= 60) {
//	        System.out.println("🎓 [엔딩: 학자] 나라를 대표하는 위대한 학자가 되었습니다!");
//	        ve.showEnding(4, loginUser,character.getChar_ID());
//
//	    // 4. 하녀 (체력 60) - 일만 해서 체력이 좋고 지능은 낮은 경우
//	    // IQ 조건을 빼거나 낮춰서 일만 했을 때 가장 잘 나오게 설정
//	    } else if (stamina >= 60) {
//	        System.out.println("🧹 [엔딩: 하녀] 왕궁의 살림을 책임지는 하녀장이 되었습니다.");
//	        ve.showEnding(2, loginUser,character.getChar_ID());
//
//	    // 5. 교사 (IQ 45) - 공부를 조금은 한 경우
//	    } else if (iq >= 45) {
//	        System.out.println("👩‍🏫 [엔딩: 교사] 아이들을 가르치는 훌륭한 선생님이 되었습니다.");
//	        ve.showEnding(3, loginUser,character.getChar_ID());
//
//	    // 6. 직장인 (IQ 20 또는 체력 20 또는 돈 100)
//	    // 일만 해서 돈만 많아도 '평범한 딸'이 아니라 '직장인'이 됩니다.
//	    } else if (iq >= 20 || stamina >= 20 || money >= 100) {
//	        System.out.println("💼 [엔딩: 직장인] 성실하게 살아가는 사회인이 되었습니다.");
//	        ve.showEnding(6, loginUser,character.getChar_ID());
//
//	    // 7. 평범한 딸 (진짜 아무것도 안 하고 턴만 넘겼을 때)
//	    } else {
//	        System.out.println("🏡 [엔딩: 평범한 딸] 가족 곁에서 행복하게 살아갑니다.");
//	        ve.showEnding(7, loginUser,character.getChar_ID());
//	    }
	
		
		// 1. 스트레스 90 이상 (불량배) - 최우선 순위
		if (stress >= 90) {
		    System.out.println("💀 [엔딩: 불량배] 가출하였습니다...");
		    ve.showEnding(1, loginUser, character.getChar_ID());

		// 2. 학자 (지능 80 이상) - 의사보다 더 똑똑해야 학자가 되도록 위로 올림
		} else if (iq >= 80) { 
		    System.out.println("🎓 [엔딩: 학자] 위대한 학자가 되었습니다!");
		    ve.showEnding(4, loginUser, character.getChar_ID());

		// 3. 의사 (지능 60 & 체력 50) - 학자보다는 지능이 낮지만 체력이 뒷받침될 때
		} else if (iq >= 60 && stamina >= 50) {
		    System.out.println("🩺 [엔딩: 의사] 명의가 되었습니다.");
		    ve.showEnding(5, loginUser, character.getChar_ID());

		// 4. 교사 (지능 45) - 위 조건들에 안 걸린 적당한 지능
		} else if (iq >= 45) {
		    System.out.println("👩‍🏫 [엔딩: 교사] 선생님이 되었습니다.");
		    ve.showEnding(3, loginUser, character.getChar_ID());

		// 5. 하녀 (체력 60) - 지능은 낮고 체력만 높은 경우
		} else if (stamina >= 60) {
		    System.out.println("🧹 [엔딩: 하녀] 하녀장이 되었습니다.");
		    ve.showEnding(2, loginUser, character.getChar_ID());

		// 6. 직장인 (최소 조건)
		} else if (iq >= 20 || stamina >= 20 || money >= 100) {
		    System.out.println("💼 [엔딩: 직장인] 직장인이 되었습니다.");
		    ve.showEnding(6, loginUser, character.getChar_ID());

		// 7. 평범한 딸
		} else {
		    System.out.println("🏡 [엔딩: 평범한 딸] 평범하게 살아갑니다.");
		    ve.showEnding(7, loginUser, character.getChar_ID());
		}
	    
		System.out.println("========================================\n");
		ve.delay_2();
	}
	
	
	// 로그인 아이디 가져오기
	public void scheduleLoginUser(PrincessMaker_VO_Users user) {
		loginUser = user.getUserId();
	}

	public PrincessMaker_VO_Characters addMonth(PrincessMaker_VO_Characters character) {
		
		return manager.applyCommonPenalty(character);
	}
}