package pages;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilites.Driver;

public class AWAccountPage {
    public AWAccountPage(){

        PageFactory.initElements(Driver.getDriver(), this);
    }
    @FindBy(xpath = "//*[@id='content']/h2[1]")
    private WebElement myAccountHeader;
    @FindBy(xpath = "//a[@class='list-group-item' and contains(text(), 'Edit Account')]")
    private WebElement navEditAccont;
    @FindBy(xpath = "//a[@class='list-group-item' and contains(text(),'Password')]")
    private WebElement password;
    @FindBy(xpath = "//a[@class='list-group-item'][13]")
    private WebElement logOut;


    public AWEditAccountPage editaccont() throws InterruptedException {
        Thread.sleep(5000);
        navEditAccont.click();
        return new AWEditAccountPage();

    }
    public AWPasswordPage navPassword() throws InterruptedException {
        Thread.sleep(5000);
        password.click();
        return new AWPasswordPage();
    }

    public AWAccountPage assertMyAccount() {
        Assert.assertEquals("My Account", myAccountHeader.getText());
        return new AWAccountPage();
    }
    public AWLogoutPage logOutClick() throws InterruptedException {
        Thread.sleep(3000);
        logOut.click();
        return new AWLogoutPage();
    }


}
