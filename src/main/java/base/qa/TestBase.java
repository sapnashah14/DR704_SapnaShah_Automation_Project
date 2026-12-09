package base.qa;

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
	public static Properties prop;
	
	public TestBase() throws IOException {
		prop = new Properties();
		FileInputStream file = new FileInputStream("application.properties");
		prop.load(file);
		file.close();
	}
	
	public static void launching(){
		String url = prop.getProperty("URL");
		String browser =prop.getProperty("Browser");
	
	if(browser.equalsIgnoreCase("chrome")){
		driver = new ChromeDriver();
	}else if (browser.equalsIgnoreCase("edge")){
		driver = new EdgeDriver();
	}else if (browser.equalsIgnoreCase("firefox")){
		driver = new FirefoxDriver();
	}else {
		System.out.println("No such browser found");
	}
	
	driver.get(url);
	driver.manage().window().maximize();
	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); 

}
}
