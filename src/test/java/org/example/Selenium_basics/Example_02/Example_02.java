package org.example.Selenium_basics.Example_02;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.example.Selenium_basics.Example_02.Example.chromeDriver;

public class Example_02 {

    public static void main(String[] args) {

        WebDriver driver=new ChromeDriver();
        driver.get("https://app.vwo.com");
        driver.getCurrentUrl();
        String title=driver.getTitle();
        System.out.println(title);
        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getPageSource());
        driver.quit();



    }
}
