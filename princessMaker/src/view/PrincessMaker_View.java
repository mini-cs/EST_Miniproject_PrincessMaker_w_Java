package view;

import java.util.Scanner;

public class PrincessMaker_View {
	protected Scanner sc = new Scanner(System.in);
	
	// 시작 메뉴 보여주기
	public int showStartMenu() {
		clearScreen();
		System.out.println("============================");
		System.out.println("1. 회원가입 / 2. 로그인 / 3. 종료");
		System.out.println("============================");
		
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
	
	
	// 스케쥴 메뉴
	public void showScheduleMenu() {
		clearScreen();
		PrincessMaker_View_ScheduleMenu pmsm = new PrincessMaker_View_ScheduleMenu();
		pmsm.showScheduleMenu();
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
