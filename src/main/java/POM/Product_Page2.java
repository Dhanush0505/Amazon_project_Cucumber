package POM;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Product_Page2 {
	WebDriver dr;
	public String category;
	
	public Product_Page2(WebDriver dr) {
		this.dr = dr;
	}
	public void launch() {
    	dr.get("https://www.amazon.in/");
	    dr.manage().timeouts().implicitlyWait(Duration.ofMillis(2000));
    }
	public void clickthesearchbox() {
		dr.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).click();
	}
	public void searchtheproduct(String item) {
		category= item;
		dr.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys(item);
		dr.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
		dr.manage().timeouts().implicitlyWait(Duration.ofMillis(2000));
	}	
	public void clicktheproduct() {
		  dr.findElement(By.id("a-autoid-0-announce")).click();
			WebDriverWait wait = new WebDriverWait(dr, Duration.ofSeconds(10));
			WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
			    By.xpath("/html/body/div[4]/div/div/ul/li[2]/a")
			));
			option.click();
		  if(category.equals("Watches"))
		  {
		  dr.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div[1]/div/span[1]/div[1]/div[10]/div/div/span/div/div/div[1]/div/span/a/div/img")).click();
		  }
		  else if(category.equals("Shoes"))
		  {
            dr.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div[1]/div/span[1]/div[1]/div[4]/div/div/span/div/div/div[1]/div/span/a/div/img")).click();
		  }
		  else {
			  dr.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div[1]/div/span[1]/div[1]/div[3]/div/div/span/div/div/div/div[1]/div/div[2]/div/span/a/div/img")).click();
		  }
	}
	public String asserttheproduct()
	{
		String current = dr.getWindowHandle();
	       for (String handle : dr.getWindowHandles()) {
	        if (!handle.equals(current)) {
	            dr.switchTo().window(handle);
	        }
	       }
		return dr.findElement(By.xpath("//span[@id=\"productTitle\"]")).getText();
	}
	public String getthepagetitle() {
	  return dr.getTitle();
	}


}
