package com.pageobjectmodel;

import com.baseclass.BaseClass;
import com.interfaceelements.SearchProductInterfaceElements;
import com.pageobjectmanager.PageObjectManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;

public class SearchProductPage extends BaseClass implements SearchProductInterfaceElements {

    @FindBy(xpath = laptop_xpath)
    private static WebElement laptop;

    @FindBy(linkText = variation_linkText)
    private static WebElement variation;

    @FindBy(xpath = add_to_cart_xpath)
    private static WebElement addToCart;

    public SearchProductPage () {
        PageFactory.initElements(driver, this);
    }

    public static void searchProduct() throws InterruptedException {
        clickOnElement(laptop);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
        clickOnElement(variation);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
        clickOnElement(addToCart);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
        handleAlert("accept");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
    }
}