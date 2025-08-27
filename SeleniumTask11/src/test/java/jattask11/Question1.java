package jattask11;

		import java.util.Iterator;
		import java.util.Set;

		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

		public class Question1 {

			public static void main(String[] args) throws InterruptedException {
				
				WebDriver driver=new ChromeDriver();
				
				driver.manage().window().maximize();
				
				driver.get("https://the-internet.herokuapp.com/windows");
				
				driver.findElement(By.xpath("//a[text()='Click Here']")).click();
				Thread.sleep(3000);
				
				Set<String> tabid = driver.getWindowHandles();
				
				Iterator<String> tab= tabid.iterator();
				
				String tab1= tab.next();
				String tab2= tab.next();
				
				driver.switchTo().window(tab2);
				
				WebElement window2=driver.findElement(By.xpath("//h3[text()='New Window']"));
				
			    String actualtext=window2.getText();
				
				String expectedtext="New Window";
				
				if(actualtext.equals(expectedtext)) {
					System.out.println("Text written in window2 is = " +expectedtext);
				}else {
					System.out.println("text mismatch");	
				}
				
				driver.close();
				
				driver.switchTo().window(tab1);
				
				String window1=driver.getTitle();
				System.out.println(driver.getTitle());
				
				System.out.println("we can verify current window is active by getting the title of the page"
						+ " Title of the current page is "+ window1);
				
				Thread.sleep(5000);
				driver.quit();
				
				
			}

		}