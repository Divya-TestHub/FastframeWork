package org.StepPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;


public class SwiggyPages {

    WebDriver driver;


// Constructor to initialize the WebDriver

    public SwiggyPages(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    @FindBy(xpath = "//span[@class='icon-downArrow kNby2']")WebElement Icon_DownArrow;
    @FindBy(xpath = "//input[@type='text']")WebElement plaseholder_name;
    @FindBy(xpath = "//div[text()='Hyderabad Decan Railway Station']")WebElement Order_TODeliver;
    @FindBy(xpath = "//span[text()='Search']")WebElement Search_Item;
    @FindBy(xpath = "//input[@placeholder='Search for restaurants and food']")WebElement search_Restaurant;
    @FindBy(xpath = "//div[text()='Paradise Biryani']")WebElement Select_Restaurant;
    @FindBy(xpath = "(//button[@data-cy='menu-search-button'])[2]")WebElement Add_Item;
    @FindBy(xpath = "//input[@type='text']")WebElement Add_Item02;
    @FindBy(xpath = "(//button[contains(@class, 'add-button-center-container')])[1]")WebElement Proceed_Checkout;




//methods to interact with the elements
    public void clickIconDownArrow() throws InterruptedException {
        Icon_DownArrow.click();
        Thread.sleep(3000);

    }
    public void enterPlaceHolderName(String Place) throws InterruptedException {

     //  WebElement iframeElement = driver.findElement(By.xpath(" //iframe[@data-tagging-id='AW-815667960']"));
     //  driver.switchTo().frame(iframeElement);
       // driver.switchTo().frame(1);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//input[@type='text']")));


        if (plaseholder_name.isDisplayed()) {
            System.out.println("Element is displayed");
            plaseholder_name.sendKeys(Place);
            Order_TODeliver.click();

        } else {
            System.out.println("Element is not displayed");

        }
    }
    public void searchRestaurant(String restaurantName) {
        Search_Item.click();

    }
    public void searchItem(String itemName) {
        search_Restaurant.sendKeys(itemName);
        Select_Restaurant.click();
    }
    public void SelectAddItem(String itemName_02) {
        Add_Item.click();
        Add_Item02.sendKeys(itemName_02);

    }
}







