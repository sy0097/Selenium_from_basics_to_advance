package org.example.Selenium_basics.Locators;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.example.Selenium_basics.CommontoALL;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Katalon extends CommontoALL {


    @Test
    @Description("Validating test cases")
    @Owner("Anil")
    public void Appoint(){


        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        Open_browser(driver,"https://katalon-demo-cura.herokuapp.com/");


        WebElement appointbutton=driver.findElement(By.xpath("//a[contains(text(),\"Make Appointment\")]"));
        appointbutton.click();

        Wait_time(1000);
        WebElement username=driver.findElement(By.xpath("//input[@value=\"John Doe\"]"));
        WebElement username1=driver.findElement(By.xpath("//input[contains(@id,\"xt-username\")]"));
        username1.sendKeys("John Doe");


        Wait_time(1000);
        WebElement passwd1=driver.findElement(By.xpath("//input[@id=\"txt-password\"]"));
        passwd1.sendKeys("ThisIsNotAPassword");

        Wait_time(1000);
        WebElement button=driver.findElement(By.xpath("//button[text()=\"Login\"]"));
        button.click();

        WebElement txt=driver.findElement(By.xpath("//h2[text()=\"Make Appointment\"]"));
        String head=txt.getText();

        Assert.assertEquals(head,"Make Appointment");
        Assert.assertTrue(txt.isDisplayed());
        Close_browser(driver);


    }
}
