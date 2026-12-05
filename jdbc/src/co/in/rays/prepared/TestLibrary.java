package co.in.rays.prepared;

public class TestLibrary {
	
	public static void main(String[] args) {

		try {
			//testAdd();
			testdelete();
		} catch (Exception e) {

			e.printStackTrace();

		}
	}

	public static void testAdd() throws Exception {

		Library library = new Library();
		LibraryBean bean = new LibraryBean();

		bean.setBookId(4);
		bean.setTital("kd");
		bean.setAuthor("kuamr");
		bean.setPrice(270);
		bean.setAvailability(true);

		library.add(bean);

	}



public static void testdelete() throws Exception {
	
	Library l  = new Library();
	
	
	l.delete(5);
	
}
}


