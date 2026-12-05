
package co.in.rays.prepared;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.List;

import co.in.rays.statements.UserBean;
import co.in.rays.statements.UserModel;

public class TestBus {

	public static void main(String[] args) {

		try {

			// testAdd();
			testSearch();
		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	public static void testAdd() throws Exception {

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		Bus model = new Bus();

		BusBean bean = new BusBean();

		bean.setBusId(2);
		bean.setBusNumber("123");
		bean.setRoute("indore");
		bean.setCapacity(50);
		bean.setDepartureTime(sdf.parse("2003-05-01"));

		model.add(bean);
	}

	public static void testSearch() throws SQLException {

		Bus model = new Bus();

		BusBean bean = new BusBean();
	
		List<BusBean> list = model.search(bean, 1, 1);

		Iterator<BusBean> it = list.iterator();

		while (it.hasNext()) {
			bean = it.next();
			System.out.println(bean.getBusId());
			System.out.println(bean.getBusNumber());
			System.out.println(bean.getRoute());
			System.out.println(bean.getCapacity());
			System.out.println(bean.getDepartureTime());
			
			// it.remove();
		}
	}
}
