package com.example;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class GoogleSignin {
    public static void main(String args[]) throws InterruptedException
    {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage");
        WebDriver driver = new ChromeDriver(options);

        driver.get("https://google.com");
        Thread.sleep(1000);
        WebElement Slink = driver.findElement(By.linkText("Sign in"));
        Slink.click();

        WebElement Email = driver.findElement(By.id("identifierId"));
        Email.sendKeys("test@gmail.com");

        System.out.println("Successfully entered email! Title: " + driver.getTitle());
        Thread.sleep(1000);
        driver.quit();
    }
}
