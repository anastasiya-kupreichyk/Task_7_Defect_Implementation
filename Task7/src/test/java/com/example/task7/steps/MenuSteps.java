package com.example.task7.steps;


import com.example.task7.BaseTest;
import com.example.task7.pages.HomePage;
import io.cucumber.java.en.*;
import org.junit.Assert;

public class MenuSteps extends BaseTest {

    HomePage homePage;

    @Given("user opens WordPress Hosting page")
    public void user_opens_wordpress_hosting_page() {
        homePage = new HomePage(driver);
        homePage.openWordPressHosting();
    }

    @Then("WordPress menu item should be highlighted")
    public void wordpress_menu_item_should_be_highlighted() {
        Assert.assertTrue(
                "Menu item should be highlighted, but it is not",
                homePage.isWordPressMenuHighlighted()
        );
    }
}
