package pages;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilites.Driver;

public class AWSuccessPage {
    public AWSuccessPage(){
        PageFactory.initElements(Driver.getDriver(), this);
    }







    @FindBy(xpath = "//div[@id='content']  //*[contains(text(), 'Congratulations! Your new account has been successfully created!')]")
    private WebElement alertSuccess;

 @FindBy(xpath = "//div[@id='account-account']  //*[contains(text(), ' Success: Your account has been successfully updated.')]")
    private WebElement alertUpdatedSuccess;

@FindBy(xpath = "//div[@id='account-account']  //*[contains(text(), ' Success: Your password has been successfully updated.')]")
    private WebElement alertUpdatedPassword;

@FindBy(xpath = "//div[@id='logo']//a")
    private WebElement homePageButton;






    public AWSuccessPage assrtsuccess() throws InterruptedException {
        Assert.assertEquals ("Congratulations! Your new account has been successfully created!", alertSuccess.getText());
        System.out.println("Congratulations");
        Thread.sleep(1000);
        return this;

    }

    public AWSuccessPage assrtUpdated() throws InterruptedException {
        Assert.assertEquals ("Success: Your account has been successfully updated.", alertUpdatedSuccess.getText());
        System.out.println("Email successfully updated");
        Thread.sleep(1000);
        return this;

    }
public AWSuccessPage assrtUpdatedPassword() throws InterruptedException {
        Assert.assertEquals ("Success: Your password has been successfully updated.", alertUpdatedPassword.getText());
        System.out.println("Password successfully updated");
        Thread.sleep(1000);
        return this;

    }



public AWHomePage navHomePage() throws InterruptedException {
    Thread.sleep(1000);
        homePageButton.click();
        return new AWHomePage();

    }




}
