package org.example.Selenium_basics.Example_02;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Driver_change {

    public static void main(String[] args) {

        WebDriver driver=new ChromeDriver();
        driver=new EdgeDriver();

    }
}
