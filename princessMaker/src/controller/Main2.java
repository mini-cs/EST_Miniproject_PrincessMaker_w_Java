package controller;

import java.util.ArrayList;

import DAO.PrinceesMaker_DAO_Ending;
import DAO.PrincessMaker_DAO;
import model.PrincessMaker_VO_Characters;
import model.PrincessMaker_VO_EndingList;
import view.PrincessMaker_View;

public class Main2 {

	public static void main(String[] args) {
		PrincessMaker_DAO dao = new PrincessMaker_DAO();
		PrincessMaker_View view = new PrincessMaker_View();
		PrinceesMaker_DAO_Ending daoE = new PrinceesMaker_DAO_Ending();
		
		
		ArrayList<PrincessMaker_VO_EndingList> lists = daoE.loadAll();
		
		System.out.println("ID\t이름\t아스키아트");
		System.out.println("----------------------------------------------------------------");
		for(PrincessMaker_VO_EndingList vo : lists) {
			System.out.printf("%d\t%s\t%d\t%s\n", vo.getEnding_ID(), vo.getEnd_NAME(), vo.getEnd_ACSIIART());
		}
		System.out.println("-----------------------------------------------------------------");
		
	}
}
