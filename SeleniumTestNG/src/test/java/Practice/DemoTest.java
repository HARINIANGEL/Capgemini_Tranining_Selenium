package Practice;

import java.lang.reflect.Method;

import org.testng.annotations.Test;

import GenericUtility.DemoBaseClass;

public class DemoTest extends DemoBaseClass {
	@Test(priority = 0)
	public void login(Method m1) {
		System.out.println("executing " +m1);
		
	}
	
	@Test(dependsOnMethods = "login")
	public void addEmployee(Method m2) {
		System.out.println("executing " +m2);
		
	}
	
	@Test(dependsOnMethods = "login")
	public void logout(Method m3) {
		System.out.println("executing " +m3);
		
	}

}
