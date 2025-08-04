package stepdefinitions;

import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import utils.TestContextSetup;

import java.io.File;
import java.util.Iterator;
import java.util.Set;

public class OfferPageStepDefinition {

        TestContextSetup testContextSetup;
    //    public WebDriver driver;
   //     String checkProduct;
        public OfferPageStepDefinition(TestContextSetup testContextSetup){
            this.testContextSetup= testContextSetup;
        }


        @Then("User searched with same shortname in offers page to check if product exists")
        public void user_searched_with_same_shortname_in_offers_page_to_check_if_product_exists() throws InterruptedException {
            // Write code here that turns the phrase above into concrete actions
            testContextSetup.driver.findElement(By.xpath("//a[text()='Top Deals']")).click();
            Set<String> offerPageWindow= testContextSetup.driver.getWindowHandles();
            Iterator<String> itr = offerPageWindow.iterator();
            while(itr.hasNext()){
                String childWindow = itr.next();
                testContextSetup.driver.switchTo().window(childWindow);
            }
            Thread.sleep(2000);
            testContextSetup.driver.findElement(By.id("search-field")).sendKeys(testContextSetup.checkProduct);
            String productOnOffersPage = testContextSetup.driver.findElement(By.xpath("//table//tbody//tr//td[1]")).getText();
            System.out.println("CheckProduct.... "+ testContextSetup.checkProduct);
            System.out.println("productOnOffersPage.... "+ productOnOffersPage);
            Assert.assertEquals(testContextSetup.checkProduct, productOnOffersPage, "Product not matching");
            testContextSetup.driver.quit();
        }

        public void screenshot(Scenario scenario) {
            if (scenario.isFailed()) {
                byte[] src = ((TakesScreenshot) testContextSetup.driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(src, ".jpeg", scenario.getName());
            }
        }

    }
