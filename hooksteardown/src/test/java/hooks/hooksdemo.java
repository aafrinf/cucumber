package hooks;
import java.io.File;
import java.util.Date;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.apache.commons.io.FileUtils;

import org.openqa.selenium.chrome.ChromeDriver;

import driver1.driverinstance1;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;

public class hooksdemo extends driverinstance1 {
	@Before
	public void beforescenario(Scenario scenario) {
		WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();  // Initialize shared driver
        driver.manage().window().maximize();
        String name = scenario.getName();
		System.out.println("steps name="+name);
	}
		@After
		public void afterscenario(Scenario scenario) {
		    String id = scenario.getId();
		    System.out.println("steps id=" + id);

		    // IF SCENARIO FAILED → TAKE SCREENSHOT
		    if (scenario.isFailed()) {
		        try {
		            Date currentdate = new Date();
		            String fileName = currentdate.toString().replace(" ", "-").replace(":", "-");

		            File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		            File destFile = new File("./FAILED_SCREENS/" + fileName + ".png");

		            FileUtils.copyFile(scrFile, destFile);

		            System.out.println("📸 Screenshot Taken (Failure): " + destFile.getAbsolutePath());

		        } catch (Exception e) {
		            System.out.println("⚠️ Screenshot capture failed: " + e.getMessage());
		        }
		    }

		    driver.quit();
		}

	}

