package SauceDemo;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class EcommerceSelectProject  {

	public static void main(String[] args) throws Exception{
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
        System.out.println("Login Successful");
        
        WebElement sortDropdown = driver.findElement(By.className("product_sort_container"));
        Select select =  new Select(sortDropdown);
        int i = 1;
        List<WebElement> options = select.getOptions();
        for (WebElement web : options) {
			select.selectByIndex(i++);
			Thread.sleep(1000);
			
		}
        Thread.sleep(2000);
		driver.quit();
	}
    
}
