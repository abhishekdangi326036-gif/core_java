package co.in.rays.plantcare;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.List;

import co.in.rays.prepared.Bus;
import co.in.rays.prepared.BusBean;

public class TestplantCare {

	public static void main(String[] args) {

		try {

			//testadd();
			testSearch();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	public static void testadd()  {
		PlantCare care = new PlantCare();
		PlantCareBean bean = new PlantCareBean();
		
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yy");
		
		bean.setId(1);
		bean.setPlantName("Rose");
		bean.setPlantType("Plant");
		bean.setWateringInterval(6);
		bean.setSunlightRequirement("2%");
		
		
		
		care.add(bean);
	}
	public static void testSearch() throws SQLException {

		PlantCare care = new PlantCare();
		PlantCareBean bean = new PlantCareBean();
		
	
		List<PlantCareBean> list = care.search(bean, 1, 1);

		Iterator<PlantCareBean> it = list.iterator();

		while (it.hasNext()) {
			bean = it.next();
			System.out.println(bean.getId());
			System.out.println(bean.getPlantName());
			System.out.println(bean.getPlantType());
			System.out.println(bean.getWateringInterval());
			System.out.println(bean.getSunlightRequirement());
			
			
			// it.remove();
		}
	}
	}
