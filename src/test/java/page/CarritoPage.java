package page;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import java.util.List;
import java.util.stream.Collectors;
import org.openqa.selenium.By;
import net.serenitybdd.core.annotations.findby.FindBy;
import static net.serenitybdd.core.pages.WebElementFacade.*;

public class CarritoPage extends PageObject {

    // Ir a la pagina del carrito
    public void irAlCarrito() {
        find(".shopping_cart_link").click();
    }

    // Remover un producto del carrito
    public void removerProducto(String producto) {
        boolean encontrado = false;
        for (WebElementFacade btn : findAll(".cart_item button")) {
            String nombre = btn.findBy("../..//div[@class='inventory_item_name']").getText();
            if (nombre.equalsIgnoreCase(producto)) {
                btn.click();
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            throw new RuntimeException("Producto no existe en el carrito");
        }
    }

    // Obtener lista de productos en el carrito
    public List<String> obtenerProductosEnCarrito() {
        return findAll(".cart_item .inventory_item_name").stream()
                .map(WebElementFacade::getText)
                .collect(Collectors.toList());
    }

    // Hacer click en un botón dentro del carrito (Continue Shopping / Checkout)
    public void hacerClick(String boton) {
        find(By.xpath("//button[normalize-space(text())='" + boton + "']")).click();
    }

    public boolean estaEnPaginaCheckout() {
        return getDriver().getCurrentUrl().contains("checkout-step-one.html");
    }

    // Obtener mensaje de error cuando no se encuentra el producto
    public String obtenerMensajeError() {
        return find(".error-message-container").getText();
    }
}