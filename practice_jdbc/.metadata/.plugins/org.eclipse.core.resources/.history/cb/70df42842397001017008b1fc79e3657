package Prac.Dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.stereotype.Repository;

import Prac.DB.DBConnectionInfo;
import Prac.Dto.PracDto;

@Repository
public class PracDao {
	DBConnectionInfo dbInfo;

	public PracDao(DBConnectionInfo dbInfo) {
		this.dbInfo = dbInfo;
	}
	
	public Connection getConnection() throws SQLException {
		
		return DriverManager.getConnection(dbInfo.getUrl(),dbInfo.getuId(),dbInfo.getuPw());
		
	}
	
	public void Insert(PracDto pracDto) {
		Connection conn;
		PreparedStatement pstmt;
		String sql = "Insert Into user (username,password,email) Values (?,?,?)";
		try {
			conn=getConnection();
			pstmt=conn.prepareStatement(sql);
			pstmt.setString(1, pracDto.getUsername());
			pstmt.setString(2, pracDto.getPassword());
			pstmt.setString(3, pracDto.getEmail());
			pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public PracDto Select(PracDto pracDto) {
		Connection conn;
		PreparedStatement pstmt;
		ResultSet rs;
		String sql="Select * from user where username=?";
		try {
			conn=getConnection();
			pstmt=conn.prepareStatement(sql);
			pstmt.setString(1, pracDto.getUsername());
			rs = pstmt.executeQuery();
			if(rs.next()) {
				PracDto ps = new PracDto();
				ps.setId(rs.getInt("id"));
				ps.setUsername(rs.getString("username"));
				ps.setPassword(rs.getString("password"));
				ps.setEmail(rs.getString("email"));
				return ps;
			}else {
				return null;
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return null;
		
	}
	
	public void Delete(PracDto pracDto) {
		Connection conn;
		PreparedStatement pstmt;
		String sql ="Delete from user where id = ?";
		try {
			conn=getConnection();
			pstmt=conn.prepareStatement(sql);
			pstmt.setInt(1, pracDto.getId());
			pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public void Update(PracDto pracDto) {
		Connection conn;
		PreparedStatement pstmt;
		String sql="Update user set username=?, password=?, email=? where id=?";
		try {
			conn=getConnection();
			pstmt=conn.prepareStatement(sql);
			pstmt.setString(1,pracDto.getUsername());
			pstmt.setString(2, pracDto.getPassword());
			pstmt.setString(3, pracDto.getEmail());
			pstmt.setInt(4, pracDto.getId());
			pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	

}
