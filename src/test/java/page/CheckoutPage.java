package page;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.core.annotations.findby.FindBy;

import java.util.List;

public class CheckoutPage extends PageObject {

    @FindBy(id = "first-name")
    WebElementFacade inputNombre;

    @FindBy(id = "last-name")
    WebElementFacade inputApellido;

    @FindBy(id = "postal-code")
    WebElementFacade inputCodigo;

    @FindBy(id = "continue")
    WebElementFacade btnContinue;

    @FindBy(id = "cancel")
    WebElementFacade btnCancel;

    @FindBy(css = ".checkout_summary_container")
    WebElementFacade resumenCompra;

    @FindBy(css = ".cart_item")
    private List<WebElementFacade> listaProductos;

    @FindBy(css = "[data-test='error']")
    WebElementFacade lblError;

    @FindBy(id = "checkout")
    WebElementFacade btnCheckout;

    @FindBy(css = ".cart_button")
    WebElementFacade btnRemovePrimerProducto;


    public void clickCheckout() {
        btnCheckout.waitUntilClickable().click();
    }

    public void removerUnProductoDelResumen() {
        btnRemovePrimerProducto.waitUntilClickable().click();
    }

    public void completarInformacionCheckout(String nombre, String apellido, String codigo) {
        if(nombre != null && !nombre.isEmpty()) {
            inputNombre.type(nombre);
        }
        if(apellido != null && !apellido.isEmpty()) {
            inputApellido.type(apellido);
        }
        if(codigo != null && !codigo.isEmpty()) {
            inputCodigo.type(codigo);
        }
    }

    public void clickContinue() {
        btnContinue.click();
    }

    public void clickCancel() {
        btnCancel.click();
    }


    public void validarResumenVisible() {
        resumenCompra.shouldBeVisible();
    }

    public int obtenerCantidadProductos() {
        return listaProductos.size();
    }

    public void validarMensajeError(String mensajeEsperado) {
        lblError.waitUntilVisible().shouldContainText(mensajeEsperado);
    }

}