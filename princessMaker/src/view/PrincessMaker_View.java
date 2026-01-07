package view;

import java.awt.Robot;
import java.awt.event.KeyEvent;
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
		PrincessMaker_View_SignUp pmsu = new PrincessMaker_View_SignUp();
		pmsu.showSignUp();
	}
	
	
	// 로그인
	public void showSignIn() {
		PrincessMaker_View_SignIn pmsi = new PrincessMaker_View_SignIn();
		pmsi.showSignIn();
	}
	
	
	// 종료하기
	public void showExit() {
		System.out.println("종료합니다.");
	}
	
	
	// 출력 클리어하기
	public void clearScreen() {
		try {
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_CONTROL); // macOS는 VK_META
            robot.keyPress(KeyEvent.VK_L);      // 이클립스 설정에 따라 다름
            robot.keyRelease(KeyEvent.VK_L);
            robot.keyRelease(KeyEvent.VK_CONTROL);
        } catch (Exception e) {
            e.printStackTrace();
        }
	}
	
}
