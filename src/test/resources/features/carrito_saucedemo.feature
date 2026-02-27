@Carrito
Feature: Gestionar productos dentro del carrito en SauceDemo
  Como usuario de SauceDemo
  Quiero poder ver, remover y continuar con los productos en el carrito
  Para validar que el carrito funciona correctamente

  Background:
    Given  el usuario inicia sesion con credenciales validas

  @HappyPath
  Scenario: Ver productos en el carrito
    Given agrega los siguientes productos al carrito
      | producto                 |
      | sauce-labs-backpack      |
      | sauce-labs-bike-light    |
      | sauce-labs-bolt-t-shirt  |
    When el usuario va al carrito
    Then deberia ver los siguientes productos en el carrito
      | producto                 |
      | Sauce Labs Backpack      |
      | Sauce Labs Bike Light    |
      | Sauce Labs Bolt T-Shirt  |

  @HappyPath
  Scenario: Remover un producto del carrito
    Given agrega los siguientes productos al carrito
      | producto                 |
      | sauce-labs-backpack      |
      | sauce-labs-bike-light    |
      | sauce-labs-bolt-t-shirt  |
    When el usuario va al carrito
    And remueve el producto "Sauce Labs Bike Light"
    Then deberia ver los siguientes productos en el carrito
      | producto                 |
      | Sauce Labs Backpack      |
      | Sauce Labs Bolt T-Shirt  |

  @HappyPath
  Scenario: Continuar comprando desde el carrito
    When el usuario va al carrito
    And hace click en el boton del carrito "Continue Shopping"
    Then deberia volver a la lista de productos

  @HappyPath
  Scenario: Ir a checkout desde el carrito
    When el usuario va al carrito
    And hace click en el boton del carrito "Checkout"
    Then deberia ver la pagina de checkout

  @Unhappy
  Scenario: Intentar remover un producto que no esta en el carrito
    When el usuario va al carrito
    And remueve el producto "Sauce Labs Onesie"
    Then deberia ver un mensaje de error indicando que el producto no existe en el carrito