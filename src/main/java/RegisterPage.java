package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {

    WebDriver driver;

    @FindBy(id = "FirstName")
    private WebElement firstName;

    @FindBy(id = "LastName")
    private WebElement lastName;

    @FindBy(id = "Email")
    private WebElement email;

    @FindBy(id = "Password")
    private WebElement password;

    @FindBy(id = "ConfirmPassword")
    private WebElement confirmPassword;

    @FindBy(id = "register-button")
    private WebElement registerButton;

    @FindBy(xpath = "//div[contains(@class,'result') or contains(text(),'Your registration completed')]")
    private WebElement registerResult;

    @FindBy(css = ".ico-register")
    private WebElement registerLink;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickRegisterLink() {
        registerLink.click();
    }

    public void fillRegisterForm(String first, String last, String emailVal, String pass) {
        firstName.sendKeys(first);
        lastName.sendKeys(last);
        email.sendKeys(emailVal);
        password.sendKeys(pass);
        confirmPassword.sendKeys(pass);
    }

    public void clickRegisterButton() {
        registerButton.click();
    }

    public String getRegisterResult() {
        return registerResult.getText();
    }
}