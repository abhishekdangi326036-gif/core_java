package co.in.rays.prepared;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Library {
	
	public int add(LibraryBean bean) throws Exception {
		
		Connection conn = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			conn = (Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/indore", "root", "root");

			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("INSERT INTO library VALUES(?,?,?,?,?)");
			
			pstmt.setInt(1, bean.getBookId());
			pstmt.setString(2, bean.getTital());
			pstmt.setString(3, bean.getAuthor());
			pstmt.setDouble(4, bean.getPrice());
			pstmt.setBoolean(5, bean.isAvailability());

			int i = pstmt.executeUpdate();

			conn.commit();
			System.out.println("Record inserted successfully");

		} catch (Exception e) {

			conn.rollback();
			e.printStackTrace();
		} finally {

			conn.close();
		}
		return bean.getBookId();

	}
	
public void delete(int id) throws Exception {

	Connection conn = null;

	try {

		Class.forName("com.mysql.cj.jdbc.Driver");

		conn = (Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/indore", "root", "root");

		conn.setAutoCommit(false);

		PreparedStatement pstmt = conn.prepareStatement("delete from library where bookid = ? ");

		pstmt.setInt(1, id);

		int i = pstmt.executeUpdate();

		conn.commit();
		System.out.println("Record deleted successfully");
	} catch (Exception e) {

		conn.rollback();
		e.printStackTrace();
	} finally {

		conn.close();

	}
}

public void update(LibraryBean bean) throws Exception {

	Connection conn = null;

	try {

		Class.forName("com.mysql.cj.jdbc.Driver");

		conn = (Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/library", "root", "root");

		conn.setAutoCommit(false);

		PreparedStatement pstmt = conn.prepareStatement(
				"UPDATE library SET  bookNo = ?, tital = ?, author = ?, price =?, availability=? ");

		pstmt.setInt(1, bean.getBookId());
		pstmt.setString(2, bean.getTital());
		pstmt.setString(3, bean.getAuthor());
		pstmt.setDouble(4, bean.getPrice());
		pstmt.setBoolean(5, bean.isAvailability());

		int i = pstmt.executeUpdate();

		conn.commit();
		System.out.println("Record update successfully");
	} catch (Exception e) {

		conn.rollback();
		e.printStackTrace();
	} finally {

		conn.close();
	}

}

}

		
