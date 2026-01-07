package controller;

import java.util.Scanner;

import DAO.PrincessMaker_DAO;
import view.PrincessMaker_View;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		PrincessMaker_DAO dao = new PrincessMaker_DAO();
		PrincessMaker_View view = new PrincessMaker_View();
		
		// 1. 로그인
		// 메뉴 띄우기
		while(true) {
			int choice = view.showStartMenu();
			
			switch(choice) {
			case 1:
				// 회원가입
				view.showSignUp();
				
				break;
			case 2:
				
				break;
			default:
				view.showExit();
				System.exit(0);
				break;
				
			}

		}
	
	}
	
}
