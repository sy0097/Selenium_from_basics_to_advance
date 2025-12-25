package org.example.Selenium_basics.Example_02;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.lang.Thread.*;

import static java.lang.Thread.sleep;

public class Example_03 {


    @Test
    public void Maximize() throws InterruptedException {

        WebDriver driver=new ChromeDriver();
        driver.get("https://google.com");
        driver.manage().window().maximize();;
        Thread.sleep(5000);
        Assert.assertEquals(driver.getTitle(),"Google");
        driver.quit();

    }
}
