package org.example.Selenium_basics.Example_02;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Close_vs_Quit {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://google.com");

        //close will close the current tab
       // driver.close();

        driver.quit();
        //close the webdriver session and all the tabs including browser
    }
}
