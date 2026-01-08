package model;

import java.util.Random;

public class PrincessMaker_Model_StatManager {
	private Random rd = new Random();

	// 체크용 메서드 : 실행 가능한지 확인
	public boolean canStudy(PrincessMaker_VO_Characters character) {
		return character.getMoney() >= 20;
	}

	public boolean canJob(PrincessMaker_VO_Characters character) {
		return character.getStamina() > 10;
	}

	public boolean canRest(PrincessMaker_VO_Characters character) {
		return character.getMoney() >= 20;
	}

	
	// 실행용 메서드 : 실제 수치 변경
	// 1. 공부
	public void performStudy(PrincessMaker_VO_Characters character) {
		if (character.getMoney() < 20) {
			System.out.println("자금이 부족하여 공부할 수 없습니다.");
			return;
		}

		// 지능 증가량 계산(스트레스 패널티 적용)
		int iqGain = getRandom(8, 12);
		if (character.getStress() >= 85) {
			iqGain /= 2; // 지능증가량 -50%
		}
		
		character.setIq(character.getIq() + iqGain);
        character.setStamina(character.getStamina() - getRandom(2, 4));
        character.setStress(character.getStress() + getRandom(3, 6));
        character.setMoney(character.getMoney() - 30);

        applyCommonPenalty(character);
    }
	
	// 2. 알바하기
    public void performJob(PrincessMaker_VO_Characters character) {
        if (character.getStamina() <= 10) {
            System.out.println("체력이 부족하여 일을 할 수 없습니다.");
            return;
        }

        int iqGain = getRandom(1, 2);
        if (character.getStress() >= 85) {
            iqGain /= 2;
        }

        character.setIq(character.getIq() + iqGain);
        character.setStamina(character.getStamina() - getRandom(8, 12));
        character.setStress(character.getStress() + getRandom(5, 10));
        character.setMoney(character.getMoney() + getRandom(40, 60));

        applyCommonPenalty(character);
    }

    // 3. 휴식하기
    public void performRest(PrincessMaker_VO_Characters character) {
        if (character.getMoney() < 20) {
            System.out.println("자금이 부족하여 휴식할 수 없습니다.");
            return;
        }

        character.setStamina(character.getStamina() + getRandom(8, 12));
        character.setStress(character.getStress() - getRandom(10, 15));
        character.setMoney(character.getMoney() - 20);

        applyCommonPenalty(character);
    }

    // 공통 패널티 및 수치 보정
    private void applyCommonPenalty(PrincessMaker_VO_Characters character) {
    	// 1. 활동 한 번에 1개월 경과
        character.setMonth(character.getMonth() + 1);

        // 2. 12개월마다 나이 한 살 먹기
        if (character.getMonth() % 12 == 0) {
            character.setAge(character.getAge() + 1);
            System.out.println("\n[이벤트] 축하합니다! " + character.getChar_NAME() + "이(가) 나이를 한 살 더 먹어 " 
                                + character.getAge() + "살이 되었습니다! 🎉");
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
        if (character.getStamina() < 0) character.setStamina(0);
        if (character.getStress() < 0) character.setStress(0);
        if (character.getMoney() < 0) character.setMoney(0);
    }

    private int getRandom(int min, int max) {
        return rd.nextInt((max - min) + 1) + min;
    }
}
