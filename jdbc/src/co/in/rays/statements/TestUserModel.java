package co.in.rays.statements;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.List;

public class TestUserModel {

	public static void main(String[] args) {

		try {
			// testAdd();
//			testDelete();
//			testUpdate();
			// testFindByPk();
			// testFindByLogin();
			testSearch();

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public static void testAdd() throws Exception {

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		UserModel model = new UserModel();
		UserBean bean = new UserBean();

		bean.setId(2);
		bean.setFirstName("Mintu");
		bean.setLastName("kumar");
		bean.setLogin("Mintu@gmail.com");
		bean.setPassword("pass124");
		bean.setDob(sdf.parse("2003-05-01"));

		model.add(bean);

	}

	public static void testDelete() throws Exception {

		UserModel model = new UserModel();

		model.delete(8);

	}

	public static void testUpdate() throws Exception {

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		UserModel model = new UserModel();
		UserBean bean = new UserBean();

		bean.setId(9);
		bean.setFirstName("Chintu");
		bean.setLastName("Chokshe");
		bean.setLogin("chintu@gmail.com");
		bean.setPassword("pass123");
		bean.setDob(sdf.parse("2003-01-01"));

		model.update(bean);

	}

	public static void testFindByPk() throws SQLException {

		UserModel model = new UserModel();
		UserBean bean = new UserBean();

		bean = model.findByPk(1);

		if (bean != null) {
			System.out.println(bean.getId());
			System.out.println(bean.getFirstName());
			System.out.println(bean.getLastName());
			System.out.println(bean.getLogin());
			System.out.println(bean.getPassword());
			System.out.println(bean.getDob());
		} else {
			System.out.println("user not found");
		}

	}

	public static void testFindByLogin() throws Exception {

		UserModel model = new UserModel();

		UserBean bean = model.findByLogin("aakshat@gmail.com");

		if (bean != null) {
			System.out.print(bean.getId());
			System.out.print("\t" + bean.getFirstName());
			System.out.print("\t" + bean.getLastName());
			System.out.print("\t" + bean.getLogin());
			System.out.print("\t" + bean.getPassword());
			System.out.print("\t" + bean.getDob());

		} else {
			System.out.println("Login Id does not exist");
		}
	}
	
	public static void testSearch() throws SQLException {
		
		UserModel model = new UserModel();
		UserBean bean = new UserBean();
		//bean.setFirstName("a");
		List<UserBean> list = model.search(bean,  1, 2);
		
		Iterator<UserBean> it = list.iterator();
		
		while (it.hasNext()) {
			bean = it.next();
			System.out.print(bean.getId());
			System.out.print("\t" + bean.getFirstName());
			System.out.print("\t" + bean.getLastName());
			System.out.print("\t" + bean.getLogin());
			System.out.print("\t" + bean.getPassword());
			System.out.print("\t" + bean.getDob());
			System.out.println("------------------------");
			// it.remove();
		}
	}
}


