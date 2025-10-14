package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilites.Driver;

public class NVSignIn {
    public NVSignIn(){

        PageFactory.initElements(Driver.getDriver(), this);
    }

    @FindBy(id = "username" )
    public WebElement usernameInput;

    @FindBy(id = "password" )
    public WebElement passwordInput;

    @FindBy(xpath = "//input[@type='submit']" )
    public WebElement signInButton;


    public NVSignIn enterUsername(String username) {
        this.usernameInput.sendKeys(username);
        return this;
    }

    public NVSignIn enterPassword(String password) {
        this.passwordInput.sendKeys(password);
        return this;
    }

    public NVSignIn clickSign(){
        this.signInButton.click();
        return this;
    }
}