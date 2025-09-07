package demo.wrappers;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import org.checkerframework.checker.units.qual.radians;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
   WebDriver driver;
  String URL = "https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform";

  public Wrappers(WebDriver driver){
    this.driver = driver;
  }

  public void navigateToForm(WebDriver driver){
    if(!driver.getCurrentUrl().equals(this.URL)){
      driver.get(this.URL);
    }
  }

   public boolean enterName(String name) throws InterruptedException{
    WebDriverWait webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(5));
    WebElement textbox = driver.findElement(By.xpath("(//input[@type='text'])[1]"));
    webDriverWait.until(ExpectedConditions.elementToBeClickable(textbox));
    ((JavascriptExecutor)driver).executeScript("arguments[0].click();", textbox);
    try {
        // textbox.click();
         textbox.sendKeys(name);
    } catch (Exception e) {
      // TODO: handle exception
      ((JavascriptExecutor)driver).executeScript("arguments[0].click();", textbox);
      return false;

    }
 
    
    return  true;
   

   } 

   public void automationPracticeTextbox(String Reason){
    long currentEpoch = Instant.now().toEpochMilli();
    WebElement practiceTextbox = driver.findElement(By.xpath("//textarea[@aria-label='Your answer']"));
    practiceTextbox.sendKeys(Reason+currentEpoch);
    System.out.println("Reason for Practice: " +Reason+currentEpoch);

   }
    
   public void selectRadioBtn(String value){
        WebDriverWait webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement Radiobtn = driver.findElement(By.xpath("//div[@role='radio' and @aria-label='"+value+"']"));
        webDriverWait.until(ExpectedConditions.elementToBeClickable(Radiobtn));
        Radiobtn.click();
   }

    public void selectCheckBox(String value){
        WebDriverWait webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement checkbox = driver.findElement(By.xpath("//div[@role='checkbox' and @aria-label='"+value+"']"));
        webDriverWait.until(ExpectedConditions.elementToBeClickable(checkbox));
        checkbox.click();
        
   }
    public void selectAddressed(String value) throws InterruptedException{
        WebDriverWait webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement select = driver.findElement(By.xpath("(//div[@role='listbox'])[1]"));
        webDriverWait.until(ExpectedConditions.elementToBeClickable(select));
        select.click();
        Thread.sleep(2000);
        WebElement Dropdown = driver.findElement(By.xpath("//div[@role='option' ][./span[text()='"+value+"']]"));
        webDriverWait.until(ExpectedConditions.elementToBeClickable(Dropdown));
        Dropdown.click();
        Thread.sleep(2000);
   }

   public void selectDate() throws InterruptedException{
      LocalDate today = LocalDate.now();
      LocalDate pastDate = today.minusDays(7);

      DateTimeFormatter formatted = DateTimeFormatter.ofPattern("dd/MM/yyyy");
      String formattedDate = pastDate.format(formatted);
      WebElement enterDate = driver.findElement(By.xpath("//input[@type='date']"));
      enterDate.sendKeys(formattedDate);
      System.out.println("Entered-Date: " + formattedDate);
   }

    public void selectTime() throws InterruptedException{
        WebDriverWait webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement selectHour = driver.findElement(By.xpath("//input[@type='text' and @aria-label='Hour']"));
        webDriverWait.until(ExpectedConditions.elementToBeClickable(selectHour));
        selectHour.sendKeys("07");
        Thread.sleep(2000);
        WebElement selectMin = driver.findElement(By.xpath("//input[@type='text' and @aria-label='Minute']"));
        webDriverWait.until(ExpectedConditions.elementToBeClickable(selectMin));
        selectMin.sendKeys("30");
        
   }

   public void submitBtn(){
        WebDriverWait webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement selectHour = driver.findElement(By.xpath("//div[@role='button' and @aria-label='Submit']"));
        webDriverWait.until(ExpectedConditions.elementToBeClickable(selectHour));
        selectHour.click();
        System.out.println("Submit Button Clicked");
   }

}
