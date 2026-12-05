package co.in.rays.book;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import co.in.rays.util.JDBCDataSource;

public class Book {
	
	public int add(BookBean bean) throws SQLException {
		
		Connection conn = null;
		
		try {
			
			conn =JDBCDataSource.getConnection();
			
			
			conn.setAutoCommit(false);
			
			PreparedStatement pstmt = conn.prepareStatement("INSERT INTO BOOk VALUES(?, ?, ?, ?, ?)");
			
			pstmt.setInt(1,bean.getBookId());
			pstmt.setString(2,bean.getTitle());
			pstmt.setString(3,bean.getAuthor());
			pstmt.setDouble(4,bean.getPrice());
			pstmt.setBoolean(5,bean.isAvailability());
			
			int i = pstmt.executeUpdate();
			
			conn.commit();
			
			System.out.println("insert data successfully");
			
		}catch(Exception e){
			JDBCDataSource.trnRollBack(conn);
			
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return bean.getBookId();
		
		
	}
	
	public List<BookBean> search(BookBean bean, int pageNo, int pageSize){
		
		Connection conn = null;
		List<BookBean> list = new ArrayList<BookBean>();
		
		StringBuffer sql = new StringBuffer("select * from book where 1=1");
		
		
		if (bean !=  null) {
			if (bean.getBookId() > 0) {
				sql.append(" and id = " + bean.getBookId());
			}
			
		}
		
		if (pageSize > 0) {
			int index = (pageNo - 1) * pageSize;
			sql.append(" limit " + index + "," + pageSize);
		}
		
		System.out.println("sql =====> " + sql.toString());
		
		try {
			
			conn =JDBCDataSource.getConnection();
			
			PreparedStatement pstmt = conn.prepareStatement(sql.toString());
			
			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				bean = new BookBean();
				bean.setBookId(rs.getInt("bookid"));
				bean.setTitle(rs.getString("title"));
				bean.setAuthor(rs.getString("author"));
				bean.setPrice(rs.getDouble("price"));
				bean.setAvailability(rs.getBoolean("availability"));
				list.add(bean);
			}
		} catch (Exception e) {
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return list;
		
		
	}
	
	
	
}