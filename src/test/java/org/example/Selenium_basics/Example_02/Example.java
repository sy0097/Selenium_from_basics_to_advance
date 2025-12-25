package org.example.Selenium_basics.Example_02;

import org.openqa.selenium.chrome.ChromeDriver;

public class Example {

    public static ChromeDriver chromeDriver=new ChromeDriver();

    public static void main(String[] args) {

        chromeDriver.get("https://www.google.com");
    }
}
