package DAO;

import java.sql.SQLException;

import model.PrincessMaker_VO_Users;

// DAO - 로그인
public class PrincessMaker_DAO_SignIn extends PrincessMaker_DAO{
	// SELECT 회원조회
	public PrincessMaker_VO_Users logIn(String id, String pw) {
		PrincessMaker_VO_Users result = null;
		// 1. 드라이버 로드 -> 생성자에서 실행
		// 2. 연결
		setConnection();
		// 3. SQL 작성 - SELECT
		String sql = "SELECT USER_ID, USER_PW, USER_PW, USER_NAME FROM USERS WHERE USER_ID = ? AND USER_PW = ?";
		
		// 4. 실행 후 처리
		try {
			psmt = conn.prepareStatement(sql);
			
			// 실제 값 적용
			psmt.setString(1, id);
			psmt.setString(2, pw);
			
			// 실행
			rs = psmt.executeQuery();
			while(rs.next()) {
				String userId = rs.getString(1);
				String userPw = rs.getString(2);
				String userName = rs.getString("USER_NAME");
				result = new PrincessMaker_VO_Users(userId, userPw, userName);
				result.setUserId(userId);
			}
		}catch(SQLException e) {
			result = null;
		}
		
		// 5. 해제
		releaseResource();
		return result;
	}
}
