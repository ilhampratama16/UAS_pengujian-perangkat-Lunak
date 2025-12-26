package com.praktikum.testing.otomation;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProductPage {
    WebDriver driver;
    WebDriverWait wait;

    // Kita pilih Monitor ASUS (Biar beda variasi itemnya)
    By itemLink = By.linkText("ASUS Full HD");
    By btnAddCart = By.xpath("//a[text()='Add to cart']");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void selectItem() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(itemLink)).click();
    }

    public void addToCart() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(btnAddCart)).click();
    }

    public void acceptAlert() {
        try {
            wait.until(ExpectedConditions.alertIsPresent());
            Alert alert = driver.switchTo().alert();
            alert.accept();
        } catch (Exception e) {
            System.out.println("No alert appeared.");
        }
    }
}