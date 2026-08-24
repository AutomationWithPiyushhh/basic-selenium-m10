package learning_popups;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChildWindowHandle {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get("https://automationwithpiyush.vercel.app/");

//		How to handle multiple windows?

//		Step 1> get the home address
		String PID = driver.getWindowHandle();

//		Step 2> perform the task which will open new tab/s or window/s		
		driver.findElement(By.cssSelector("button[onclick='openSocialChannels()']")).click();

//		Step 3> get the session ids/address of all windows
		Set<String> CIDs = driver.getWindowHandles();

//		Step 4> switch to each and every window
		for (String i : CIDs) {
			driver.switchTo().window(i);
//			Step 5> break the loop wherever condition meets
			if (driver.getCurrentUrl().contains("linkedin"))
				break;
			else
				System.out.println("this webpage is : " + driver.getTitle());
		}

//		Step 6> perform the task
		driver.findElement(By.id("email-or-phone")).sendKeys("Dinga@qsp.com");
		Thread.sleep(4000);
		
		driver.close();

//		Stpe 7> come back home
		driver.switchTo().window(PID);

		Thread.sleep(3000);
		driver.quit();
	}
}
