package view;

import DAO.PrincessMaker_DAO_SignIn;
import model.PrincessMaker_Model_Schedule;
import model.PrincessMaker_VO_Users;

// 로그인 View
public class PrincessMaker_View_SignIn extends PrincessMaker_View{
	// 로그인 유저 저장
	private PrincessMaker_VO_Users loginUser;
	
	// 로그인 메뉴 보여주기
	public void showSignIn() {
		super.clearScreen();
		PrincessMaker_DAO_SignIn dao = new PrincessMaker_DAO_SignIn();
		
		System.out.println("====");
		System.out.println("로그인");
		System.out.println("====");
		System.out.print("ID : ");
		String userId = sc.next();
		System.out.print("PW : ");
		String userPw = sc.next();
		
		loginUser = dao.logIn(userId, userPw);
		
		super.clearScreen();
		
		if(loginUser != null) {
			System.out.println("로그인 성공");
			System.out.println(loginUser.toString());
			super.loginFlag = true;
			super.delay_2();
			moveToCharLoginUser();
			moveToSCheduleLoginUser();
		}else { 
			System.out.println("로그인실패");
			super.loginFlag = false;
		}
		
		super.delay_2();
	}

	public void moveToCharLoginUser() {
		PrincessMaker_View_CharMenu view = new PrincessMaker_View_CharMenu();
		view.charLoginUser(loginUser);
	}
	
	public void moveToSCheduleLoginUser() {
		PrincessMaker_Model_Schedule pmms = new PrincessMaker_Model_Schedule();
		pmms.scheduleLoginUser(loginUser);
	}

}
