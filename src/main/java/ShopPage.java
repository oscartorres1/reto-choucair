package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ShopPage {

    WebDriver driver;

    @FindBy(css = ".ico-cart")
    private WebElement cartLink;

    @FindBy(xpath = "//ul[@class='top-menu']//a[contains(text(),'Computers')]")
    private WebElement computersMenu;

    @FindBy(xpath = "//ul[@class='top-menu']//a[contains(text(),'Desktops')]")
    private WebElement desktopsMenu;

    @FindBy(xpath = "(//div[@class='product-item']//h2[@class='product-title']/a)[1]")
    private WebElement firstProduct;

    @FindBy(css = "input[value='Add to cart']")
    private WebElement addToCartButton;

    @FindBy(css = "input.checkout-button")
    private WebElement checkoutButton;

    @FindBy(id = "termsofservice")
    private WebElement termsCheckbox;

    public ShopPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickComputers() {
        Actions actions = new Actions(driver);
        actions.moveToElement(computersMenu).perform();
    }

    public void clickDesktops() {
        try { Thread.sleep(1000); } catch (Exception e) {}
        Actions actions = new Actions(driver);
        actions.moveToElement(computersMenu).perform();
        try { Thread.sleep(1000); } catch (Exception e) {}
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", desktopsMenu);
    }

    public void clickFirstProduct() {
        firstProduct.click();
    }

    public void clickAddToCart() {
        addToCartButton.click();
    }

    public void clickCartLink() {
        cartLink.click();
    }

    public void acceptTermsAndCheckout() {
        try {
            termsCheckbox.click();
        } catch (Exception e) {}
        try { Thread.sleep(1000); } catch (Exception e) {}
        checkoutButton.click();
    }

    public void clickCheckout() {
        checkoutButton.click();
    }
}