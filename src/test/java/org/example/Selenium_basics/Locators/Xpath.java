package org.example.Selenium_basics.Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath {


    public static void main(String[] args) {

        WebDriver driver=new ChromeDriver();
        driver.get("https://katalon-demo-cura.herokuapp.com/");

        WebElement element=driver.findElement(By.xpath("//a[@id=\"menu-toggle\"]"));
        element.click();


//        driver.get("https://demo.us.espocrm.com/");
//        driver.findElement(By.xpath("//input[@name='username']")).sendKeys("anilkumar");
//        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("anil@123");
//        driver.findElement(By.xpath("//button[@type='submit']")).click();



    }


}
