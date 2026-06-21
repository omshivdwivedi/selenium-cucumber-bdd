package hooks;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import base.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.PropertyReader;

public class CucumberHooks {
    private TestContext testContext;
    private WebDriver driver;

    public CucumberHooks(TestContext context) {
        this.testContext = context;
    }

    @Before
    public void setup(Scenario scenario){

        String browser = System.getProperty("browser");

        if (browser == null || browser.trim().isEmpty()) 
            {
                browser = PropertyReader.getProperty("browser").toLowerCase();
            }

        switch (browser) {
            case "chrome":
                driver = new ChromeDriver();
                break;

            case "firefox":
                driver = new FirefoxDriver();
                break;

            case "edge":
                driver = new EdgeDriver();
                break;

            default:
                throw new RuntimeException("Invalid browser name in config.properties: " + browser);
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        testContext.setDriver(driver);
        testContext.setScenario(scenario);    
    }

    @After
    public void teardown(Scenario scenario)
    {
        if(scenario.isFailed()) {
            
            testContext.addScreenshot();
        }

        driver.quit();
    }
    
}
