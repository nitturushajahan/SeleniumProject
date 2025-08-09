package com.cucumebr.BaseTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.cucumber.utils.constants;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest 
{

public static WebDriver driver;
public static Properties prop;
	
  public BaseTest() throws IOException{
	  
	   prop= new Properties();
	   FileInputStream fis= new FileInputStream(System.getProperty("user.dir") +"\\src\\test\\java\\config\\config.properties");	   
	   prop.load(fis);
	
}
  
  public static void inilisebrowser() {
	  
	String applicationurl=  prop.getProperty("browser-name");
	if(applicationurl.equalsIgnoreCase("chrome")) {
		 WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
	}
	else {
		System.out.println("not defined other browsers");
	}
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(constants.implicit_load_timeout, TimeUnit.SECONDS);
	
	

}
}