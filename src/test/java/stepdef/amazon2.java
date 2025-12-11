package stepdef;

import static org.testng.Assert.assertTrue;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Listeners;
import POM.Product_Page2;
import Runner.ListenersClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

@Listeners(Runner.ListenersClass.class)
public class amazon2 {
	
	WebDriver dr;
	Product_Page2 pg;
	public amazon2() {
		this.dr = Hooks.dr;
	}
	@Given("Launch the url")
	public void launch_the_url() {
		pg = new Product_Page2(dr);
	    pg.launch();
	}

	@When("Click on the Search Option")
	public void click_on_the_search_option() {
		pg.clickthesearchbox();
	}

	@Then("Enter the {string} to be searched")
	public void enter_the_watches_to_be_searched(String item) {
		pg.searchtheproduct(item);
	}

	@Then("Click on the first item")
	public void click_on_the_first_item() {
		pg.clicktheproduct();
	}

	@Then("Assert the url and item")
	public void assert_the_url_and_item() {
    String productTitle = pg.asserttheproduct().trim();
    String[] products = productTitle.split(" ");
    String pageTitle = pg.getthepagetitle().trim();
    if (pageTitle.contains(":")) {
        pageTitle = pageTitle.split("\\s*:\\s*")[0].trim();
    }
    System.out.println(pageTitle+"\n"+productTitle);
	assertTrue(pageTitle.toLowerCase().trim().contains(products[0].toLowerCase().trim()));
	}
}
