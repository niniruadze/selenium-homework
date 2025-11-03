import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class CommandsTest {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://the-internet.herokuapp.com/dynamic_controls");

        driver.findElement(By.xpath("//button[@onclick='swapInput()']")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("message")));

        WebElement message = driver.findElement(By.id("message"));
        if (message.isDisplayed() && message.getText().equals("It's enabled!")) {
            System.out.println("Input field enabled and text visible");
        } else {
            System.out.println("there is no message");
        }

        WebElement dis = driver.findElement(By.xpath("//button[@onclick='swapInput()']"));
        if (dis.getText().equals("Disable")) {
            System.out.println("Button text changed successfully");
        } else {
            System.out.println("text did not changed");
        }

        WebElement fieldd = driver.findElement(By.xpath("//input[@type='text']"));
        wait.until(ExpectedConditions.elementToBeClickable(fieldd));
        fieldd.sendKeys("Bootcamp");
        wait.until(ExpectedConditions.textToBePresentInElementValue(fieldd, "Bootcamp"));
        fieldd.clear();

        driver.navigate().to("https://the-internet.herokuapp.com/drag_and_drop");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("column-a")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("column-b")));

        WebElement a = driver.findElement(By.id("column-a"));
        Point loc_a = a.getLocation();
        int x_a = loc_a.getX();
        int y_a = loc_a.getY();

        WebElement b = driver.findElement(By.id("column-b"));
        Point loc_b = b.getLocation();
        int x_b = loc_b.getX();
        int y_b = loc_b.getY();

        if (y_a == y_b) {
            System.out.println("Columns A and B aligned successfully");
        } else {
            System.out.println("Columns A and B were not successfully aligned.");
        }

        driver.quit();
    }
}
