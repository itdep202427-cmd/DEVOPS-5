package com.example.selenium;

import static org.junit.Assert.assertEquals;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AdditionTest {

    @Test
    public void testAddition() {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        // Open HTML file directly (NO Tomcat)
        driver.get("file:///C:/Users/5023130/addition-webapp/src/main/webapp/index.html");

        driver.findElement(By.id("num1")).sendKeys("10");
        driver.findElement(By.id("num2")).sendKeys("20");
        driver.findElement(By.tagName("button")).click();

        String result = driver.findElement(By.id("result")).getText();

        assertEquals("Result: 30", result);

        driver.quit();
    }
}