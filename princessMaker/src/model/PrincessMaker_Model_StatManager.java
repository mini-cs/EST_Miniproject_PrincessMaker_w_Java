package model;

import java.util.Random;

import view.PrincessMaker_View;

public class PrincessMaker_Model_StatManager {
	private Random rd = new Random();
	PrincessMaker_View view = new PrincessMaker_View();

	// 체크용 메서드 : 실행 가능한지 확인
	public boolean canStudy(PrincessMaker_VO_Characters character) {
		return character.getMoney() >= 20;
	}

	public boolean canJob(PrincessMaker_VO_Characters character) {
		return character.getStamina() > 10;
	}

	public boolean canRest(PrincessMaker_VO_Characters character) {
		return true;

	}
	// character.getMoney() >= 20;

	// 실행용 메서드 : 실제 수치 변경
	// 1. 공부
	public PrincessMaker_VO_Characters performStudy(PrincessMaker_VO_Characters character) {

		// 지능 증가량 계산(스트레스 패널티 적용)
		int iqGain = getRandom(8, 12);
		if (character.getStress() >= 85) {
			iqGain /= 2; // 지능증가량 -50%
		}

		character.setIq(character.getIq() + iqGain);
		character.setStamina(character.getStamina() - getRandom(2, 4));
		character.setStress(character.getStress() + getRandom(3, 6));
		character.setMoney(character.getMoney() - 30);

		character = applyCommonPenalty(character);
		return character;
	}

	// 2. 알바하기
	public PrincessMaker_VO_Characters performJob(PrincessMaker_VO_Characters character) {

		int iqLoss = getRandom(3, 5);
		if (character.getStress() >= 85) {
			iqLoss += 2;
		}
		character.setIq(character.getIq() - iqLoss);
		character.setStamina(character.getStamina() - getRandom(8, 12));
		character.setStress(character.getStress() + getRandom(5, 10));
		character.setMoney(character.getMoney() + getRandom(40, 60));

		if (character.getIq() < 0) {
			character.setIq(0);
		}

		return applyCommonPenalty(character);
	}

	// 3. 휴식하기
	public PrincessMaker_VO_Characters performRest(PrincessMaker_VO_Characters character) {

		// 1. 지능 감소량 설정 (휴식은 알바보다 적게 깎이도록 1~2 정도로 설정)
		int iqLoss = getRandom(1, 2);
		character.setIq(character.getIq() - iqLoss);

		// 2. 지능 0 이하 방어 (에러 방지용)
		if (character.getIq() < 0) {
			character.setIq(0);
		}

		character.setStamina(character.getStamina() + getRandom(8, 12));
		character.setStress(character.getStress() - getRandom(10, 15));

		return applyCommonPenalty(character);
	}

	// 공통 패널티 및 수치 보정
	public PrincessMaker_VO_Characters applyCommonPenalty(PrincessMaker_VO_Characters character) {
		// 1. 활동 한 번에 1개월 경과
		character.setMonth(character.getMonth() + 1);

		// 2. 12개월마다 나이 한 살 먹기
		if (character.getMonth() - 13 == 0) {
			character.setAge(character.getAge() + 1);
			System.out.println("\n[이벤트] 축하합니다! " + character.getChar_NAME() + "이(가) 나이를 한 살 더 먹어 " + character.getAge()
					+ "살이 되었습니다! 🎉");
		}else if(character.getMonth() - 25 == 0) {
			character.setAge(character.getAge() + 1);
			System.out.println("\n[이벤트] 축하합니다! " + character.getChar_NAME() + "이(가) 어느덧 " + character.getAge()
					+ "살이 되어 육성기간이 모두 종료되었습니다! 🎉");
		}

		// 스트레스 70 이상: 체력 -2
		if (character.getStress() >= 70) {
			character.setStamina(character.getStamina() - 2);
		}

		// 스트레스 90 이상: 불량 엔딩 (상태 문자열 변경 예시)
		if (character.getStress() >= 90) {
			character.setCondition("불량");
			System.out.println("스트레스가 90을 넘어 불량 상태가 되었습니다!");
		}

		// 수치 하한 보정 (0 미만 방지)
		if (character.getStamina() < 0)
			character.setStamina(0);
		if (character.getStress() < 0)
			character.setStress(0);
		if (character.getMoney() < 0)
			character.setMoney(0);
		if (character.getIq() < 0)
			character.setIq(0);

		view.delay_2();
		return character;
	}

	private int getRandom(int min, int max) {
		return rd.nextInt((max - min) + 1) + min;
	}

	public void clampStats(PrincessMaker_VO_Characters c) {
		c.setStress(Math.max(0, Math.min(100, c.getStress())));
		c.setStamina(Math.max(0, Math.min(100, c.getStamina())));
		c.setIq(Math.max(0, Math.min(100, c.getIq())));
	}

}
