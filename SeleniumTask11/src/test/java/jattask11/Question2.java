package jattask11;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Question2 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/nested_frames");
		
		driver.manage().window().maximize();
		
		WebElement topframe=driver.findElement(By.xpath("//frame[@name='frame-top']"));
		
		driver.switchTo().frame(topframe);
		
		
		List<WebElement> frame1= driver.findElements(By.tagName("frame"));
		
		System.out.println(frame1.size());
		
		int actualresult = 3 ;
		
		int expectedresult = frame1.size();
		
		
		if (actualresult==expectedresult) {
			System.out.println("It is verified that number of frames is "+ expectedresult);
		}else { System.out.println("It is not verified");
		}
		
		Thread.sleep(2000);
		
		WebElement leftframe=driver.findElement(By.xpath("//frame[@name='frame-left']"));
		
		driver.switchTo().frame(leftframe);
		
		WebElement left1 = driver.findElement(By.xpath("//body"));
		
		String left2=left1.getText();
		
		System.out.println("thus it is verified that left frame is active by extracting the text "+ "'"+left2+"'");
        Thread.sleep(2000);
        
        driver.switchTo().parentFrame();
		
		WebElement middleframe=driver.findElement(By.xpath("//frame[@src='/frame_middle']"));
		
		driver.switchTo().frame(middleframe);
		
		WebElement middle1 = driver.findElement(By.xpath("//div"));
		
		String middle2=middle1.getText();
		
		System.out.println("thus it is verified that middle frame is active by extracting the text "+"'"+middle2+"'");
	    Thread.sleep(2000);
	    
		driver.switchTo().parentFrame();
		
		WebElement right= driver.findElement(By.xpath("//frame[@src='/frame_right']"));
		
		driver.switchTo().frame(right);
		
		WebElement right1= driver.findElement(By.xpath("//body"));
		
		String right2=right1.getText();
		
		System.out.println("thus it is verified that right frame is active by extracting the text "+"'"+right2+"'");
	    Thread.sleep(2000);
	    
	    driver.switchTo().defaultContent();
	    
	    WebElement bottom= driver.findElement(By.xpath("//frame[@src='/frame_bottom']"));
	    
	    driver.switchTo().frame(bottom);
	    
	    WebElement bottom1= driver.findElement(By.xpath("//body"));
	    
	    String bottom2=bottom1.getText();
	    
	    System.out.println("thus it is verified that bottom frame is active by extracting the text "+"'"+bottom2+"'");
	    Thread.sleep(2000); 
	    
	    driver.switchTo().defaultContent();
	    
	    
	    
	    //driver.switchTo().frame(topframe);
	    
	    //WebElement pgtitle=driver.findElement(By.xpath("//h3"));
	    
	    //String pagetitle = driver.findElement(By.xpath("//h3")).getText();
	    
	   //String pagetitle=driver.getTitle();
	    
	   System.out.println(driver.getTitle());
	    

	    //String expectedtitle="Frames";
	    
	    /*if (pagetitle.equals("Frames")) {
	    	System.out.println("Page title is verified as "+pagetitle);	    	
	    }else {
	    	System.out.println("page title is not verified");
	    }*/
	    
	 
		Thread.sleep(2000);		
		driver.quit();
		

	}

}
