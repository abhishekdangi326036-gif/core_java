package co.in.rays.book;

import java.sql.SQLException;
import java.util.Iterator;
import java.util.List;

public class TestBook {

	public static void main(String[] args) {

		try {
			//testadd();
			testsearch();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void testadd() throws SQLException {

		Book book = new Book();
		BookBean bean = new BookBean();

		bean.setBookId(5);
		bean.setTitle("Kumar");
		bean.setAuthor("Shree");
		bean.setPrice(100);
		bean.setAvailability(true);

		book.add(bean);

	}
	
	public static void testsearch() throws SQLException {

		Book book = new Book();
		BookBean bean = new BookBean();
		
		List<BookBean> list = book.search(bean, 1, 5);

		Iterator<BookBean> it = list.iterator();

		while (it.hasNext()) {
			bean = it.next();
			System.out.println(bean.getBookId());
			System.out.println(bean.getTitle());
			System.out.println(bean.getAuthor());
			System.out.println(bean.getPrice());
			System.out.println(bean.isAvailability());

			System.out.println("------------");
			// it.remove();
		}

	}

}
