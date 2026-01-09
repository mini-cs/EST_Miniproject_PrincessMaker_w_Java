package controller;

import java.util.Scanner;

import DAO.PrincessMaker_DAO;
import model.PrincessMaker_Model_Schedule;
import model.PrincessMaker_VO_Characters;
import view.PrincessMaker_View;
import view.PrincessMaker_View_ScheduleMenu;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		PrincessMaker_DAO dao = new PrincessMaker_DAO();
		PrincessMaker_View view = new PrincessMaker_View_ScheduleMenu();
		PrincessMaker_VO_Characters character = null;
		PrincessMaker_Model_Schedule pmms = new PrincessMaker_Model_Schedule();
		
		// 게임시작시 반복문 실행
		while(true) {
			// 게임시작 직후
			if(view.loginFlag == false && view.loadFlag == false)	{
				int choice_Start = view.showStartMenu();
				switch(choice_Start) {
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
					System.exit(0);
					break;
				}
				System.out.println(view.loginFlag);
			}
			// 로그인 성공 후
			if(view.loginFlag == true && view.loadFlag == false)	{
				while(view.loginFlag == true && view.loadFlag == false) {
					int choice_Char = view.showCharMenu();
					switch(choice_Char) {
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
						System.exit(0);
						break;			
					}	
				}
			}

			
			// 캐릭터 로드 성공 후
			if (view.loginFlag == true && view.loadFlag == true && view.gameFlag == false) {
				while(view.loadFlag == true && view.gameFlag == false) {
					System.out.println(character.toString());
					int choice_Game = view.showScheduleMenu();
					if(choice_Game ==1) {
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
					} // 0. 메인(로그인/회원가입)으로 돌아가기
					else if (choice_Game == 0) {
						System.out.println(">>> 로그아웃합니다. 메인 화면으로 이동합니다...");
						
						// 모든 Flag 꺼서 로그인 전으로 돌아감
						view.loadFlag = false;
						view.loginFlag = false;
						
						break;
					}
					// 잘못된 입력 처리
					else {
						System.out.println(">>> 잘못된 번호입니다. 다시 선택해 주세요.");
					}
				}	
			}
		}
	}
	
}
