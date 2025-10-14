package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilites.Driver;

public class AWHomePage {

    public AWHomePage(){
        PageFactory.initElements(Driver.getDriver(), this);
    }

    @FindBy(xpath = "//*[@id=\"top-links\"]/ul/li[2]/ul/li[1]/a")
    private WebElement register;

 @FindBy(xpath = "//*[@id=\"top-links\"]/ul/li[2]/ul/li[2]/a")
    private WebElement login;

@FindBy(xpath = "//span[@class='hidden-xs hidden-sm hidden-md' and contains(text(), 'My Account')]")
    private WebElement myAccount;

@FindBy(xpath = "//input[@name='search']")
    private WebElement search;

@FindBy(xpath = "//*[@id='search']//button")
    private WebElement searchButton;

@FindBy(xpath = "//*[@id='top-links']/ul/li[2]/ul/li[1]/a")
    private WebElement navMyAccount;


    public AWHomePage myAccount() throws InterruptedException {
        Thread.sleep(1000);
        myAccount.click();

        return new AWHomePage();
    }

    public AWRegisterPage register() throws InterruptedException {
        Thread.sleep(1000);
        register.click();

        return new AWRegisterPage();
    }
public AWLoginPage loginClick() throws InterruptedException {
        Thread.sleep(1000);
        login.click();

        return new AWLoginPage();
    }

public AWSearchiPhonePage searchiPhonePage(String search) throws InterruptedException {
        Thread.sleep(1000);
    this.search.sendKeys(search);
    this.searchButton.click();

        return new AWSearchiPhonePage();
    }
    public AWAccountPage accountPageNav() {
        navMyAccount.click();

        return new AWAccountPage();
    }




}
