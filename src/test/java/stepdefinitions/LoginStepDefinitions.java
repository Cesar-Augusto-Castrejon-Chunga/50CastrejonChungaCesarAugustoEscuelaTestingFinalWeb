package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Credenciales;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginStepDefinitions {

    @Managed (uniqueSession = true)
    WebDriver driver;



    @Given("el usuario abre la pagina de SauceDemo")
    public void elUsuarioAbreLaPaginaDeSauceDemo() {
        driver.get("https://www.saucedemo.com/");
    }

    @When("el usuario inicia sesion con credenciales validas")
    public void elUsuarioIniciaSesionConCredencialesValidas() {

            driver.get("https://www.saucedemo.com/");

            driver.findElement(By.id("user-name"))
                    .sendKeys(Credenciales.USER_VALIDO);

            driver.findElement(By.id("password"))
                    .sendKeys(Credenciales.PASS_VALIDA);

            driver.findElement(By.id("login-button")).click();

    }

    @When("ingresa credenciales invalidas")
    public void ingresaCredencialesInvalidas() {
        driver.findElement(By.id("user-name"))
                .sendKeys(Credenciales.USER_INVALIDO);

        driver.findElement(By.id("password"))
                .sendKeys(Credenciales.PASS_INVALIDA);

        driver.findElement(By.id("login-button")).click();
    }

    @When("ingresa credenciales de usuario bloqueado")
    public void ingresaCredencialesUsuarioBloqueado() {
        driver.findElement(By.id("user-name"))
                .sendKeys(Credenciales.USER_BLOQUEADO);
        driver.findElement(By.id("password"))
                .sendKeys(Credenciales.PASS_VALIDA);
        driver.findElement(By.id("login-button")).click();
    }

    @Then("deberia ver la pagina de productos")
    public void deberiaVerLaPaginaDeProductos() {
        assertThat(driver.getCurrentUrl())
                .contains("inventory.html");
    }

    @Then("deberia ver un mensaje de error")
    public void deberiaVerMensajeDeError() {
        String error = driver.findElement(By.cssSelector("[data-test='error']")).getText();
        assertThat(error).isNotEmpty();
    }



}