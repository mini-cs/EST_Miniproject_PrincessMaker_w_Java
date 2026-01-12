package DAO;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

import model.PrincessMaker_VO_Characters;
import model.PrincessMaker_VO_Ending;
import model.PrincessMaker_VO_EndingList;

public class PrinceesMaker_DAO_Ending extends PrincessMaker_DAO{
	// SELECT 엔딩 전체 로드
	public ArrayList<PrincessMaker_VO_EndingList> loadAll() {
		ArrayList<PrincessMaker_VO_EndingList> result = null;
		// 1. 드라이버 로드 -> 생성자에서 실행
		// 2. 연결
		setConnection();
		// 3. SQL 작성 - SELECT
		String sql = "SELECT ENDING_ID, END_NAME, END_ASCIIART FROM END";
		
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
				String endName = rs.getString("END_NAME");
				String asciiArt = rs.getString("END_ASCIIART");
				result.add(new PrincessMaker_VO_EndingList(endingId, endName, asciiArt));
			}
		}catch(SQLException e) {
			e.printStackTrace();
			result = null;
		}
		
		// 5. 해제
		releaseResource();
		return result;
	}
	
	// SELECT 엔딩 선택 로드
	public PrincessMaker_VO_EndingList endLoad(int id) {
		PrincessMaker_VO_EndingList result = null;
		// 1. 드라이버 로드 -> 생성자에서 실행
		// 2. 연결
		setConnection();
		// 3. SQL 작성 - SELECT
		String sql = "SELECT END_ASCIIART FROM END WHERE ENDING_ID = ?";
		
		// 4. 실행 후 처리
		try {
			psmt = conn.prepareStatement(sql);
			
			// 실제 값 적용
			psmt.setInt(1, id);
			
			// 실행
			rs = psmt.executeQuery();
			while(rs.next()) {
				String asciiArt = rs.getString("END_ASCIIART");
				result = new PrincessMaker_VO_EndingList(asciiArt);
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
		// 5. 해제
		releaseResource();
		return result;
	}
	
	
	// INSERT 엔딩 클리어 기록 넣기
	public boolean insertEndLog(String user, int id) {
		boolean result = false;
		
		// 1. 드라이버 로드 -> 생성자에서 실행
		// 2. 연결
		setConnection();
		
		// 3. SQL 작성 - INSERT
		String sql = "INSERT INTO ENDING(USER_ID, ENDING_ID, END_NO) VALUES(?, ?, END_NO_SEQ.NEXTVAL)";
		
		// 4. 실행 후 처리
		try {
			// psmt 준비
			psmt = conn.prepareStatement(sql);

			// 실제 값 적용
			psmt.setString(1, user);
			psmt.setInt(2, id);
			
			// 실행
			int resultSql = psmt.executeUpdate();
			
			if (resultSql > 0) {
				result = true;
			}
		}catch(Exception e) {
			System.out.println(user);
			System.out.println(id);
			e.printStackTrace();
		}
		
		// 5. 해제
		releaseResource();
		
		return result;
	}
	
	
	// INSERT 엔딩 넣기
	public boolean insertEnding() {
		boolean result = false;
		
		// 1. 드라이버 로드 -> 생성자에서 실행
		// 2. 연결
		setConnection();
		
		// 3. SQL 작성 - INSERT
		String sql = "INSERT INTO END(ENDING_ID, END_NAME, END_ASCIIART) VALUES(ENDING_ID_SEQ.NEXTVAL, ?, ?)";
		
		// 4. 실행 후 처리
		try {
			// psmt 준비
			psmt = conn.prepareStatement(sql);
			
			Scanner sc = new Scanner(System.in);
			System.out.print("엔딩 이름 >> ");
			String name = sc.next();
			System.out.println("아스키아트");
			System.out.println("=======");
			String acsiiARt = sc.next();
			
			// 실제 값 적용
			psmt.setString(1, name);
			psmt.setString(2, acsiiARt);
			
			// 실행
			int resultSql = psmt.executeUpdate();
			
			if (resultSql > 0) {
				result = true;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		// 5. 해제
		releaseResource();
		
		return result;
	}
}
