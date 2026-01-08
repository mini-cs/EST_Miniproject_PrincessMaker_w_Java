package view;

import java.util.ArrayList;

import DAO.PrinceesMaker_DAO_Ending;
import model.PrincessMaker_VO_EndingList;

public class View_Ending extends PrincessMaker_View{
	PrinceesMaker_DAO_Ending dao = new PrinceesMaker_DAO_Ending();
	
	// 엔딩 리스트 보여주기
	public PrincessMaker_VO_EndingList showEndingList() {
		PrincessMaker_VO_EndingList result = null;
		while (true) {
			clearScreen();
			ArrayList<PrincessMaker_VO_EndingList> lists = dao.loadAll();

			if (lists == null) {
				System.out.println("수집한 엔딩이 없습니다");
			}

			System.out.println("ID\t이름\t나이\t월\t저장일시");
			System.out.println("----------------------------------------------------------------");
			for (PrincessMaker_VO_EndingList vo : lists) {
				System.out.printf("%s\t%s\t\n", vo.getEnd_NAME(), vo.getEnd_ACSIIART());
			}
			System.out.println("-----------------------------------------------------------------");
		}
	}
}
