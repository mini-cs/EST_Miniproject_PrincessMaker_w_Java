package DAO;

import java.sql.SQLException;
import java.util.ArrayList;

import model.PrincessMaker_VO_Users;

// DAO - 회원가입
public class PrincessMaker_DAO_SignUp extends PrincessMaker_DAO{
	// INSERT 회원가입
	public boolean insert_signUp(PrincessMaker_VO_Users vo) {
		boolean result = false;
		
		// 1. 드라이버 로드 -> 생성자에서 실행
		// 2. 연결
		super.setConnection();
		
		// 3. SQL 작성 - INSERT
		String sql = "INSERT INTO USERS(USER_ID, USER_PW, USER_NAME) VALUES(?, ?, ?)";
		
		// 4. 실행 후 처리
		try {
			// psmt 준비
			psmt = conn.prepareStatement(sql);
			
			// 실제 값 적용
			psmt.setString(1, vo.getUserId());
			psmt.setString(2, vo.getUserPw());
			psmt.setString(3, vo.getUserName());
			
			// 실행
			int resultSql = psmt.executeUpdate();
			
			if (resultSql > 0) {
				result = true;
			}
		}catch(Exception e) {
			result = false;
		}
		
		// 5. 해제
		super.releaseResource();
		return result;
	}	
}
