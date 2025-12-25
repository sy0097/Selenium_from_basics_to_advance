package org.example.Selenium_basics.Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Partial_vs_Link {


    public static void main(String[] args) throws InterruptedException {


        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://app.vwo.com/#/login");

//        WebElement Partial=driver.findElement(By.partialLinkText("trial"));
//        Partial.click();
//        Thread.sleep(2000);


        WebElement Linktext=driver.findElement(By.linkText("Start a free trial"));
        Linktext.click();
        Thread.sleep(2000);
        driver.close();



    }
}
