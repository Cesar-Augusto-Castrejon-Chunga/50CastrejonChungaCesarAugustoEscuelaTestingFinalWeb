package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import page.CheckoutPage;
import static org.assertj.core.api.Assertions.assertThat;
import java.util.Map;

public class CheckoutStepDefinitions {

    CheckoutPage checkoutPage;


    @When("hace click en el boton del checkout {string}")
    public void haceClickEncheckout(String boton) {
        switch (boton.toLowerCase()) {
            case "checkout":
                checkoutPage.clickCheckout();
                break;
            case "continue":
                checkoutPage.clickContinue();
                break;
            case "continue shopping":
                checkoutPage.clickCancel();
                break;
            default:
                throw new RuntimeException("Boton no definido: " + boton);
        }
    }



    @And("completa la informacion del checkout con:")
    public void completaLaInformacionDelCheckoutCon(Map<String, String> datos) {
        String nombre = datos.getOrDefault("nombre", "");
        String apellido = datos.getOrDefault("apellido", "");
        String codigo = datos.getOrDefault("codigo", "");
        checkoutPage.completarInformacionCheckout(nombre, apellido, codigo);
    }

    @Then("deberia ver la pagina de resumen de la compra")
    public void deberiaVerPaginaResumenCompra() {
        checkoutPage.validarResumenVisible();
    }

    @Then("el total de productos deberia ser {int}")
    public void elTotalDeProductosDeberiaSer(int totalEsperado) {
        assertThat(checkoutPage.obtenerCantidadProductos()).isEqualTo(totalEsperado);
    }

    @Then("deberia ver un mensaje de error indicando {string}")
    public void deberiaVerMensajeError(String mensajeEsperado) {

            checkoutPage.validarMensajeError(mensajeEsperado);
    }

    @And("remueve un producto del resumen")
    public void remueveUnProductoDelResumen() {
        checkoutPage.removerUnProductoDelResumen();
    }

    @When("estoy en el resumen del checkout")
    public void estoyEnElResumenDelCheckout() {
        checkoutPage.validarResumenVisible();
    }

}