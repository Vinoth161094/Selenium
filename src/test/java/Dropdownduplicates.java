import java.time.Duration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import junit.framework.Assert;

public class Dropdownduplicates {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\vinot\\\\Downloads\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");		
		ChromeOptions co = new ChromeOptions();
		co.setBinary("C:\\Users\\vinot\\Downloads\\chrome-win64\\chrome-win64\\chrome.exe");
		WebDriver driver = new ChromeDriver(co);
		driver.get("https://the-internet.herokuapp.com/dropdown");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebElement findElement = driver.findElement(By.id("dropdown"));

		Select s = new Select(findElement);
		List<WebElement> options = s.getOptions();
		System.out.println("size "+ options.size());

		Map<String,Integer> mp = new HashMap<String,Integer>();
		
		for (int i = 0; i < options.size(); i++) {
			if (!mp.containsKey(options.get(i).getText()))
			{
				mp.put(options.get(i).getText(), i);

			}
			else {
				System.out.println("dulicates values in the list "+ options.get(i).getText());
			}
			
		}
		
		Assert.assertEquals(options.size(), mp.size());
		
		


	}

}
