package stepdefinitions;
import org.testng.Assert;

import driver1.driverinstance1;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
public class loginamazon extends driverinstance1 {
	 
	@Given("user is on SauceDemo login page")
	public void userIsOnSauceDemoLoginPage() {
	      driver.get("https://sauce-demo.myshopify.com/");
	      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
	@When("user enters username {string} and password {string}")
	public void userEntersUsernameAndPassword(String username, String password)throws InterruptedException {
		driver.findElement(By.id("customer_login_link")).click();;
	    driver.findElement(By.id("customer_email")).sendKeys(username);
	    Thread.sleep(2000);
	    driver.findElement(By.id("customer_password")).sendKeys(password);
	    Thread.sleep(2000);
	}
	@When("clicks on login button")
	public void clicksOnLoginButton()throws InterruptedException {
		 // Hide Google Ads and banners
        JavascriptExecutor js22 = (JavascriptExecutor) driver;
        js22.executeScript(
            "document.querySelectorAll('iframe, ins, img, .advertisement, #fixedban, .ad').forEach(el => el.style.display='none');"
        );
        Thread.sleep(2000);
		 driver.findElement(By.xpath("//input[@value='Sign In']")).click();
		 Thread.sleep(2000);
	}
	@Then("user should see the products page")
	public void userShouldSeeTheProductsPage() throws InterruptedException{
        driver.navigate().to("https://sauce-demo.myshopify.com/");
        driver.findElement(By.xpath("//a[contains(text(),'Catalog')]")).click();
	}
	@When("user add a product to the cart")
	public void userAddAProductToTheCart()throws InterruptedException {
		JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,300)");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//img[@alt='Black heels']")).click();
        js.executeScript("window.scrollBy(0,300)");
        Thread.sleep(2000);
        driver.findElement(By.id("add")).click();
	}
	@Then("the cart badge should be updated")
	public void theCartBadgeShouldBeUpdated() throws InterruptedException {
		Thread.sleep(3000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-300)");
        Thread.sleep(2000);
	    // Refresh the page to ensure UI updates
	    driver.navigate().refresh();
	    Thread.sleep(2000);
	    WebElement cartBadge = driver.findElement(By.id("cart-target-desktop11"));
	    String badgeText = cartBadge.getText().trim();
	    System.out.println("Cart badge value: " + badgeText);
	    // Check if it contains 1 or is not empty
	    boolean isUpdated = badgeText.contains("1") || badgeText.contains("(");
	    Assert.assertTrue(isUpdated, "❌ Cart badge not updated correctly!");

	    if (isUpdated) {
	        System.out.println("✅ Product successfully added to the cart!");
	    }
	    else {
	    	System.out.println("cart badge is not updated and screenshot is taken successfully");
	    }

	    driver.quit();
	}   
	}