package takescreenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
public class takescreenshotforhomepage {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		/*driver.get("https://www.zomato.com/");
		TakesScreenshot zomato= (TakesScreenshot)driver;
		File source=zomato.getScreenshotAs(OutputType.FILE);
		File dest=new File("C:\\Users\\nikhi\\Selenium_2\\takescreenshot\\src\\test\\java\\takescreenshot\\zomata.png");
		FileHandler.copy(source,dest);
		*/
		

	/*	driver.get("https://www.flipkart.com/");
		TakesScreenshot flipkart= (TakesScreenshot)driver;
		File source1=flipkart.getScreenshotAs(OutputType.FILE);
		File des1t=new File("C:\\Users\\nikhi\\Selenium_2\\takescreenshot\\src\\test\\java\\takescreenshot\\flipkart.png");
		FileHandler.copy(source1, des1t);
		driver.quit();*/
		
		/*driver.get("https://www.facebook.com/");
		WebElement form=driver.findElement(By.xpath("//button[@type='submit']/../.."));
		File source2=form.getScreenshotAs(OutputType.FILE);
		File dest2=new File("C:\\Users\\nikhi\\Selenium_2\\takescreenshot\\src\\test\\java\\takescreenshot\\face.png");
		FileHandler.copy(source2, dest2);
		driver.quit();*/

		driver.navigate().to("https://www.selenium.dev/");
		WebElement form1=driver.findElement(By.xpath("//*[local-name()='svg' and @id='Layer_1']"));
		
		File sour2=form1.getScreenshotAs(OutputType.FILE);
		File det2=new File("C:\\Users\\nikhi\\Selenium_2\\takescreenshot\\src\\test\\java\\takescreenshot\\face.png");
		FileHandler.copy(sour2, det2);
		driver.quit();
		
	}

}
