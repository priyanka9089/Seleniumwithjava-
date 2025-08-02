package evaluationM;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlightBooking {

	public static void main(String[] args) throws IOException {
	
		WebDriver driver =  new ChromeDriver();
	
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//------------------Task 1 validate  the title---------------------------------	
		//Launch website 
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		 
		//fetch and print title
		String Title= driver.getTitle();
		System.out.println(Title);

		//validate the title
		System.out.println("is title correct: "+Title.equals("Practice Page"));
		
		//-----------------Task 2 Radio button-------------------------------------
		
	    WebElement Button =	driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1"));
		
	    System.out.println("is Button selected :" +Button.isSelected());
		
		Button.click(); // click on radio button
		
		System.out.println("is button selected :"+ Button.isSelected());
		
		//----------------Task 3 Dropdown -------------------------------------------
	
		//WebElement DepartureCity= driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")) ;
			
		//Select DC= new Select(DepartureCity);        THERE IS NO SELECT USED IN DROPDOWN ITS AN INPUT
		//DC.selectByVisibleText("Delhi (DEL)");        
		
		//Second method 
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).sendKeys("delhi");
		
		driver.findElement(By.id("ctl00_mainContent_ddl_destinationStation1_CTXT")).sendKeys("Beng");
		
		
		//--------------task 5 check box---------------------------
		
		WebElement CheckBox= driver.findElement(By.xpath("//input[@name='ctl00$mainContent$chk_SeniorCitizenDiscount']"));
		
		System.out.println("is checkbox selected: "+CheckBox.isSelected());
		
		CheckBox.click();
		
		System.out.println("is checkbox selected : "+ CheckBox.isSelected());
		
		//---------------Task 6 select age--------------------
		
	//	WebElement drpdown= driver.findElement(By.xpath("//div[@id='divpaxinfo']"));
		
	//	Select dropdown = new Select(drpdown);
		//dropdown.selectByValue("3 adult");
		
		//--------------Task 9 --click search----------------------------
		
		WebElement search = driver.findElement(By.id("ctl00_mainContent_btn_FindFlights"));
		search.click();
		
		//---------------------------Task 10 screenshot------------------------
		
		TakesScreenshot ts= (TakesScreenshot)driver;
		
		File sourcefile= ts.getScreenshotAs(OutputType.FILE);
		File targetfile= new File("C:\\Users\\Sonu Kushwaha\\OneDrive\\Desktop\\Youtube chennel\\Aman samanta\\flight_search.png");
		
		
		FileUtils.copyFile(sourcefile, targetfile);
		
		
		
		
		
		
		
		
	}

}
