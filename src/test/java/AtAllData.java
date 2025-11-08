import io.github.bonigarcia.wdm.WebDriverManager;
import java.io.FileOutputStream;
import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import io.github.bonigarcia.wdm.WebDriverManager;
import java.io.FileOutputStream;
import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class AtAllData {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Athlete Data");

        // Create Excel header row
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("Country");
        header.createCell(1).setCellValue("Name");
        header.createCell(2).setCellValue("Gender");
        header.createCell(3).setCellValue("DOB");
        header.createCell(4).setCellValue("Discipline");
        header.createCell(5).setCellValue("Profile Link");

        try {
            driver.get("https://www.worldaquatics.com/athletes?gender=&discipline=&nationality=IND&name=");
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            Wait<WebDriver> wait = new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(30))
                    .pollingEvery(Duration.ofSeconds(5))
                    .ignoring(NoSuchElementException.class);

            WebElement webtable = driver.findElement(By.xpath("//table[@class='athlete-table__table']/tbody"));
            List<WebElement> rows = webtable.findElements(By.tagName("tr"));
            System.out.println("Total Athletes Found: " + rows.size());

            int excelRow = 1; 

            for (WebElement row : rows) {
                List<WebElement> columns = row.findElements(By.tagName("td"));

                if (columns.size() < 5) 
                	continue; 

                String country = columns.get(0).getText();
                String name = columns.get(1).getText();
                String gender = columns.get(2).getText();
                String dob = columns.get(3).getText().trim();
                String discipline = columns.get(4).getText().trim();

                String profileLink = "";
                try {
                    WebElement link = row.findElement(By.xpath(".//a[contains(@class,'athlete-table__cta-link')]"));
                    profileLink = link.getAttribute("href");
                } catch (Exception e) {
                    profileLink = "N/A";
                }

                System.out.println("Athlete " + excelRow + ": " + name + " (" + gender + ")");

                Row dataRow = sheet.createRow(excelRow++);
                dataRow.createCell(0).setCellValue(country);
                dataRow.createCell(1).setCellValue(name);
                dataRow.createCell(2).setCellValue(gender);
                dataRow.createCell(3).setCellValue(dob);
                dataRow.createCell(4).setCellValue(discipline);
                dataRow.createCell(5).setCellValue(profileLink);
            }

            try (FileOutputStream fileOut = new FileOutputStream("D:\\Vinoth\\ECPLISE COde\\SeleniumProject\\AthleteData.xlsx")) {
                workbook.write(fileOut);
                System.out.println(" Data written successfully to Excel!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                workbook.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            driver.quit();
        }
    }
}
