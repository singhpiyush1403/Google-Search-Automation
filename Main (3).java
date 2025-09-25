
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice1 {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://Google.com");
		Thread.sleep(5000);
		
       WebElement Search =  driver.findElement(By.xpath("//textarea[@jsname='yZiJbe']"));
       Search.click();
		  
       Search.sendKeys("Piyush Singh ",Keys.ENTER);
		
       Thread.sleep(5000);
	  System.out.println("Program Finished");
	  driver.close();
	  
	}
	
}

