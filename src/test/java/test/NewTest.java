package test;

import org.testng.Assert;
import org.testng.annotations.Test;

public class NewTest {
  @Test
  public void readJenkinsParameters() {

	// Practicing GitHub Pull Request workflow
	// Practicing GitHub Pull Request workflow-pull request

	  String url = System.getProperty("appUrl", "https://qa-demo.com");
	  String username = System.getProperty("username", "qauser");
	  String password = System.getProperty("password", "test123");

      System.out.println("Application URL: " + url);
      System.out.println("Username: " + username);
      System.out.println("Password: " + password);
      String actualTitle = "prasanthsiva";
	  Assert.assertEquals(actualTitle, "prasanthsiva");
	  System.out.println();
 }
}