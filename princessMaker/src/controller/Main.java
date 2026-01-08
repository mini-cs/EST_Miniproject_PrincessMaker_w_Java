package controller;

import java.util.ArrayList;
import java.util.Scanner;

import DAO.PrincessMaker_DAO;
import model.PrincessMaker_VO_Users;
import view.PrincessMaker_View;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		PrincessMaker_DAO dao = new PrincessMaker_DAO();
		PrincessMaker_View view = new PrincessMaker_View();
	
		// 게임시작시 반복문 실행
		while(true) {
			// 게임시작 직후
			if(view.loginFlag == false && view.loadFlag == false)	{
				int choice_Start = view.showStartMenu();
				switch(choice_Start) {
				case 1:
					// 회원가입
					view.showSignUp();
					break;
				case 2:
					// 로그인
					view.showSignIn();
					break;
				default:
					// 게임종료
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
						view.showCharLoad();
						break;
					case 2:
						// 2. 새로시작
						view.showCharCreate();
						break;
					case 3:
						// 3. 뒤로가기
						view.loginFlag = false;
						view.loadFlag = false;
						break;					
					}	
				}
			}
			// 캐릭터 로드 성공 후
			if (view.loadFlag == true) {
				int choice_Schedule = view.showScheduleMenu();
				
				switch(choice_Schedule) {
				case 1:
					// 1. 교육
				
				case 2:
					// 2. 아르바이트
				case 3:
					// 3. 휴식
				case 4:
					// 4. 이벤트 - 수확제
				case 5:
					// 5. 이벤트 - 무도회
				case 6:
					// 6. 이벤트 - 아픔
				}
			}


		}
	}
	
}
