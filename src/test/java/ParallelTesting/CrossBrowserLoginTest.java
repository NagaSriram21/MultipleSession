package ParallelTesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class CrossBrowserLoginTest {
    WebDriver driver;

    @Test(priority=1)   
    public void executeSessionOne(){
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        testLoginFeature();
        driver.quit();
    }  
    
    @Test(priority=2)   
    public void executeSessionTwo(){
        System.setProperty("webdriver.chrome.driver", "C:\\Program Files\\Java\\chromedriver\\chromedriver.exe"); 
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        testLoginFeature();
        driver.quit();
    }
   
    @Test(priority=3)  
    public void executeSessionThree(){
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        testLoginFeature();
        driver.quit();
    }

    private void testLoginFeature() {
        driver.get("http://demo.guru99.com/V4/");
        
        // Login credentials for Guru99 demo
        driver.findElement(By.name("uid")).sendKeys("mgr123");
        driver.findElement(By.name("password")).sendKeys("mgr!23");
        driver.findElement(By.name("btnLogin")).click();
        
        // Verify successful login with explicit wait and assertion
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//td[@class='heading3']")));
            
        String dashboardText = driver.findElement(By.xpath("//td[@class='heading3']")).getText();
        Assert.assertTrue(dashboardText.contains("Manger Id : mgr123"), 
                         "Login failed - Dashboard not displayed!");
    }
}

