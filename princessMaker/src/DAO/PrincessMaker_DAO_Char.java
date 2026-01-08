package DAO;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;

import model.PrincessMaker_VO_Characters;
import model.PrincessMaker_VO_Users;

// DAO - 캐릭터
public class PrincessMaker_DAO_Char extends PrincessMaker_DAO{
	PrincessMaker_VO_Users user = new PrincessMaker_VO_Users();
	
	// SELECT 캐릭터 전체 로드
	public ArrayList<PrincessMaker_VO_Characters> loadAll() {
		ArrayList<PrincessMaker_VO_Characters> result = null;
		// 1. 드라이버 로드 -> 생성자에서 실행
		// 2. 연결
		setConnection();
		// 3. SQL 작성 - SELECT
		String sql = "SELECT USER_ID, CHAR_ID, CHAR_NAME, AGE, STAMINA, IQ, STRESS, CONDITION, MONTH, MONEY, RECENT_DATE FROM CHARACTERS WHERE USER_ID = ? ORDER BY CHAR_ID";
		
		// 실행 
		try {
			psmt = conn.prepareStatement(sql);
			
			// 실제 값 적용
			psmt.setString(1, user.getUserId());
			
			rs = psmt.executeQuery();
			
			while(rs.next()) {
				if (result == null) {
					result = new ArrayList<PrincessMaker_VO_Characters>();
				}
				
				String userId = rs.getString("USER_ID");
				int charId = rs.getInt("CHAR_ID");
				String charName = rs.getString("CHAR_NAME");
				int age = rs.getInt("AGE");
				int stamina = rs.getInt("STAMINA");
				int IQ = rs.getInt("IQ");
				int stress = rs.getInt("STRESS");
				String condition = rs.getString("CONDITION");
				int month = rs.getInt("MONTH");
				int money = rs.getInt("MONEY");
				LocalDateTime recentDate = rs.getObject("RECENT_DATE", LocalDateTime.class);
				result.add(new PrincessMaker_VO_Characters(userId, charId, charName, age, stamina, IQ, stress, condition, month, money, recentDate));
			}
		}catch(SQLException e) {
			result = null;
		}
		
		// 5. 해제
		releaseResource();
		return result;
	}
	
	
	// SELECT 캐릭터 선택 로드
	public PrincessMaker_VO_Characters charLoad(int id) {
		PrincessMaker_VO_Characters result = null;
		// 1. 드라이버 로드 -> 생성자에서 실행
		// 2. 연결
		setConnection();
		// 3. SQL 작성 - SELECT
		String sql = "SELECT USER_ID, CHAR_ID, CHAR_NAME, AGE, STAMINA, IQ, STRESS, CONDITION, MONTH, MONEY, RECENT_DATE FROM CHARACTERS WHERE CHAR_ID = ?";
		
		// 4. 실행 후 처리
		try {
			psmt = conn.prepareStatement(sql);
			
			// 실제 값 적용
			psmt.setInt(1, id);
			
			// 실행
			rs = psmt.executeQuery();
			while(rs.next()) {
				String userId = rs.getString("USER_ID");
				int charId = rs.getInt("CHAR_ID");
				String charName = rs.getString("CHAR_NAME");
				int age = rs.getInt("AGE");
				int stamina = rs.getInt("STAMINA");
				int IQ = rs.getInt("IQ");
				int stress = rs.getInt("STRESS");
				String condition = rs.getString("CONDITION");
				int month = rs.getInt("MONTH");
				int money = rs.getInt("MONEY");
				LocalDateTime recentDate = rs.getObject("RECENT_DATE", LocalDateTime.class);
				result = new PrincessMaker_VO_Characters(userId, charId, charName, age, stamina, IQ, stress, condition, month, money, recentDate);
			}
		}catch(SQLException e) {
			result = null;
		}
		
		// 5. 해제
		releaseResource();
		return result;
	}
	
	
	// INSERT 캐릭터 생성
	public boolean charNew(PrincessMaker_VO_Characters vo) {
		boolean result = false;
		
		// 1. 드라이버 로드 -> 생성자에서 실행
		// 2. 연결
		super.setConnection();
		
		// 3. SQL 작성 - INSERT
		String sql = "INSERT INTO CHARACTERS(USER_ID, CHAR_ID, CHAR_NAME, AGE, STAMINA, IQ, STRESS, CONDITION, MONTH, MONEY, RECENT_DATE) VALUES(?, emp_seq.NEXTVAL, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
		
		// 4. 실행 후 처리
		try {
			// psmt 준비
			psmt = conn.prepareStatement(sql);
			
			// 실제 값 적용
			psmt.setString(1, vo.getUserId());
			psmt.setString(2, vo.getChar_NAME());
			psmt.setInt(3, vo.getAge());
			psmt.setInt(4, vo.getStamina());
			psmt.setInt(5, vo.getIq());
			psmt.setInt(6, vo.getStress());
			psmt.setString(7, vo.getCondition());
			psmt.setInt(8, vo.getMonth());
			psmt.setInt(9, vo.getMoney());
			psmt.setObject(10, vo.getRecent_DATE());
			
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
