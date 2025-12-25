package org.example.Selenium_basics.Example_02;

import io.qameta.allure.Description;
import io.qameta.allure.Link;
import org.example.Selenium_basics.CommontoALL;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Example_04 extends CommontoALL {


    @Test
    @Description("TC_01 Verify Test case presents")
    @Link
    public void test(){

        WebDriver driver=new ChromeDriver();
        Open_browser(driver,"https://katalon-demo-cura.herokuapp.com");
        if(driver.getPageSource().contains("CURA Healthcare Service")) {
            System.out.println("test case passed");
            Assert.assertTrue(true);
        }else {
            System.out.println("test case failed");
            Assert.assertTrue(false);
        }

        Close_browser(driver);
    }

}
