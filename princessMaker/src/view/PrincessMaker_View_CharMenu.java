package view;

import java.util.ArrayList;
import java.util.Scanner;

import DAO.PrincessMaker_DAO_Char;
import model.PrincessMaker_VO_Characters;
import model.PrincessMaker_VO_Users;

public class PrincessMaker_View_CharMenu extends PrincessMaker_View {
	Scanner sc = new Scanner(System.in);
	
	PrincessMaker_DAO_Char dao = new PrincessMaker_DAO_Char();
	PrincessMaker_VO_Users user = new PrincessMaker_VO_Users();
	
	// 캐릭터 전체 로드
	public void showCharLoad() {
		clearScreen();
		ArrayList<PrincessMaker_VO_Characters> lists = dao.loadAll();
		
		if (lists == null) {
			System.out.println("캐릭터가 없습니다");
			creatChar();
		}
		
		System.out.println("ID\t이름\t나이\t월\t저장일시");
		System.out.println("----------------------------------------------------------------");
		for(PrincessMaker_VO_Characters vo : lists) {
			System.out.printf("%d\t%d\t%s\t%s\t%s\n", vo.getChar_ID(), vo.getChar_NAME(), vo.getAge(), vo.getMonth(), vo.getRecent_DATE());
		}
		System.out.println("-----------------------------------------------------------------");
		
		loadChar();
	}

	// 캐릭터 불러오기
	public void loadChar() {
		System.out.print("불러올 ID를 입력해주세요 >> ");
		int id = sc.nextInt();
		
		
		if(dao.charLoad(id) != null) {
			System.out.println("캐릭터 로드 성공");
			super.loadFlag = true;
			PrincessMaker_VO_Characters vo = dao.charLoad(id);
			return;
		}else {
			System.out.println("캐릭터 로드 실패");
			super.loadFlag = false;
			super.delay_2();
		}
		
		showCharLoad();
	}
	
	// 캐릭터 새로생성
	public void creatChar() {
		super.clearScreen();

		System.out.println("========");
		System.out.println("캐릭터 생성");
		System.out.println("========");
		System.out.print("이름 : ");
		String charName = sc.next();

		String userId = user.getUserId();
		
		PrincessMaker_VO_Characters vo = new PrincessMaker_VO_Characters(userId, charName);
		
		dao.charNew(vo);
		
		System.out.println("캐릭터 생성중");
				
		super.delay_2();
		
		super.clearScreen();
	}
}
