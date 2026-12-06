package org.base.qa;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TestBase {
	public static WebDriver driver;
	public static Properties pro;

	public TestBase() throws IOException {

		pro = new Properties();
		FileInputStream fis = new FileInputStream(
				"C:\\Users\\vaishnavi\\OneDrive\\Desktop\\java\\Automation_Test\\test-output\\application.properties");
		pro.load(fis);
	}

public static WebDriver initialization() {
	
	String url = pro.getProperty("Url");
	String browser = pro.getProperty("browser");
	
	if(browser.equals("chrome")) {
		driver =new ChromeDriver();		
	}else if(browser.equals("firefox")) {
		driver = new FirefoxDriver();
	}else if(browser.equals("edge")) {
		driver = new EdgeDriver();
	}
	
	else {
		System.out.println("No such browser found");
	}
	
	driver.get(url);
	driver.manage().window().maximize();
	driver.manage().deleteAllCookies();
	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	return driver;
}

}
