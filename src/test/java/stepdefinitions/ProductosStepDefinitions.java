package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import page.SaucePage;
import static org.assertj.core.api.Assertions.assertThat;
import net.serenitybdd.core.pages.WebElementFacade;
import java.util.List;


    public class ProductosStepDefinitions {
        private Exception ultimaExcepcion;
        // Instancia de PageObject de Serenity
        SaucePage saucePage;

        @Given("agrega los siguientes productos al carrito")
        public void agregaProductos(io.cucumber.datatable.DataTable dataTable) {
            // Obtenemos todos los valores excepto el encabezado
            List<String> productos = dataTable.asMaps().stream()
                    .map(map -> map.get("producto"))  // toma la columna "producto"
                    .toList();

            productos.forEach(p -> saucePage.agregarProductoAlCarrito(p));
        }

        @When("remueve los siguientes productos del carrito")
        public void remueveProductos(io.cucumber.datatable.DataTable dataTable) {
            List<String> productos = dataTable.asMaps().stream()
                    .map(map -> map.get("producto"))
                    .toList();

            productos.forEach(p -> saucePage.removerProductoDelCarrito(p));
        }

        @Then("el carrito deberia mostrar {int} productos")
        public void validarCantidadCarrito(int cantidadEsperada) {
            // Obtenemos la cantidad actual del carrito desde SaucePage
            int cantidadActual = saucePage.obtenerCantidadCarrito();

            // Validamos
            assertThat(cantidadActual).isEqualTo(cantidadEsperada);
        }

        @When("intento agregar el producto {string} al carrito")
        public void intentoAgregarProductoInexistente(String producto) {
            try {
                saucePage.agregarProductoAlCarrito(producto);
                ultimaExcepcion = null;
            } catch (Exception e) {
                ultimaExcepcion = e;
            }
        }

        @Then("deberia ver un mensaje de error indicando que el producto no existe")
        public void deberiaVerMensajeErrorProductoInexistente() {
            if (ultimaExcepcion == null) {
                throw new AssertionError("Se esperaba una excepción pero no se lanzó");
            }

            // Validación flexible
            if (!ultimaExcepcion.getMessage().contains("Producto no encontrado")) {
                throw new AssertionError(
                        "El mensaje de la excepción no es el esperado: " + ultimaExcepcion.getMessage()
                );
            }
        }

        // Step: ver lista de productos
        @Then("deberia ver la lista de productos")
        public void deberiaVerLaListaDeProductos() {
            // Usando el PageObject de SaucePage
            List<WebElementFacade> productos = saucePage.findAll(".inventory_item");
            assertThat(productos).isNotEmpty();
        }
    }