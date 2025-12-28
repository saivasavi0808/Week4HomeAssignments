package week4day2;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Myntra {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//intialize chromedriver
		ChromeDriver driver=new ChromeDriver();
		//load url
		 driver.get("https://www.myntra.com/");
		 //maximize window
		 driver.manage().window().maximize();
		 //search for bags
		 driver.findElement(By.xpath("//input[@class='desktop-searchBar']")).sendKeys("bags");
		 //click on search
		 driver.findElement(By.xpath("//span[@class='myntraweb-sprite desktop-iconSearch sprites-search']")).click();
		 //select men under gender
		 driver.findElement(By.xpath("(//label[@class='common-customRadio gender-label'])[1]")).click();
		 Thread.sleep(3000);
		 //select laptop bag under categories
		 driver.findElement(By.xpath("(//label[@class='common-customCheckbox vertical-filters-label'])[3]")).click();
		 Thread.sleep(7000);
		 //count the result
		 String s=driver.findElement(By.className("title-count")).getText();
		 System.out.println("no.of bags found:"+s);
		 //list of brandnames
		 //locate the brandnames
		 List<WebElement> Brandnames = driver.findElements(By.xpath("//h3[@class='product-brand']"));
		 System.out.println("size of barndnames list:"+Brandnames.size());
	  
		 List<String> list1=new ArrayList<String>();
			for (WebElement each : Brandnames) {
			
				String bn = each.getText();
				list1.add(bn);
			}
			
			System.out.println("list of brandnames:"+list1);
			//list of bagnames
			//locate bagnames
			List<WebElement> Bagnames = driver.findElements(By.xpath("//h4[@class='product-product']"));
			System.out.println("size of bagnames:"+Bagnames.size());
			
			List<String> list2=new ArrayList<String>();
			for (WebElement each : Bagnames) {
			
				String nn = each.getText();
				list2.add(nn);
			}
			
			System.out.println("list of bagnames:"+list2);

	}

}
