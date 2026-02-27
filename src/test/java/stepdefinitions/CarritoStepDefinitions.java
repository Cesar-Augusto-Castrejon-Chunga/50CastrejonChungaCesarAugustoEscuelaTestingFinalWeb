package stepdefinitions;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.Given;
import page.CarritoPage;

import static org.assertj.core.api.Assertions.assertThat;
import java.util.List;

public class CarritoStepDefinitions {
    private Exception ultimaExcepcion;
    CarritoPage carritoPage;

    @Given("el usuario va al carrito")
    public void vaAlCarrito() {
        carritoPage.irAlCarrito();
    }

    @When("remueve el producto {string}")

    public void remueveProductoDelCarrito(String producto) {
        try {
            carritoPage.removerProducto(producto);
            ultimaExcepcion = null; // no hubo error
        } catch (RuntimeException e) {
            ultimaExcepcion = e; // guardamos la excepción
        }
    }

    @When("hace click en el boton del carrito {string}")
    public void haceClickEnBoton(String boton) {

        carritoPage.hacerClick(boton);
    }

    @Then("deberia ver los siguientes productos en el carrito")
    public void deberiaVerProductosEnCarrito(io.cucumber.datatable.DataTable dataTable) {
        List<String> productosEsperados = dataTable.asMaps().stream()
                .map(map -> map.get("producto"))
                .toList();

        List<String> productosActuales = carritoPage.obtenerProductosEnCarrito();

        assertThat(productosActuales).containsExactlyElementsOf(productosEsperados);
    }

    @Then("deberia ver la pagina de checkout")
    public void deberiaVerPaginaCheckout() {
        assertThat(carritoPage.estaEnPaginaCheckout()).isTrue();
    }



    @Then("deberia volver a la lista de productos")
    public void deberiaVolverALaListaDeProductos() {
        String urlActual = carritoPage.getDriver().getCurrentUrl(); // accede al driver desde el PageObject
        assertThat(urlActual)
                .as("El usuario no volvió a la lista de productos")
                .contains("inventory.html");
    }


    @Then("deberia ver un mensaje de error indicando que el producto no existe en el carrito")
    public void deberiaVerMensajeErrorProductoInexistente() {
        if (ultimaExcepcion == null) {
            throw new AssertionError("Se esperaba una excepción pero no se lanzó");
        }

        // Validación del mensaje
        String msg = ultimaExcepcion.getMessage();
        System.out.println("Excepción capturada: " + msg); // ✅ esto lo imprime en la consola
        assertThat(msg).contains("Producto no existe en el carrito");
    }
}