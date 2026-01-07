package DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.PrincessMaker_VO_Users;

public class PrincessMaker_DAO {
	// JDBC
	// 드라이버 로드 -> 연결 -> SQL 작성 -> 실행 후 처리 -> 해제
	
	// JDBC 필요 변수 3개
	Connection conn = null;
	PreparedStatement psmt = null;
	ResultSet rs = null;
	
	// 생성자 - 객체 생성시 (new) 단 한 번 실행
	public PrincessMaker_DAO() {
		// 1. 객체 생성시 단 한번 실행
		try {
			// 1. 드라이버 로드
			Class.forName("oracle.jdbc.driver.OracleDriver");
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	// 연결
	protected void setConnection() {
		// 2. 연결
		String url = "jdbc:oracle:thin:@//estcamp.site:11521/FREEPDB1";
		String id = "***REMOVED***";
		String pw = "***REMOVED***";
		
		try {
			conn = DriverManager.getConnection(url, id, pw);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	// 해제
	protected void releaseResource() {
		// 5. 해제
		try {
			if(rs != null) rs.close();
			if(psmt != null) psmt.close();
			if(conn != null) conn.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
		
}
