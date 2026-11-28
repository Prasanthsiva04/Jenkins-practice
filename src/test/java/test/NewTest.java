package test;

import org.testng.Assert;
import org.testng.annotations.Test;

public class NewTest {
  @Test
  public void readJenkinsParameters() {

      String url = System.getProperty("appUrl");
      String username = System.getProperty("username");
      String password = System.getProperty("password");

      System.out.println("Application URL: " + url);
      System.out.println("Username: " + username);
      System.out.println("Password: " + password);
      String actualTitle = "prasanth";
	  Assert.assertEquals(actualTitle, "WrongTitle");
  }
}