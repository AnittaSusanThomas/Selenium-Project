import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
//import static org.junit.jupiter.api.Assertions.assertEquals;

public class Form {
    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver", "C:\\Users\\anthomas\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        driver.get("https://formy-project.herokuapp.com/form");

        //Text field
        driver.findElement(By.id("first-name")).sendKeys("Anitta");
        driver.findElement(By.id("last-name")).sendKeys("Thomas");
        driver.findElement(By.id("job-title")).sendKeys("QA Engineer");

        //Radio button
        driver.findElement(By.id("radio-button-2")).click();

        //check box
        driver.findElement(By.id("checkbox-2")).click();

        //dropdown
        driver.findElement(By.cssSelector("option[value='2']")).click();

        //date picker
        driver.findElement(By.id("datepicker")).sendKeys("05/23/2025");
        //to close date picker
        driver.findElement(By.id("datepicker")).sendKeys(Keys.RETURN);

        //Button
        driver.findElement(By.cssSelector(".btn.btn-lg.btn-primary")).click();

        //waiting for viewing the successful submission page
        WebDriverWait Wait = new WebDriverWait(driver, 10);
        WebElement alert =  Wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("alert")));

        //Adding Assertion JUnit 5 - to confirm that the expected text appeared in the success alert
        //String alertText = alert.getText();
        //assertEquals("The form was successfully submitted!, alertText");

        driver.quit();
    }
}
