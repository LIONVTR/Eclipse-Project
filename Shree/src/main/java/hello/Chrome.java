package hello;

import org.openqa.selenium.chrome.ChromeDriver;

public class Chrome {
	
	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		
			ChromeDriver driver = new ChromeDriver();
			
			driver.get("https://www.google.com//");
			
			driver.findElementByClassName("M6CB1c yZqNl").click();
			
			driver.findElementByName("APjFqb").sendKeys("Ramesh");
			
	}

}
