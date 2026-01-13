package view;

import java.util.ArrayList;
import java.util.Scanner;

import DAO.PrincessMaker_DAO_Char;
import model.PrincessMaker_VO_Characters;
import model.PrincessMaker_VO_Users;

public class PrincessMaker_View_CharMenu extends PrincessMaker_View {
	Scanner sc = new Scanner(System.in);

	PrincessMaker_DAO_Char dao = new PrincessMaker_DAO_Char();

	// 로그인 아이디 가져오기
	public void charLoginUser(PrincessMaker_VO_Users user) {
		super.loginUser = user.getUserId();
	}

	// 캐릭터 전체 로드
	public PrincessMaker_VO_Characters showCharLoad() {
		PrincessMaker_VO_Characters result = null;
		while (true) {
			clearScreen();
			ArrayList<PrincessMaker_VO_Characters> lists = dao.loadAll(loginUser);

			if (lists == null) {
				System.out.println("캐릭터가 없습니다");
				return createChar();
			}

			System.out.println("ID\t이름\t나이\t월\t저장일시");
			System.out.println("----------------------------------------------------------------");
			for (PrincessMaker_VO_Characters vo : lists) {
				System.out.printf("%d\t%s\t%d\t%d\t%tF %tr\n", vo.getChar_ID(), vo.getChar_NAME(), vo.getAge(),
						vo.getMonth(), vo.getRecent_DATE(), vo.getRecent_DATE());
			}
			System.out.println("-----------------------------------------------------------------");
			result = loadChar();
			if (result != null) {
				break;
			}
		}
		return result;
	}

	// 캐릭터 불러오기
	public PrincessMaker_VO_Characters loadChar() {
		System.out.print("불러올 ID를 입력해주세요 >> ");
		int id = sc.nextInt();

		if (dao.charLoad(id, loginUser) != null) {
			System.out.println("캐릭터 로드 성공");
			super.loadFlag = true;
			super.delay_2();
			PrincessMaker_VO_Characters vo = dao.charLoad(id, loginUser);
			return vo;
		} else {
			System.out.println("캐릭터 로드 실패");
			super.loadFlag = false;
			super.delay_2();
			return null;
		}

		// showCharLoad();
	}

	// 캐릭터 새로생성
	public PrincessMaker_VO_Characters createChar() {
		super.clearScreen();

		System.out.println("========");
		System.out.println("캐릭터 생성");
		System.out.println("========");
		System.out.print("이름 : ");
		String charName = sc.next();

		PrincessMaker_VO_Characters vo = new PrincessMaker_VO_Characters(loginUser, charName);
		boolean result = dao.charNew(vo);

		super.clearScreen();

		System.out.println(result == true ? "캐릭터 생성중" : "캐릭터 생성 실패");
		if (result == true) {
			super.loadFlag = true;
		}else {
			super.loadFlag = false;
		}
		
		super.delay_2();

		super.clearScreen();
		return vo;
	}
}
