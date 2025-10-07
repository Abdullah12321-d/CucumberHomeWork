package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilites.Driver;

public class RegisterPage {

    public RegisterPage (){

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

    public SuccessPage enterfirstname(String firstname){

        firstName.sendKeys(firstname);
        return new SuccessPage();
    }

public SuccessPage RegisterVailedData(String lastname){
        lastName.sendKeys(lastname);
        return new SuccessPage();
    }

public SuccessPage enteremail(String email){
        emailInput.sendKeys(email);
        return new SuccessPage();
    }

public SuccessPage entertelephone(String telephone){
        telephoneInput.sendKeys(telephone);
        return new SuccessPage();
    }

public SuccessPage enterpassword(String password){
        passwordInput.sendKeys(password);
        return new SuccessPage();
    }

public SuccessPage passworDconfirm(String passwordD){
        passwordconfirm.sendKeys(passwordD);
        return new SuccessPage();
    }




}
