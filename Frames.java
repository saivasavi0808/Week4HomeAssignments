package week4day2;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 ChromeDriver driver=new ChromeDriver();
 driver.get("https://www.w3schools.com/js/tryit.asp?filename=tryjs_confirm");
 driver.manage().window().maximize();
 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	//switch the frame
	driver.switchTo().frame(0);//index starts  from 0
	//click
	driver.findElement(By.xpath("//button[text()='Try it']")).click();
	//switch to alert
	Alert alert = driver.switchTo().alert();
	//accept the alert
	alert.accept();
	//locate the result after accepting the alert
	String s=driver.findElement(By.xpath("//p[text()='You pressed OK!']")).getText();
	System.out.println(s);
	}

}
