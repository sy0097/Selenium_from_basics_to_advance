package org.example.Selenium_basics.Example_02;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class AssertJthatExample {

    @Test
    public void Assert(){

        WebDriver driver=new ChromeDriver();
        driver.get("https://google.com");

        Assert.assertEquals(driver.getCurrentUrl(),"https://www.google.com/");

        //assertjthat funcation
        assertThat(driver.getCurrentUrl()).isNotBlank().isNotNull().isEqualTo("https://www.google.com/");
        assertThat(driver.getCurrentUrl()).isNotBlank().isNotNull().isEqualTo("https://www.google.com/");
        driver.quit();
    }
}
