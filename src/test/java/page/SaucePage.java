package page;
import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import java.util.List;


@DefaultUrl("https://www.saucedemo.com")
public class SaucePage extends PageObject {

    @FindBy(id = "user-name")
    WebElementFacade username;

    @FindBy(id = "password")
    WebElementFacade password;

    @FindBy(id = "login-button")
    WebElementFacade loginButton;

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    WebElementFacade addbackpack;
    @FindBy(id = "remove-sauce-labs-backpack")
    WebElementFacade removebackpack;

    @FindBy(id = "add-to-cart-sauce-labs-bike-light")
    WebElementFacade addbikelight;
    @FindBy(id = "remove-sauce-labs-bike-light")
    WebElementFacade removebikelight;

    @FindBy(id = "add-to-cart-sauce-labs-bolt-t-shirt")
    WebElementFacade addbolttshirt;
    @FindBy(id = "remove-sauce-labs-bolt-t-shirt")
    WebElementFacade removebolttshirt;

    @FindBy(css = ".app_logo")
    private WebElementFacade lblLogo;


    public void enterUsername(String usernameText) {
        username.type(usernameText);
    }

    public void enterPassword(String passwordText) {
        password.type(passwordText);
    }

    public void clickLogin() {
        loginButton.click();
    }

    public void clickAddBackPack() {
        addbackpack.click();
    }
    public void clickRemoveBackPack() {
        removebackpack.click();
    }

    public void clickAddBikeLight() {
        addbikelight.click();
    }
    public void clickRemoveBikeLight() {
        removebikelight.click();
    }

    public void clickAddBoltTShirt() {
        addbolttshirt.click();
    }
    public void clickRemoveBoltTShirt() {
        removebolttshirt.click();
    }

    public void validarLogoPresente(String textoEsperado) {
        lblLogo.shouldContainText(textoEsperado);
    }

    // AGREGAR PRODUCTO
    public void agregarProductoAlCarrito(String producto) {
        switch (producto) {
            case "sauce-labs-backpack":
                clickAddBackPack();
                break;
            case "sauce-labs-bike-light":
                clickAddBikeLight();
                break;
            case "sauce-labs-bolt-t-shirt":
                clickAddBoltTShirt();
                break;
            default:
                System.out.println("❌ ERROR: El producto '" + producto + "' no existe en el catálogo.");
                // opcional: lanzar excepción si quieres que el test falle
                throw new IllegalArgumentException("Producto no encontrado");
        }
    }

    // REMOVER PRODUCTO
    public void removerProductoDelCarrito(String producto) {
        switch (producto) {
            case "sauce-labs-backpack":
                clickRemoveBackPack();
                break;
            case "sauce-labs-bike-light":
                clickRemoveBikeLight();
                break;
            case "sauce-labs-bolt-t-shirt":
                clickRemoveBoltTShirt();
                break;
            default:
                throw new RuntimeException("Producto no definido: " + producto);
        }
    }



    public int obtenerCantidadCarrito() {
        // Busca todos los botones "Remove" dentro de productos en el inventario
        List<WebElementFacade> productosEnCarrito = findAll(".inventory_item button");
        int count = 0;
        for (WebElementFacade btn : productosEnCarrito) {
            if(btn.getText().equalsIgnoreCase("Remove")) {
                count++;
            }
        }
        return count;
    }



    // Validar carrito vacío
    public void validarCarritoVacio() {
        if(obtenerCantidadCarrito() > 0) {
            throw new RuntimeException("Carrito no está vacío");
        }
    }

    // Remover producto seguro
    public void removerProductoDelCarritoSeguro(String producto) {
        List<WebElementFacade> productosEnCarrito = findAll(".inventory_item button");
        boolean existe = productosEnCarrito.stream()
                .anyMatch(e -> e.getAttribute("id").contains(producto));
        if(!existe) {
            throw new RuntimeException("Producto no está en el carrito: " + producto);
        }
        removerProductoDelCarrito(producto);
    }

}

