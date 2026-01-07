package view;

import java.util.Scanner;

import DAO.PrincessMaker_DAO_SignUp;
import model.PrincessMaker_VO;

public class PrincessMaker_View {
	protected Scanner sc = new Scanner(System.in);
	
	
	// 시작 메뉴 보여주기
	public int showStartMenu() {
		System.out.println("============================");
		System.out.println("1. 회원가입 / 2. 로그인 / 3. 종료");
		System.out.println("============================");
		
		System.out.print(">> ");
		return sc.nextInt();
	}

	
	// 회원가입 메뉴 보여주기
	public void showSignUp() {
		System.out.println("==================");
		System.out.println("1. 회원가입 / 2. 종료");
		System.out.println("==================");
		
		System.out.print(">> ");
		signUp(sc.nextInt());
	}
	
	// 회원가입 화면
	public void signUp(int select) {
		if (select == 1) {
			PrincessMaker_DAO_SignUp dao = new PrincessMaker_DAO_SignUp();
			System.out.println("회원가입");
			System.out.print("ID : ");
			String userId = sc.next();
			System.out.print("PW : ");
			String userPw = sc.next();
			System.out.print("이름 : ");
			String userName = sc.next();
			
			PrincessMaker_VO vo = new PrincessMaker_VO(userId, userPw, userName);
			dao.insert_signUp(vo);
		}
		else showExit();
	}
	
	// 종료하기
	public void showExit() {
		System.out.println("종료합니다.");
	}
}
