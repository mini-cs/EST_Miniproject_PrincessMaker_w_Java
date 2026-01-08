package DAO;

import java.sql.SQLException;
import java.util.ArrayList;

import model.PrincessMaker_VO_EndingList;

public class PrinceesMaker_DAO_Ending extends PrincessMaker_DAO{
	// SELECT 캐릭터 전체 로드
	public ArrayList<PrincessMaker_VO_EndingList> loadAll() {
		ArrayList<PrincessMaker_VO_EndingList> result = null;
		// 1. 드라이버 로드 -> 생성자에서 실행
		// 2. 연결
		setConnection();
		// 3. SQL 작성 - SELECT
		String sql = "SELECT ENDING_ID, END_NAME, END_ASCIIART FROM ENDINGLIST";
		
		// 실행 
		try {
			psmt = conn.prepareStatement(sql);
			
			// 실제 값 적용
			rs = psmt.executeQuery();
			
			while(rs.next()) {
				if (result == null) {
					result = new ArrayList<PrincessMaker_VO_EndingList>();
				}
				
				int endingId = rs.getInt("ENDING_ID");
				String endName = rs.getString("ENDING_NAME");
				String asciiArt = rs.getString("art_content");
				result.add(new PrincessMaker_VO_EndingList(endingId, endName, asciiArt));
			}
		}catch(SQLException e) {
			result = null;
		}
		
		// 5. 해제
		releaseResource();
		return result;
	}
}
