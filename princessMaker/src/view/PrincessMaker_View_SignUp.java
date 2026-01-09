package view;

import DAO.PrincessMaker_DAO_SignUp;
import model.PrincessMaker_VO_Users;

// 회원가입 View
public class PrincessMaker_View_SignUp extends PrincessMaker_View {
	
	// 회원가입 화면
	public void showSignUp() {
		super.clearScreen();
		
		PrincessMaker_DAO_SignUp dao = new PrincessMaker_DAO_SignUp();
		System.out.println("======");
		System.out.println("회원가입");
		System.out.println("======");
		System.out.print("ID : ");
		String userId = sc.next();
		System.out.print("PW : ");
		String userPw = sc.next();
		System.out.print("이름 : ");
		String userName = sc.next();
		
		PrincessMaker_VO_Users user = new PrincessMaker_VO_Users(userId, userPw, userName);
		boolean result = dao.insert_signUp(user);
		
		super.clearScreen();
		System.out.println("회원가입 진행중");
		super.delay_2();
		super.clearScreen();
		
		System.out.println(result == true ? "회원가입 성공" : "회원가입 실패");
		
		super.delay_2();

	}
}
