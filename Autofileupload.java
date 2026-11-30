package com.example;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Autofileupload {
    public static void main(String args[]){


          WebDriver driver=new ChromeDriver();

          driver.get("https://ganeshsadagopan.github.io/Selenium_practice/");

driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

          WebElement rlink=driver.findElement(By.linkText("Register here"));
          rlink.click();

          WebElement file=driver.findElement(By.id("reg-file"));
          file.sendKeys("C:\\Users\\CSE Lab 1\\Documents\\barchat.pdf"); 

    }
    
}
