package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.*;
import org.openqa.selenium.WebDriver;
import pages.*;

public class StepDefinitions {

    WebDriver driver;
    RegisterPage registerPage;
    LoginPage loginPage;
    ShopPage shopPage;
    CheckoutPage checkoutPage;

    @Before
    public void setUp() {
        driver = DriverManager.getDriver();
        driver.get("https://demowebshop.tricentis.com/");
        registerPage = new RegisterPage(driver);
        loginPage = new LoginPage(driver);
        shopPage = new ShopPage(driver);
        checkoutPage = new CheckoutPage(driver);
    }

    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }

    @Dado("que el usuario ingresa a la pagina de Demo Web Shop")
    public void usuarioIngresaAPagina() {
        driver.get("https://demowebshop.tricentis.com/");
    }

    @Cuando("el usuario da clic en Register")
    public void usuarioClicRegister() {
        registerPage.clickRegisterLink();
    }

    @Y("el usuario ingresa los datos de registro {string} {string} {string} {string}")
    public void usuarioIngresaDatosRegistro(String nombre, String apellido, String correo, String contrasena) {
        registerPage.fillRegisterForm(nombre, apellido, correo, contrasena);
    }

    @Y("el usuario da clic en el boton Register")
    public void usuarioClicBotonRegister() {
        registerPage.clickRegisterButton();
    }

    @Entonces("el usuario valida el mensaje de registro exitoso")
    public void usuarioValidaRegistro() {
        String pageSource = driver.getPageSource();
        assert pageSource.contains("Your registration completed") ||
                pageSource.contains("registration") : "Registro no exitoso";
    }

    @Cuando("el usuario inicia sesion con {string} y {string}")
    public void usuarioIniciaSesion(String correo, String contrasena) {
        loginPage.clickLoginLink();
        loginPage.fillLoginForm(correo, contrasena);
        loginPage.clickLoginButton();
    }

    @Y("el usuario navega a Computers y selecciona Desktops")
    public void usuarioNavegaComputersDesktops() {
        shopPage.clickComputers();
        shopPage.clickDesktops();
    }

    @Y("el usuario agrega el primer producto al carrito")
    public void usuarioAgregaProducto() {
        shopPage.clickFirstProduct();
        shopPage.clickAddToCart();
    }

    @Y("el usuario va al carrito y procede al checkout")
    public void usuarioVaAlCarrito() {
        shopPage.clickCartLink();
        try { Thread.sleep(2000); } catch (Exception e) {}
        try {
            org.openqa.selenium.WebElement terms = driver.findElement(
                    org.openqa.selenium.By.id("termsofservice"));
            if (!terms.isSelected()) terms.click();
            try { Thread.sleep(500); } catch (Exception e2) {}
            driver.findElement(org.openqa.selenium.By.id("checkout")).click();
        } catch (Exception e) {
            driver.findElement(org.openqa.selenium.By.name("checkout")).click();
        }
    }

    @Y("el usuario ingresa los datos de facturacion")
    public void usuarioIngresaDatosFacturacion() {
        checkoutPage.selectNewAddress();
        checkoutPage.fillBillingAddress(
                "Jose", "Elver",
                "oscar.test2@gmail.com",
                "Choucair Testing",
                "Colombia",
                "Medellin",
                "calle 14 # 6-51",
                "12315",
                "3177777777"
        );
        checkoutPage.clickBillingContinue();
        checkoutPage.clickShippingContinue();
        checkoutPage.clickShippingMethodContinue();
    }

    @Y("el usuario selecciona tarjeta de credito como metodo de pago")
    public void usuarioSeleccionaTarjeta() {
        checkoutPage.selectCreditCard();
        checkoutPage.clickPaymentMethodContinue();
    }

    @Y("el usuario ingresa los datos de la tarjeta")
    public void usuarioIngresaDatosTarjeta() {
        checkoutPage.fillPaymentInfo(
                "Barbara Gordon",
                "4485564059489345",
                "4",
                "2039",
                "123"
        );
        checkoutPage.clickPaymentInfoContinue();
    }

    @Y("el usuario confirma la orden")
    public void usuarioConfirmaOrden() {
        checkoutPage.clickConfirmOrder();
    }

    @Entonces("el usuario valida el mensaje de compra exitosa")
    public void usuarioValidaCompra() {
        try { Thread.sleep(2000); } catch (Exception e) {}
        String pageSource = driver.getPageSource();
        assert pageSource.contains("Your order has been successfully processed!")
                : "Compra no exitosa: " + driver.getTitle();
    }
}