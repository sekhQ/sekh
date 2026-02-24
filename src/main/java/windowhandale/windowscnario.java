package windowhandale;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.reactivex.rxjava3.functions.Action;

public class windowscnario {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		ChromeDriver    driver =new ChromeDriver();
		driver.manage().window().maximize();
		String str=driver.getWindowHandle();
		
		driver.get("https://www.flipkart.com/oppo-k14x-5g-6500mah-45w-supervooc-charger-ai-prism-violet-128-gb/p/itmdcac5ae642971?pid=MOBHJQQ4XFNJUHGW&lid=LSTMOBHJQQ4XFNJUHGWGZGIGT&marketplace=FLIPKART&q=mobile&store=tyy%2F4io&srno=s_1_1&otracker=search&otracker1=search&fm=organic&iid=en_ia_fWF9EUjJJNKRAnvECTwDyP3rkDNlxDUq64aA57DNgyDXH-60FEfv8V_Kbmhw28j1-hqzzlXgCKCf0tx2SwU0Lqp3nUBlQeeazI_xhu1k%3D&ppt=hp&ppn=homepage&ssid=70c2ozuk9s0000001770733997187&qH=532c28d5412dd75b");
//		Thread.sleep(30000); //wait
//		//Synchronization
//  	By url=By.name("user_name");
//		
//		WebElement searchElement=driver.findElement(url);
//		searchElement.sendKeys("admin");
//		
//		By webpassword=By.name("user_password");
//		WebElement password=driver.findElement(webpassword);
//		password.sendKeys("admin");
//		
//		By obj=By.xpath("//input[@type='submit']");
//		WebElement weblogin=driver.findElement(obj);
//		weblogin.click();
//		
//		Actions act=new Actions(driver);
//		act.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/info.PNG']"))).build().perform();
//		driver.findElement(By.linkText("Feedback")).click();
//		
//		Set<String>handlevalue=driver.getWindowHandles();
//		
//		for(String handle :handlevalue) {
//			driver.switchTo().window(handle);
//			
//			System.out.println(handle);
//			
		}
		
		
		
		
	}


