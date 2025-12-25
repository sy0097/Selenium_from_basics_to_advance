package org.example.Selenium_basics;

import org.openqa.selenium.WebDriver;

public class CommontoALL {


    public WebDriver driver;

    public void Open_browser(WebDriver driver, String url){

            driver.get(url);
            driver.manage().window().maximize();

    }

    public void Close_browser(WebDriver driver){

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        driver.quit();
    }


    public void Wait_time(int time){

        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
