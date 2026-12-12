package seleniumStart;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LinkedText {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in/");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		
		try {
			WebElement button = wait.until(ExpectedConditions.elementToBeClickable(
					By.cssSelector("button.a-button-text")));
			button.click();
		}catch(TimeoutException a) {
			System.out.println("Button did not appear. skipping");
		}		

		driver.findElement(By.partialLinkText("Releases")).click();
		
		List <WebElement> links= driver.findElements(By.tagName("a"));
		
		System.out.println(links);
		
		for(WebElement link : links) {
			System.out.println(link.getText());
		}
		
		
	}
}
