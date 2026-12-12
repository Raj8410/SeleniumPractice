package seleniumStart;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class LaunchBrowser {
	public static void main(String[] args) throws InterruptedException {
		
		
		ChromeDriver driver = new ChromeDriver();
		//EdgeDriver driver1 = new EdgeDriver();
		
		driver.manage().window().maximize();
		
		
		driver.get("https://www.amazon.in/");
		
		System.out.println("URL is: " + driver.getCurrentUrl());
		System.out.println("Current Title is :" + driver.getTitle());
		
		System.out.println("Window handle : " + driver.getWindowHandle());
		System.out.println("Window handles : " + driver.getWindowHandles());
		
		Thread.sleep(5000);
		
		driver.findElement(By.cssSelector("button[type=\"submit\"]")).click();
		
		Thread.sleep(5000);
		WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
		searchBox.sendKeys("Shoes"+ Keys.ENTER);
		
		driver.navigate().back();
		
		driver.findElement(By.linkText("Mobiles")).click();
		
		
		Thread.sleep(3000);
		
		//driver.close();
		
	}
}
