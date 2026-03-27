package pages;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CheckoutPage {

    WebDriver driver;

    @FindBy(id = "BillingNewAddress_FirstName")
    private WebElement firstName;

    @FindBy(id = "BillingNewAddress_LastName")
    private WebElement lastName;

    @FindBy(id = "BillingNewAddress_Email")
    private WebElement email;

    @FindBy(id = "BillingNewAddress_Company")
    private WebElement company;

    @FindBy(id = "BillingNewAddress_CountryId")
    private WebElement country;

    @FindBy(id = "BillingNewAddress_City")
    private WebElement city;

    @FindBy(id = "BillingNewAddress_Address1")
    private WebElement address1;

    @FindBy(id = "BillingNewAddress_ZipPostalCode")
    private WebElement zipCode;

    @FindBy(id = "BillingNewAddress_PhoneNumber")
    private WebElement phone;

    @FindBy(css = "input[onclick='Billing.save()']")
    private WebElement billingContinue;

    @FindBy(css = "input[onclick='Shipping.save()']")
    private WebElement shippingContinue;

    @FindBy(css = "input[onclick='ShippingMethod.save()']")
    private WebElement shippingMethodContinue;

    @FindBy(id = "paymentmethod_2")
    private WebElement creditCardOption;

    @FindBy(css = "input[onclick='PaymentMethod.save()']")
    private WebElement paymentMethodContinue;

    @FindBy(id = "CardholderName")
    private WebElement cardHolderName;

    @FindBy(id = "CardNumber")
    private WebElement cardNumber;

    @FindBy(css = "select[name='ExpireMonth']")
    private WebElement expireMonth;

    @FindBy(css = "select[name='ExpireYear']")
    private WebElement expireYear;

    @FindBy(id = "CardCode")
    private WebElement cardCode;

    @FindBy(css = "input[onclick='PaymentInfo.save()']")
    private WebElement paymentInfoContinue;

    @FindBy(css = "input[onclick='ConfirmOrder.save()']")
    private WebElement confirmOrderButton;

    @FindBy(css = ".title strong")
    private WebElement confirmationMessage;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void selectNewAddress() {
        try {
            new Select(driver.findElement(
                    org.openqa.selenium.By.id("billing-address-select")))
                    .selectByVisibleText("New Address");
        } catch (Exception e) {}
    }

    public void fillBillingAddress(String first, String last, String emailVal,
                                   String comp, String countryVal, String cityVal,
                                   String addr, String zip, String phoneVal) {
        firstName.clear();
        firstName.sendKeys(first);
        lastName.clear();
        lastName.sendKeys(last);
        email.clear();
        email.sendKeys(emailVal);
        company.sendKeys(comp);
        new Select(country).selectByVisibleText(countryVal);
        city.sendKeys(cityVal);
        address1.sendKeys(addr);
        zipCode.sendKeys(zip);
        phone.sendKeys(phoneVal);
    }

    public void clickBillingContinue() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(billingContinue));
        billingContinue.click();
    }

    public void clickShippingContinue() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(shippingContinue));
        shippingContinue.click();
    }

    public void clickShippingMethodContinue() {
        try { Thread.sleep(2000); } catch (Exception e) {}
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(shippingMethodContinue));
        shippingMethodContinue.click();
    }

    public void selectCreditCard() {
        try { Thread.sleep(2000); } catch (Exception e) {}
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(creditCardOption));
        creditCardOption.click();
    }

    public void clickPaymentMethodContinue() {
        paymentMethodContinue.click();
    }

    public void fillPaymentInfo(String name, String number, String month,
                                String year, String code) {
        try { Thread.sleep(2000); } catch (Exception e) {}
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(expireMonth));
        new Select(expireMonth).selectByValue(month);
        new Select(expireYear).selectByValue(year);
        cardHolderName.sendKeys(name);
        cardNumber.sendKeys(number);
        cardCode.sendKeys(code);
    }

    public void clickPaymentInfoContinue() {
        paymentInfoContinue.click();
    }

    public void clickConfirmOrder() {
        try { Thread.sleep(2000); } catch (Exception e) {}
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(confirmOrderButton));
        confirmOrderButton.click();
    }

    public String getConfirmationMessage() {
        return confirmationMessage.getText();
    }
}