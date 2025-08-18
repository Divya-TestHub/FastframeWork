package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.StepPages.SwiggyPages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwiggySteps {

WebDriver driver;

    SwiggyPages sp;

    @Given("user open the Browser")
    public void user_open_the_browser() {
        System.setProperty("webdriver,chrome.driver","C:\\Drivers\\chromedriver-win64\\chromedriver.exe");
             driver=new ChromeDriver();
             driver.manage().window().maximize();
             sp=new SwiggyPages(driver);

    }
    @Given("User open the {string} application")
    public void user_open_the_application(String URL) {
        driver.get("https://www.swiggy.com/restaurants");

    }
    @When("user click on the dropdown menu")
    public void user_click_on_the_dropdown_menu() throws InterruptedException {

        sp.clickIconDownArrow();
    }
    @When("user enter the delivery location as {string}")
    public void user_enter_the_delivery_location_as(String Place) throws InterruptedException {
        WebElement iframeElement = driver.findElement(By.xpath(" //iframe[@data-tagging-id='AW-815667960']"));
          driver.switchTo().frame(iframeElement);
        sp.enterPlaceHolderName(Place);
        driver.switchTo().defaultContent();
    }
    @When("user search for {string}")
    public void user_search_for(String restaurantName) {
        sp.searchRestaurant(restaurantName);

    }
    @When("user search the {string} on menu")
    public void user_search_the_on_menu(String iteamName) {
        sp.searchItem(iteamName);


    }
    @Then("user should see the {string} in the search results")
    public void user_should_see_the_in_the_search_results(String iteamName_02) {
        sp.searchRestaurant(iteamName_02);

    }
    @When("user add to the cart")
    public void user_add_to_the_cart() {

    }
    @When("I proceed to checkout")
    public void i_proceed_to_checkout() {

    }
    @Then("I should see the payment page")
    public void i_should_see_the_payment_page() {

    }
}
