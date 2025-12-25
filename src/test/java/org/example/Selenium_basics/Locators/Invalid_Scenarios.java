package org.example.Selenium_basics.Locators;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.example.Selenium_basics.CommontoALL;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Invalid_Scenarios extends CommontoALL {

    @Test
    @Description("inavlid Scenarios")
    @Severity(SeverityLevel.BLOCKER)
    @Owner("Anil")
    public void Error() throws InterruptedException {


        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        Open_browser(driver,"https://app.vwo.com/#/login");
        Thread.sleep(1000);

        //findelement
        WebElement email_inpu=driver.findElement(By.id("login-username"));
        email_inpu.sendKeys("ansdhjksahdakjdh");


        WebElement passwd=driver.findElement(By.id("login-password"));
        passwd.sendKeys("admin@123");

        WebElement submit=driver.findElement(By.id("js-login-btn"));
        submit.click();
        Thread.sleep(5000);

        WebElement msg=driver.findElement(By.className("notification-box-description"));
        System.out.println(msg.getText());


        Assert.assertEquals(msg.getText(),"Your email, password, IP address or location did not match");
        Close_browser(driver);





    }

}
