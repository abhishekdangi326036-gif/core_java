package com.rays.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.rays.bean.MarksheetBean;
import com.rays.util.JDBCDataSource;

public class MarksheetModel {

	public int nextPk() {

		Connection conn = null;
		int pk = 0;

		try {

			conn = JDBCDataSource.getConnection();

			PreparedStatement pstmt = conn.prepareStatement("select max(id) from marksheet");

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				pk = rs.getInt(1);
			}

		} catch (Exception e) {
			JDBCDataSource.trnRollBack(conn);
			e.printStackTrace();
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return pk + 1;
	}

	public int add(MarksheetBean bean) {

		Connection conn = null;

		MarksheetBean existBean = findByRollNo(bean.getRoll_no());

		if (existBean != null) {
			throw new RuntimeException("rollNo already exist");
		}

		try {

			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("INSERT INTO MARKSHEET VALUES(?, ?, ?, ?, ?, ?)");

			pstmt.setInt(1, nextPk());
			pstmt.setInt(2, bean.getRoll_no());
			pstmt.setString(3, bean.getName());
			pstmt.setInt(4, bean.getPhysics());
			pstmt.setInt(5, bean.getChemistry());
			pstmt.setInt(6, bean.getMaths());

			int i = pstmt.executeUpdate();

			conn.commit();
			System.out.println("record inserted successfully");

		} catch (Exception e) {
			JDBCDataSource.trnRollBack(conn);
			e.printStackTrace();

		} finally {
			JDBCDataSource.closeConnection(conn);

		}

		return bean.getId();

	}

	public void delete(int id) {

		Connection conn = null;

		try {

			conn = JDBCDataSource.getConnection();

			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("DELETE FROM MARKSHEET WHERE ID = ?");

			pstmt.setInt(1, id);

			int i = pstmt.executeUpdate();

			conn.commit();
			System.out.println("marksheet deleted successfully");

		} catch (Exception e) {
			JDBCDataSource.trnRollBack(conn);
			e.printStackTrace();
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
	}

	public int update(MarksheetBean bean) {

		Connection conn = null;

		MarksheetBean existBean = findByRollNo(bean.getRoll_no());

		if (existBean != null) {
			throw new RuntimeException("rollNo already exist");
		}

		try {

			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement(
					"UPDATE MARKSHEET SET roll_no = ?, NAME = ?, PHYSICS = ?, CHEMISTRY = ?, MATHS = ?");

			pstmt.setInt(1, nextPk());
			pstmt.setInt(2, bean.getRoll_no());
			pstmt.setString(3, bean.getName());
			pstmt.setInt(4, bean.getPhysics());
			pstmt.setInt(5, bean.getChemistry());
			pstmt.setInt(6, bean.getMaths());

			int i = pstmt.executeUpdate();

			conn.commit();
			System.out.println("record updated successfully");

		} catch (Exception e) {
			JDBCDataSource.trnRollBack(conn);
			e.printStackTrace();

		} finally {
			JDBCDataSource.closeConnection(conn);

		}

		return bean.getId();

	}

	public MarksheetBean findByPk(int id) {

		Connection conn = null;
		MarksheetBean bean = null;

		try {

			conn = JDBCDataSource.getConnection();

			PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM MARKSHEET WHERE ID = ?");

			pstmt.setInt(1, id);

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				bean = new MarksheetBean();
				bean.setId(rs.getInt("id"));
				bean.setRoll_no(rs.getInt("roll_no"));
				bean.setName(rs.getString("name"));
				bean.setPhysics(rs.getInt("physics"));
				bean.setChemistry(rs.getInt("chemistry"));
				bean.setMaths(rs.getInt("maths"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCDataSource.closeConnection(conn);
		}

		return bean;

	}

	public MarksheetBean findByRollNo(int rollNo) {

		Connection conn = null;
		MarksheetBean bean = null;

		try {

			conn = JDBCDataSource.getConnection();

			PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM MARKSHEET WHERE roll_no = ?");

			pstmt.setInt(1, rollNo);

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				bean = new MarksheetBean();
				bean.setId(rs.getInt("id"));
				bean.setRoll_no(rs.getInt("roll_no"));
				bean.setName(rs.getString("Name"));
				bean.setPhysics(rs.getInt("physics"));
				bean.setChemistry(rs.getInt("chemistry"));
				bean.setMaths(rs.getInt("maths"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCDataSource.closeConnection(conn);
		}

		return bean;

	}

	public List<MarksheetBean> search(MarksheetBean bean, int pageNo, int pageSize) throws SQLException {

		Connection conn = null;
		List<MarksheetBean> list = new ArrayList<MarksheetBean>();

		StringBuffer sql = new StringBuffer("select * from marksheet where 1=1");

		if (bean != null) {
			if (bean.getId() > 0) {
				sql.append(" and id = " + bean.getId());
			}
			if (bean.getName() != null && bean.getName().length() > 0) {
				sql.append(" and name like '" + bean.getName() + "%'");
			}
			if (bean.getRoll_no() > 0) {
				sql.append(" and rollNo like '" + bean.getRoll_no());
			}

		}

		if (pageSize > 0) {
			int index = (pageNo - 1) * pageSize;
			sql.append(" limit " + index + ", " + pageSize);
		}

		System.out.println("sql ======> " + sql.toString());

		try {

			conn = JDBCDataSource.getConnection();

			PreparedStatement pstmt = conn.prepareStatement(sql.toString());

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {

				bean = new MarksheetBean();
				bean.setId(rs.getInt("id"));
				bean.setRoll_no(rs.getInt("roll_no"));
				bean.setName(rs.getString("Name"));
				bean.setPhysics(rs.getInt("physics"));
				bean.setChemistry(rs.getInt("chemistry"));
				bean.setMaths(rs.getInt("maths"));
				list.add(bean);

			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return list;
	}

}
