package org.example.Selenium_basics.Example_02;

import io.qameta.allure.Description;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import java.io.File;

public class Add_Extension {

        @Description("option class")
        @Test
        public void Option() throws InterruptedException {

            ChromeOptions chromeOptions=new ChromeOptions();
            chromeOptions.addArguments("--incognito");

            File file=new File("src/test/java/org/example/Selenium_basics/Example_02");

            chromeOptions.addExtensions(file);
            WebDriver driver=new ChromeDriver(chromeOptions);
            driver.get("https://youtu.be/eZxkoqyN0EU?si=e0vccJP_6dqJf8CZ");


            Thread.sleep(5000);
            driver.quit();

        }
}
