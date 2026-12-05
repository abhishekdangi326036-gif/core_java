package co.in.rays.plantcare;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import co.in.rays.book.BookBean;
import co.in.rays.util.JDBCDataSource;

public class PlantCare {
	
	public int add(PlantCareBean bean) {
		
		Connection conn = null;
		
		
		try {
			conn = JDBCDataSource.getConnection();
			
			conn.setAutoCommit(false);
			
			PreparedStatement pstmt = conn.prepareStatement("INSERT INTO PLANTCARE VALUES(?,?,?,?,?)");
			
			pstmt.setInt(1,bean.getId());
			pstmt.setString(2,bean.getPlantName());
			pstmt.setString(3,bean.getPlantType());
			pstmt.setInt(4,bean.getWateringInterval());
			pstmt.setString(5,bean.getSunlightRequirement());
			
			
			int i = pstmt.executeUpdate();
			
			conn.commit();
			System.out.println("record inserted successfully");
		}catch(Exception e){
			JDBCDataSource.trnRollBack(conn);
			
			
		}finally {
			JDBCDataSource.closeConnection(conn);
		}
		return bean.getId();
	}
	
public List<PlantCareBean> search(PlantCareBean bean, int pageNo, int pageSize){
		
		Connection conn = null;
		List<PlantCareBean> list = new ArrayList<PlantCareBean>();
		
		StringBuffer sql = new StringBuffer("select * from plantcare where 1=1");
		
		if (bean !=  null) {
			if (bean.getId() > 0) {
				sql.append(" and id = " + bean.getId());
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
				bean = new PlantCareBean();
				bean.setId(rs.getInt("id"));
				bean.setPlantName(rs.getString("plantName"));
				bean.setPlantType(rs.getString("palntType"));
				bean.setWateringInterval(rs.getInt("wateringInterval"));
				bean.setSunlightRequirement(rs.getString("sunlightRequirement"));
			
				
				list.add(bean);
			}
		} catch (Exception e) {
			
		} finally {
			
		}
		return list;
}}
