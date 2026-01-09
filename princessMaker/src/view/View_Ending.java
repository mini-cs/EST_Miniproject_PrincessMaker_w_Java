package view;

import java.util.ArrayList;
import java.util.Scanner;

import DAO.PrinceesMaker_DAO_Ending;
import model.PrincessMaker_VO_EndingList;

public class View_Ending extends PrincessMaker_View{
	PrinceesMaker_DAO_Ending dao = new PrinceesMaker_DAO_Ending();
	Scanner sc = new Scanner(System.in);
	
	public void showEndMenu() {
		clearScreen();
		System.out.println("===============================");
		System.out.println("1. 엔딩목록 / 2. 엔딩추가 /  3. 종료");
		System.out.println("===============================");
		
		System.out.print(">> ");
		int choice = sc.nextInt();
		
		if(choice == 1) {
			showEndingList();
		}else if(choice == 2) {
			insertEndingList();
		}else {
			return;
		}
		
	}
	
	// 엔딩 리스트 보여주기
	public void showEndingList() {
		clearScreen();
		ArrayList<PrincessMaker_VO_EndingList> lists = dao.loadAll();

		if (lists == null) {
			System.out.println("수집한 엔딩이 없습니다");
			return;
		}

		System.out.println("이름");
		System.out.println("----------------------------------------------------------------");
		for (PrincessMaker_VO_EndingList vo : lists) {
			System.out.printf("%s\t%s\t\n", vo.getEnd_NAME(), vo.getEnd_ACSIIART());
		}
		System.out.println("-----------------------------------------------------------------");
		
		showEndMenu();
	}
	
	
	// 엔딩 출력 및 엔딩 로그 저장
	public void showEnding(int end_id, String user, int char_id) {
		System.out.println(dao.endLoad(end_id));
		
		dao.insertEndLog(user, char_id);
		
		super.delay_2();
	}
	
	// 엔딩 추가하기
	public void insertEndingList() {
		super.clearScreen();
		PrinceesMaker_DAO_Ending dao = new PrinceesMaker_DAO_Ending();
		System.out.println("======");
		System.out.println("엔딩추가");
		System.out.println("======");
		
		boolean result = dao.insertEnding();
		
		super.clearScreen();
		
		
		System.out.println(result == true ? "엔딩추가 성공" : "엔딩추가 실패");
		
		super.delay_2();
	}
}
