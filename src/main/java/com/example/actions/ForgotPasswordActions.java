package com.example.actions;

import com.example.helpers.HelperClass;
import com.example.locators.ForgotPasswordLocators;
import org.openqa.selenium.support.PageFactory;

public class ForgotPasswordActions {

    ForgotPasswordLocators forgotPasswordLocators = null;

    public ForgotPasswordActions() {

        this.forgotPasswordLocators = new ForgotPasswordLocators();

        PageFactory.initElements(HelperClass.getDriver(),forgotPasswordLocators);
    }


    // Get the Heading of Forgot Password page

    public String getForgetPasswordPageText() {

        return forgotPasswordLocators.ForgotPasswordTitle.getText();
    }

}
