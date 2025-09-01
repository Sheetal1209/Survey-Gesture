package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import java.time.Duration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


    @Test
    public  void launchurl() {
        System.setProperty("webdriver.chrome.driver", "C:\\driver\\chromedriver.exe\\");
        WebDriver driver = new ChromeDriver();
        driver.get("http://app.surveygesture.com/");
        driver.manage().window().maximize();

//            # ---------- TEST CASE 1: Valid Login ----------
//                username = "harahman@tamimimarkets.com"   # valid email
//        password = "correctPassword"              # valid password//
        String username = "marahman@tamimimarkets.com";
        String password = "123456789";
        driver.findElement(By.xpath(" //input[@id='email']")).sendKeys(username);
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys(password);
        driver.findElement(By.xpath(" //button[normalize-space()='Log in']")).click();
        if (driver.getCurrentUrl().toLowerCase().contains("dashboard")) {
            System.out.println("Valid details Test is pass");
        } else {
            System.out.println("Invalid details Test Fail");
        }

        driver.findElement(By.xpath("(//span[normalize-space()='Manage Location'])[1]")).click();
//        driver.findElement(By.xpath("//button[normalize-space()='Add'])[1]").click();
        driver.findElement(By.xpath("//button[normalize-space()='Add'][1]")).click();
        driver.findElement(By.xpath("//input[@id='location_code']")).sendKeys("5810");

        driver.findElement(By.xpath("//input[@id='location_name']")).sendKeys("Automation");
        driver.findElement(By.xpath("//input[@id='location_name_ar']")).sendKeys("Automation");
        driver.findElement(By.xpath("//input[@id='contact_person_name']")).sendKeys("AutocodeSheetal");
        driver.findElement(By.xpath("//input[@id='contact_person_mobile_no']")).sendKeys("1398892302");
        driver.findElement(By.xpath("//textarea[@id='complete_address']")).sendKeys("Gomti nagar lucknow");
driver.findElement(By.xpath("//button[normalize-space()='Submit']")).click();
driver.findElement(By.xpath("//button[normalize-space()='OK']")).click();
//test case 2 Add division//
        WebDriverWait wait = new WebDriverWait(driver, 10);
        driver.findElement(By.xpath("//span[normalize-space()='Manage Division']")).click();
        driver.findElement(By.xpath("//button[@id='dropdownMenuButton']")).click();
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@role='presentation']")));
                dropdown.click();

try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        driver.close();


    }
}