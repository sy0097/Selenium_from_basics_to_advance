package org.example.Selenium_basics.Locators;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.example.Selenium_basics.CommontoALL;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class VWO extends CommontoALL{



    @Test
    @Description("Mini Project")
    @Severity(SeverityLevel.NORMAL)
    public void Mini(){


        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        Open_browser(driver,"https://app.vwo.com/#/login");

        WebElement start=driver.findElement(By.linkText("Start a free trial"));
        start.click();

        Assert.assertTrue(driver.getCurrentUrl().contains("free-trial"));

        WebElement Input=driver.findElement(By.id("page-v1-step1-email"));
        Input.sendKeys("abc");

        WebElement check=driver.findElement(By.name("gdpr_consent_checkbox"));
        check.click();

        WebElement button1=driver.findElement(By.tagName("button"));
        button1.click();
        Wait_time(2000);

        WebElement txt=driver.findElement(By.className("invalid-reason"));
        Assert.assertEquals(txt.getText(),"The email address you entered is incorrect.");
        Close_browser(driver);


    }
}
