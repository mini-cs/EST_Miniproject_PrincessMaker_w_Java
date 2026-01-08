package controller;

import DAO.PrinceesMaker_DAO_Ending;
import DAO.PrincessMaker_DAO;
import view.PrincessMaker_View;

public class Main2 {

	public static void main(String[] args) {
		PrincessMaker_DAO dao = new PrincessMaker_DAO();
		PrincessMaker_View view = new PrincessMaker_View();
		PrinceesMaker_DAO_Ending daoE = new PrinceesMaker_DAO_Ending();
		
		daoE.loadAll();
	}

}
