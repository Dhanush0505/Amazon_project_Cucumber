package stepdef;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	
	public static WebDriver dr;
    @Before
    public void launch() {
         dr = new ChromeDriver();
         dr.manage().window().maximize();
         System.out.println("Launching");
    }
    
    @After
    public void quit() {
    	System.out.println("Quiting");
    }
}
