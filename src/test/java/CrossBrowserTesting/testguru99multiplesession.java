package CrossBrowserTesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class testguru99multiplesession {
WebDriver driver;

@Test(priority = 1)
public void ExecuteSessionOne() {
	driver = new EdgeDriver();
	driver.get("https://demo.guru99.com/V4");
	driver.manage().window().maximize();
		
}

@Test(priority = 2)
public void ExecuteSessionTwo() {
	driver = new ChromeDriver();
	driver.get("https://demo.guru99.com/V4");
	driver.manage().window().maximize();
}

@Test(priority =3)
public void ExecuteSessionThree() {
	driver = new FirefoxDriver();
	driver.get("https://demo.guru99.com/V4");
	driver.manage().window().maximize();
		
}


}
