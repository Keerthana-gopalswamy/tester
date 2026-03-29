package demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class tester {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
driver.get("https://shakthi.webman.in/Home/member_login");

	}

}
