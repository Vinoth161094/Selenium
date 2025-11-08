import io.github.bonigarcia.wdm.WebDriverManager;
import java.io.FileOutputStream;
import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class AAllExcel {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("Athlete Data");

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
            System.out.println(" Total Athletes Found: " + rows.size());

            XSSFRow header = sheet.createRow(0);
            header.createCell(0).setCellValue("Country");
            header.createCell(1).setCellValue("Name");
            header.createCell(2).setCellValue("Gender");
            header.createCell(3).setCellValue("DOB");
            header.createCell(4).setCellValue("Discipline");
            header.createCell(5).setCellValue("Profile Link");

            int rowNum = 1;

            for (WebElement row : rows) {
                List<WebElement> cols = row.findElements(By.tagName("td"));
                if (cols.size() >= 5) {
                    String country = cols.get(0).getText().trim();
                    String name = cols.get(1).getText().trim();
                    String gender = cols.get(2).getText().trim();
                    String dob = cols.get(3).getText().trim();
                    String discipline = cols.get(4).getText().trim();
                    String profileLink = "";

                    try {
                        profileLink = cols.get(5).findElement(By.tagName("a")).getAttribute("href");
                    } catch (Exception e) {
                        profileLink = "N/A";
                    }

                    System.out.println("---- Athlete " + rowNum + " ----");
                    System.out.println("Country: " + country);
                    System.out.println("Name: " + name);
                    System.out.println("Gender: " + gender);
                    System.out.println("DOB: " + dob);
                    System.out.println("Discipline: " + discipline);
                    System.out.println("Profile: " + profileLink);
                    System.out.println();

                    XSSFRow excelRow = sheet.createRow(rowNum++);
                    excelRow.createCell(0).setCellValue(country);
                    excelRow.createCell(1).setCellValue(name);
                    excelRow.createCell(2).setCellValue(gender);
                    excelRow.createCell(3).setCellValue(dob);
                    excelRow.createCell(4).setCellValue(discipline);
                    excelRow.createCell(5).setCellValue(profileLink);
                }
            }

            String filePath = "C:\\Users\\vinot\\Downloads\\AthleteData.xlsx";
            FileOutputStream fileOut = new FileOutputStream(filePath);
            workbook.write(fileOut);
            fileOut.close();
            System.out.println(" Excel file created successfully at: " + filePath);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                workbook.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
            driver.quit();
        }
    }
}
