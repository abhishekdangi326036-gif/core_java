package co.in.rays.bundle;

import java.util.ResourceBundle;

public class TestBundle {
	public static void main(String[] args) {

		ResourceBundle rb = ResourceBundle.getBundle("co.in.rays.bundle.system");

		System.out.println(rb.getString("driver"));
		System.out.println(rb.getString("url"));
		System.out.println(rb.getString("username"));
		System.out.println(rb.getString("password"));
	}

}