package com.example.locators;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ForgotPasswordLocators {
    @FindBy(xpath = "//h6[normalize-space()='Reset Password']")
    public WebElement ForgotPasswordTitle;
}
