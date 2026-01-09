package controller;

import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

import DAO.PrincessMaker_DAO;
import DAO.PrincessMaker_DAO_Char;
import model.PrincessMaker_Model_Schedule;
import model.PrincessMaker_VO_Characters;
import view.PrincessMaker_View;
import view.PrincessMaker_View_ScheduleMenu;
import view.View_AsciiArt;
import view.View_Status;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		PrincessMaker_DAO dao = new PrincessMaker_DAO();
		PrincessMaker_View view = new PrincessMaker_View();
		PrincessMaker_View_ScheduleMenu viewS = new PrincessMaker_View_ScheduleMenu();
		PrincessMaker_VO_Characters character = null;
		PrincessMaker_Model_Schedule pmms = new PrincessMaker_Model_Schedule();
		PrincessMaker_DAO_Char daoC = new PrincessMaker_DAO_Char();
		View_AsciiArt viewA = new View_AsciiArt();
		View_Status viewSt = new View_Status();

		// 게임시작시 게임 시작 화면 출력
		while (true) {
			viewA.startGameDisplay();

			try {
				System.in.read();
			} catch (IOException e) {
				e.printStackTrace();
			}
			break;
		}

		// 게임 시작후 반복문 실행
		while (true) {
			// 게임시작 직후
			if (view.loginFlag == false && view.loadFlag == false) {
				int choice_Start = view.showStartMenu();
				switch (choice_Start) {
				case 1:
					// 1. 회원가입
					view.showSignUp();
					break;
				case 2:
					// 2. 로그인
					view.showSignIn();
					break;
				case 3:
					// 3. 엔딩
					view.showEndingList();
					break;
				default:
					// 4. 게임종료
					view.showExit();
				}
				System.out.println(view.loginFlag);
			}
			// 로그인 성공 후
			if (view.loginFlag == true && view.loadFlag == false) {
				while (view.loginFlag == true && view.loadFlag == false) {
					int choice_Char = view.showCharMenu();
					switch (choice_Char) {
					case 1:
						// 1. 캐릭터 로드
						character = view.showCharLoad();
						break;
					case 2:
						// 2. 새로시작
						character = view.showCharCreate();
						break;
					case 3:
						// 3. 종료
						view.showExit();
					}
				}
			}

			// 캐릭터 로드 성공 후
//			if (view.loginFlag == true && view.loadFlag == true && view.gameFlag == false) {
//				while (view.loadFlag == true && view.gameFlag == false) {
//					
//					// [ 자동이벤트 로직 ]
//					// 1. 즉시 가출 체크(스트레스 90이상)
//					if (pmms.isBadCondition(character)) {
//						System.out.println("\n😱 [비상] " + character.getChar_NAME() + "이(가) 가출했습니다!");
//						pmms.showEnding(character);
//						view.loadFlag = false;
//						view.gameFlag = true;
//
//						break;
//					}
//
//					// 2. 자동 병원 체크 (스트레스 80 ~ 89)
//					// 90점 미만일 때만 병원이 구해줍니다.
//					if (character.getStress() >= 80 && character.getStress() < 90) {
//						character = pmms.startSick(character); // 병원 이벤트 (비용 50G, 한 달 소모)
//						
//						// 늘어난 Month를 바탕으로 나이 계산
//						if (character.getMonth() != 0 && character.getMonth() % 12 == 0) {
//							character.setAge(character.getAge() + 1);
//						}
//
//						// 병원 치료 중에도 시간이 흐르므로 24개월 체크
//						if (character.getMonth() >= 24) {
//					        System.out.println("\n[알림] 병원에서 퇴원하자마자 19살 엔딩 시점이 되었습니다!");
//					        pmms.showEnding(character);
//					        view.loadFlag = false; 
//					        view.gameFlag = true;
//					        break; 
//					    }
//
//						// 월 변화 있어야함
//						character = pmms.addMonth(character);
//
//						continue; // 병원 갔다 왔으니 이번 달 메뉴 출력은 건너뛰고 다음 달로!
//					}

//					System.out.println(character.toGameString());

			
			// 현재 스테이터스 창 출력
			viewSt.showStatus(character.getChar_NAME(), character.getAge(), character.getStamina(), character.getIq(),
					character.getStress(), character.getCondition(), character.getMonth(), character.getMoney());
			int choice_Game = viewS.showScheduleMenu();
			
			// 일정 실행
			character = pmms.runSchedule(choice_Game, character);

			// ===============================
			// [자동 이벤트 판정 로직]
			// ===============================

			// 불량 엔딩
			if (character.getStress() >= 90) {
			    System.out.println("\n😱 [비상] 스트레스를 견디지 못하고 가출했습니다!");
			    pmms.showEnding(character);
			    break;
			}

			// 병원 이벤트 (80~89, 랜덤)
			if (character.getStress() >= 80 && character.getStress() < 90) {
			    Random rd = new Random();
			    int chance = rd.nextInt(100);

			    if (chance < 30) { // 30% 확률
			        character = pmms.startSick(character);
			        System.out.println("🏥 병원에 실려 갔습니다...");
			        continue; // 병원 가면 그 달 종료
			    } else {
			        System.out.println("😵 몸이 안 좋았지만 억지로 버텼습니다...");
			    }
			}
			
			if (choice_Game == 1) {
				// 1. 교육
				character = pmms.runSchedule(choice_Game, character);
			} // 2. 알바
			else if (choice_Game == 2) {
				character = pmms.runSchedule(choice_Game, character);
			} // 3. 휴식
			else if (choice_Game == 3) {
				character = pmms.runSchedule(choice_Game, character);
			} // 4. 무도회
			else if (choice_Game == 4) {
				character = pmms.runSchedule(choice_Game, character);
			} else if (choice_Game == 0) {
				// 0. 저장 및 종료
				int choice_Save = viewS.showSave();
				if (choice_Save == 1) {
					daoC.charNew(character);
				} else if (choice_Save == 2) {
					daoC.charUpdate(character);
				}
				// 프로그램 종료
				view.showExit();
			}

			if (character.getMonth() >= 24) {
				System.out.println("\n[알림] 어느덧 19살이 되어 육성기간이 모두 종료되었습니다!");
				pmms.showEnding(character); // 엔딩 판독 및 출력

				// 루프를 종료시키기 위한 설정
				view.loadFlag = false;
				view.gameFlag = true;
				break;
			}
		}
		System.out.println(">> 종료합니다.");
	}

}
