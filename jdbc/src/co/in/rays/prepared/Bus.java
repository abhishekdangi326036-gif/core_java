
package co.in.rays.prepared;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import co.in.rays.statements.UserBean;

public class Bus {

    public int add(BusBean bean) throws SQLException {

        Connection conn = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/indore", "root", "root");

            conn.setAutoCommit(false);

            PreparedStatement pstmt = conn.prepareStatement(
                "INSERT INTO BUS VALUES(?, ?, ?, ?, ?)");

            pstmt.setInt(1, bean.getBusId());
            pstmt.setString(2, bean.getBusNumber());
            pstmt.setString(3, bean.getRoute());
            pstmt.setInt(4, bean.getCapacity());
            pstmt.setDate(5, new java.sql.Date(
                bean.getDepartureTime().getTime()));

            int i = pstmt.executeUpdate();

            conn.commit();

            System.out.println("Record inserted successfully");

            pstmt.close();

        } catch (Exception e) {

            if (conn != null) {
                conn.rollback();
            }

            e.printStackTrace();

        } finally {

            if (conn != null) {
                conn.close();
            }
        }

        return bean.getBusId();
    }
    
    public List<BusBean> search(BusBean bean, int pageNo, int pageSize) throws SQLException {

		Connection conn = null;
		List<BusBean> list = new ArrayList<BusBean>();

		StringBuffer sql = new StringBuffer("select * from bus where 1=1");

		if (bean != null) {
			if (bean.getBusId() > 0) {
				sql.append(" and id = " + bean.getBusId());
			}
			

		}

		if (pageSize > 0) {
			int index = (pageNo - 1) * pageSize;
			sql.append(" limit " + index + ", " + pageSize);
		}

		System.out.println("sql ======> " + sql.toString());
     
		
		

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/indore", "root", "root");

			PreparedStatement pstmt = conn.prepareStatement(sql.toString());

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {

				bean = new BusBean();
				bean.setBusId(rs.getInt("BusId"));
				bean.setBusNumber(rs.getString("BusNumber"));
				bean.setRoute(rs.getString("Route"));
				bean.setCapacity(rs.getInt("Capacity"));
				bean.setDepartureTime(rs.getDate("DepartureTime"));
				list.add(bean);

			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			conn.close();
		}
		return list;
	}

}

