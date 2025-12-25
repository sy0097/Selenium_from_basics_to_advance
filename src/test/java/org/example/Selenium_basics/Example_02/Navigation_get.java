package org.example.Selenium_basics.Example_02;

import io.qameta.allure.Description;
import io.qameta.allure.Link;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class Navigation_get {

    @Test
    @Description
    @Link
    public void test(){

        WebDriver driver=new ChromeDriver();
        driver.get("https://google.com");
        
        
        driver.navigate().to("https://bing.com");
        driver.navigate().back();
        driver.navigate().refresh();
        driver.navigate().forward();
    }
}
