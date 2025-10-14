package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilites.Driver;

public class AWLoginPage {
    public AWLoginPage(){
        PageFactory.initElements(Driver.getDriver(), this);
    }

  public   @FindBy(xpath = "//input[@name='email']")
    WebElement emailAddress;
   public @FindBy(xpath = "//input[@name='password']")
    WebElement password;
    @FindBy(xpath = "//input[@type='submit']")
    WebElement login;

    @FindBy(xpath = "//div[@class='alert alert-danger alert-dismissible' and contains(text(),' Warning: No match for E-Mail Address and/or Password.')]")
  public WebElement loginError;

    public AWLoginPage enterLogEamil(String emailAddress){
        this.emailAddress.sendKeys(emailAddress);
        return this;
    }

    public AWLoginPage enterLogPassword(String password){
        this.password.sendKeys(password);
        return this;
    }

    public AWLoginPage clickLogin() throws InterruptedException {
        Thread.sleep(4000);
        login.click();

        return this;
    }





}
