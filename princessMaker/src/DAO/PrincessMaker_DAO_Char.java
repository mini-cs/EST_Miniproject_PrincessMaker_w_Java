package DAO;

import java.sql.SQLException;

import model.PrincessMaker_VO_Characters;
import model.PrincessMaker_VO_Users;

// DAO - 캐릭터
public class PrincessMaker_DAO_Char extends PrincessMaker_DAO{
	PrincessMaker_VO_Users user = new PrincessMaker_VO_Users();
	
	// SELECT 캐릭터 로드
	public PrincessMaker_VO_Characters charLoad() {
		PrincessMaker_VO_Characters result = null;
		// 1. 드라이버 로드 -> 생성자에서 실행
		// 2. 연결
		setConnection();
		// 3. SQL 작성 - SELECT
		String sql = "SELECT CHAR_ID, CHAR_NAME, AGE, STAMINA, IQ, STRESS, CONDITION, MONTH, MONEY, RECENT_DATE FROM CHARACTERS WHERE USER_ID = ?";
		
		// 4. 실행 후 처리
		try {
			psmt = conn.prepareStatement(sql);
			
			// 실제 값 적용
			psmt.setString(1, user.getUserId());
			
			// 실행
			rs = psmt.executeQuery();
			while(rs.next()) {
				String userId = rs.getString(1);
				String userPw = rs.getString(2);
				String userName = rs.getString("USER_NAME");
				result = new PrincessMaker_VO_Characters(userId, userPw, userName);
			}
		}catch(SQLException e) {
			result = null;
		}
		
		// 5. 해제
		releaseResource();
		return result;
	}
}
