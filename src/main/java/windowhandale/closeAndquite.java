package windowhandale;

import org.openqa.selenium.chrome.ChromeDriver;

public class closeAndquite {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 
		ChromeDriver driver = new ChromeDriver();
//	driver.manage().window().maximize();
       driver.get("https://www.flipkart.com/");
       System.out.println("Title is:" +driver.getTitle());
       
       driver.close();
		
//		driver.quit();
	

		

	}

}
