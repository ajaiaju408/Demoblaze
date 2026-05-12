package com.runner;

import com.baseclass.BaseClass;
import com.pageobjectmanager.PageObjectManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import javax.lang.model.element.Element;
import java.time.Duration;

public class Runner extends BaseClass {
    public static void main(String[] args) throws InterruptedException {
        launchBrowser(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("browser"));
        launchUrl(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("url"));
        PageObjectManager.getPageObjectManager().getLoginPage().validLogin();
        screenshot(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("screenshot"));
        PageObjectManager.getPageObjectManager().getSearchProduct().searchProduct();
        PageObjectManager.getPageObjectManager().getCheckOutPage().checkOut();
        screenshot(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("screenshot"));
        PageObjectManager.getPageObjectManager().getAddressPage().addressPage();
    }
}