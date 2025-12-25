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



public class Example extends CommontoALL {



    @Test
    @Description("Validating test cases")
    @Owner("Anil")
    public void Exam(){


        WebDriver driver=new ChromeDriver();
        Open_browser(driver,"https://awesomeqa.com/hr/web/index.php/auth/login");
        driver.manage().window().maximize();

        Wait_time(2000);

        WebElement username=driver.findElement(By.xpath("//div[@class=\"oxd-form-row\"][1]/div/div[2]/input"));
        WebElement passwd=driver.findElement(By.xpath("//input[@name=\"password\"]"));
        WebElement button=driver.findElement(By.xpath("//button"));

        username.sendKeys("admin");
        passwd.sendKeys("Hacker@4321");
        button.click();

        Wait_time(1000);
        WebElement Heading=driver.findElement(By.xpath("//span[@class=\"oxd-topbar-header-breadcrumb\"]/h6"));
        String head=Heading.getText();
        Assert.assertEquals(head,"PIM");

        Close_browser(driver);





    }




}
