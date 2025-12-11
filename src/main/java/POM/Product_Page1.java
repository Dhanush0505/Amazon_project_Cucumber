package POM;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Product_Page1 {
	WebDriver dr;
    public Product_Page1(WebDriver dr) {
		this.dr = dr;
	}
	public void launch() {
    	dr.get("https://www.amazon.in/");
	    dr.manage().timeouts().implicitlyWait(Duration.ofMillis(2000));
    }
	public void clickdeals() {
		dr.findElement(By.xpath("//ul[@class='nav-ul']//li[6]/div/a")).click();
	}
	public void clickfirstproduct()
	{
		dr.findElement(By.xpath("//div[contains(@class,'DesktopDiscountAsinGrid-module__grid_pi4xEmM7RAHNMG9sGVBJ')]/div/div/div[2]/div[1]/div[1]/div/div[1]/div[2]/div[1]/a")).click();
	}
	public String gettextoffirstproduct() {
		return (dr.findElement(By.id("productTitle")).getText()).trim();
	}
	public void clicksecondproduct()
	{
		dr.findElement(By.xpath("//div[contains(@class,'DesktopDiscountAsinGrid-module__grid_pi4xEmM7RAHNMG9sGVBJ')]/div/div/div[2]/div[1]/div[1]/div/div[2]/div[2]/div[1]/a")).click();
	}
	public String gettextofsecondproduct() {
		return (dr.findElement(By.id("productTitle")).getText()).trim();
	}
}
