import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class uploadmultiplefile {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();		
		driver.get("http://autopract.com/selenium/upload1/");//open testing website
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		String filepath1 ="C:\\Users\\vinot\\Downloads\\VinothResume5.6S.pdf";
		String filepath2 ="C:\\Users\\vinot\\Downloads\\VinothResume5.6S.pdf";


	      WebElement browser = driver.findElement(By.xpath("//input[@type='file']"));
	      browser.sendKeys("\"C:\\Users\\vinot\\Downloads\\VinothResume5spiro.docx\""+ "/n" +"\"C:\\Users\\vinot\\Downloads\\VinothResume5spiro.docx\"");
	      WebElement multiFileInput = driver.findElement(By.id("fileToUpload"));
	      List<String> filePaths = new ArrayList<>();
	      for (String path : filePaths) {
	          multiFileInput.sendKeys(path);
	      }

	}
//C:\Users\vinot\eclipse-workspace\SeleniumProjectDownloads\VinothResume5.6S.pdf
}
