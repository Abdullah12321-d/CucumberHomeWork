package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilites.Driver;

public class AWRegisterPage {

    public AWRegisterPage(){

        PageFactory.initElements(Driver.getDriver(), this);
    }

    @FindBy(id = "input-firstname")
    private WebElement firstName;

    @FindBy(id = "input-lastname")
    private WebElement lastName;

    @FindBy(id = "input-email")
    private WebElement emailInput;

    @FindBy(id = "input-telephone")
    private WebElement telephoneInput;

    @FindBy(id = "input-password")
    private WebElement passwordInput;

    @FindBy(id = "input-confirm")
    private WebElement passwordconfirm;

    @FindBy(xpath = "//input[@type='checkbox']")
    private WebElement checkbox;

    @FindBy(xpath = "//input[@type='submit']")
    private WebElement submit;





    public AWRegisterPage enterfirstname(String firstname) throws InterruptedException {

        firstName.sendKeys(firstname);
        Thread.sleep(1000);
        return  this;
    }

public AWRegisterPage enterlastname(String lastname) throws InterruptedException {
        lastName.sendKeys(lastname);
    Thread.sleep(1000);
        return  this;
    }

public AWRegisterPage enteremail(String email) throws InterruptedException {
        emailInput.sendKeys(email);
    Thread.sleep(1000);
        return  this;
    }

public AWRegisterPage entertelephone(String telephone) throws InterruptedException {
        telephoneInput.sendKeys(telephone);
    Thread.sleep(1000);
        return  this;
    }

public AWRegisterPage enterpassword(String password) throws InterruptedException {
        passwordInput.sendKeys(password);
    Thread.sleep(1000);
        return  this;
    }

public AWRegisterPage passworConfirm(String passwordD) throws InterruptedException {
        passwordconfirm.sendKeys(passwordD);
    Thread.sleep(1000);
        return  this;
    }

public AWRegisterPage checkbox() throws InterruptedException {
    checkbox.click();
    Thread.sleep(1000);
        return  this;
    }

public AWSuccessPage submit(){
    submit.click();
        return new AWSuccessPage();
    }




}
