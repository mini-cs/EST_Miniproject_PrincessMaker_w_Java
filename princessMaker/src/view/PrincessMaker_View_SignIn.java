package view;

import DAO.PrincessMaker_DAO_SignIn;
import model.PrincessMaker_VO_Users;

// 로그인 View
public class PrincessMaker_View_SignIn extends PrincessMaker_View{
	
	
	// 로그인 메뉴 보여주기
	public void showSignIn() {
		super.clearScreen();
		System.out.println("=================");
		System.out.println("1. 로그인 / 2. 종료");
		System.out.println("=================");
		
		System.out.print(">> ");
		signIn(sc.nextInt());
	}
	
	public void signIn(int select) {
		super.clearScreen();
		if (select == 1) {
			PrincessMaker_DAO_SignIn dao = new PrincessMaker_DAO_SignIn();
			
			System.out.println("====");
			System.out.println("로그인");
			System.out.println("====");
			System.out.print("ID : ");
			String userId = sc.next();
			System.out.print("PW : ");
			String userPw = sc.next();
			
			PrincessMaker_VO_Users vo = dao.logIn(userId, userPw);
			
			super.clearScreen();
			
			if(vo != null) {
				System.out.println(vo.toString());
				super.loginFlag = true;
			}else { 
				System.out.println("로그인실패");
				super.loginFlag = false;
			}
			
			super.delay_2();
		}
		else super.showExit();
	}


}
