package view;

public class View_Status extends PrincessMaker_View{
	public void showStatus(String name, int age, int hp, int iq, int stress, String con, int month, int money) {
		super.clearScreen();
		
		// 게이지 바 계산 (10칸 기준)
        String hpBar = "■".repeat(hp / 10) + "□".repeat(10 - (hp / 10));
//        String iqBar = "■".repeat(iq / 10) + "□".repeat(10 - (iq / 10));
        String stressBar = "■".repeat(stress / 10) + "□".repeat(10 - (stress / 10));
        int monthL = 0;
        if (month > 12 && month <= 24) {
        	monthL = month - 12;
        }else if(month > 25) {
        	monthL = month - 24; 
        }else {
        	monthL = month;
        }

        
     // Text Block과 formatted()를 사용하여 틀에 데이터 주입
        String statusWindow = """
    __________________________________________
   | [ 상태창 ] Name: %-10s (Age: %d) %d월 
			|==========================================|
			| 체력: %s %3d/100 
			| 지능: %3d		  
			| 부담: %s %3d/100 
			|------------------------------------------|
			| ( ^ω^ ) < "%s"
			|------------------------------------------|
			| 자금: %d 		  
			|__________________________________________|
			""".formatted(
			name, age, monthL,
			hpBar, hp,
			iq,
			stressBar, stress,
			con,
			money
			);
			System.out.println(statusWindow);
	}
}
