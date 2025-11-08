import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Singleton {
	
	private static WebDriver driver =null;
	
private Singleton() {
	
	}

public static WebDriver getinstance() {
	if (driver == null) {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
	}
	return driver;
}


}
