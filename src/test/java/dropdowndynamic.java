import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class dropdowndynamic {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\vinot\\\\Downloads\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");		
		ChromeOptions co = new ChromeOptions();
		co.setBinary("C:\\Users\\vinot\\Downloads\\chrome-win64\\chrome-win64\\chrome.exe");
		WebDriver driver = new ChromeDriver(co);
		driver.manage().window().maximize();

		driver.get("https://www.jquery-az.com/boots/demo.php?ex=63.0_2");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.findElement(By.xpath("//button[contains(@class,'multiselect')]")).click();
		
		List<WebElement> dropdown_list =  driver.findElements(By.xpath("//ul[contains(@class,'multiselect-container dropdown-menu')]//li"));
		
		System.out.println("The Options in the Dropdown are: " + dropdown_list.size());
		
		for(int i=0; i<dropdown_list.size(); i++)
		{
			System.out.println(dropdown_list.get(i).getText());
			
			if(dropdown_list.get(i).getText().contains("Angular")) 
			{
				dropdown_list.get(i).click();
				
				break;
			}
		}
		driver.quit();
	}

}