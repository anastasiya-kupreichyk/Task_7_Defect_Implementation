package com.example.task7.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void openWordPressHosting() {
        driver.get("https://www.inmotionhosting.com/wordpress-hosting");
    }

    public boolean isWordPressMenuHighlighted() {
        String classAttr = driver.findElement(
                By.xpath("//a[contains(@href,'wordpress-hosting')]")
        ).getAttribute("class");

        System.out.println("Menu class: " + classAttr);

        return classAttr != null && (classAttr.contains("active") || classAttr.contains("current"));
    }
}
