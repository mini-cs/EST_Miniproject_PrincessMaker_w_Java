package view;

import java.util.Scanner;

import model.PrincessMaker_Model_Schedule;
import model.PrincessMaker_VO_Characters;
import model.PrincessMaker_VO_EndingList;

public class PrincessMaker_View {
	protected Scanner sc = new Scanner(System.in);
	
	public static boolean loginFlag = false, loadFlag = false, gameFlag = false;
	
	public static String loginUser;
	
	// 시작 메뉴 보여주기
	public int showStartMenu() {
		clearScreen();
		System.out.println("=====================================");
		System.out.println("1. 회원가입 / 2. 로그인 / 3. 엔딩 / 4. 종료");
		System.out.println("=====================================");
		
		System.out.print(">> ");
		return sc.nextInt();
	}

	
	// 회원가입 
	public void showSignUp() {
		clearScreen();
		PrincessMaker_View_SignUp pmsu = new PrincessMaker_View_SignUp();
		pmsu.showSignUp();
	}
	
	
	// 로그인
	public void showSignIn() {
		clearScreen();
		PrincessMaker_View_SignIn pmsi = new PrincessMaker_View_SignIn();
		pmsi.showSignIn();
	}
	
	
	// 캐릭터 메뉴
	public int showCharMenu() {
		clearScreen();
		System.out.println("=================================");
		System.out.println("1. 캐릭터로드 / 2. 새로시작 / 3. 뒤로가기");
		System.out.println("=================================");
		
		System.out.print(">> ");
		return sc.nextInt();
	}
	
	// 캐릭터 로드 메뉴
	public PrincessMaker_VO_Characters showCharLoad() {
		PrincessMaker_View_CharMenu pmcm = new PrincessMaker_View_CharMenu();
		return pmcm.showCharLoad();
	}
	
	// 캐릭터 생성 메뉴
	public PrincessMaker_VO_Characters showCharCreate() {
		PrincessMaker_View_CharMenu pmcm = new PrincessMaker_View_CharMenu();
		return pmcm.createChar();
	}
	
	
	public void showGameMenu() {
		PrincessMaker_Model_Schedule pms = new PrincessMaker_Model_Schedule();
		pms.runSchedule(0, null);
	}
	
	// 스케쥴 메뉴
	public int showScheduleMenu() {
		clearScreen();
		System.out.println("=====================================");
		System.out.println("1. 교육 / 2. 아르바이트 / 3. 휴식 / 4. 저장");
		System.out.println("=====================================");
		
		System.out.print(">> ");
		return sc.nextInt();
	}
	
	
	// 엔딩 선택시
	public PrincessMaker_VO_EndingList showEndingList() {
		View_Ending ve = new View_Ending();
		return ve.showEndingList();
	}
	
	
	// 종료하기
	public void showExit() {
		clearScreen();
		System.out.println("종료합니다.");
	}
	
	
	// 2초 딜레이
	public void delay_2() {
		try {
		    Thread.sleep(2000); // 2초간 멈춤
		} catch (InterruptedException e) {
		    e.printStackTrace();
		}
	}
	
	
	// 출력 클리어하기
	public void clearScreen() {
        for (int i = 0; i < 50; i++) { 
            System.out.println(); 
        } 
	}
	
}
