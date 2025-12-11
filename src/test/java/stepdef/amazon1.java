package stepdef;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Listeners;

import POM.Product_Page1;
import Runner.ListenersClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

@Listeners(Runner.ListenersClass.class)
public class amazon1 {

	WebDriver dr;
	Product_Page1 pg;
	public amazon1() {
		this.dr = Hooks.dr;
	}

	@Given("launch the url")
	public void launch_the_browser_and_url() {
		pg = new Product_Page1(dr);
	    pg.launch();
	}

	@Then("Assert the title and url of the page")
	public void assert_the_title_and_url_of_the_page() {
		assertEquals("https://www.amazon.in/", dr.getCurrentUrl());
		assertEquals("Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in",dr.getTitle());
	}

	@When("Click on the Deals page")
	public void click_on_the_deals_page() {
		pg.clickdeals();
	}

	@Then("Click on the first product")
	public void click_on_the_first_product() {
		pg.clickfirstproduct();
	}


	@Then("Assert the first product")
	public void assert_the_first_product() {
	    String res = pg.gettextoffirstproduct().trim();
	    List<String> expectedTitles = Arrays.asList(
	    	"OnePlus 15 | 12GB+256GB | Sand Storm | India's First Snapdragon® 8 Elite Gen 5 | 7300mAh Battery | Personalised AI | Game-Changing 165Hz Display | Triple 50MP Camera with 4K 120fps Dolby Vision",
	        "iQOO 15 (Legend, 12GB RAM, 256GB Storage) | Fastest Snapdragon 8 Elite Gen 5 Processor* | Origin OS 6 - Out of The Box* | Samsung 2K M14 Lead OLED Display - First time Ever in Android",
	        "OnePlus Nord CE5 | Massive 7100mAh Battery | MediaTek Dimensity 8350 Apex | Powered by OnePlus AI | 8GB + 128GB | Marble Mist"
	    );
	    assertTrue(expectedTitles.contains(res));
	}

	@Then("navigate back to deals page")
	public void navigate_back_to_deals_page() {
		dr.navigate().back();
	}

	@Then("Click on the Second product")
	public void click_on_the_second_product() {
		pg.clicksecondproduct();
	}

	@Then("Assert the second product")
	public void assert_the_second_product() {
		String res = pg.gettextoffirstproduct().trim();
		System.out.println(res);
		List<String> expectedTitles = Arrays.asList(
		    	"OnePlus 15 | 12GB+256GB | Sand Storm | India's First Snapdragon® 8 Elite Gen 5 | 7300mAh Battery | Personalised AI | Game-Changing 165Hz Display | Triple 50MP Camera with 4K 120fps Dolby Vision",
		        "iQOO 15 (Legend, 12GB RAM, 256GB Storage) | Fastest Snapdragon 8 Elite Gen 5 Processor* | Origin OS 6 - Out of The Box* | Samsung 2K M14 Lead OLED Display - First time Ever in Android",
		        "OnePlus Nord CE5 | Massive 7100mAh Battery | MediaTek Dimensity 8350 Apex | Powered by OnePlus AI | 8GB + 128GB | Marble Mist"
		    );
	    assertTrue(expectedTitles.contains(res));
	}

}
