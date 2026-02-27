@Checkout
Feature: Realizar checkout en SauceDemo
  Como usuario de SauceDemo
  Quiero completar la compra de los productos en el carrito
  Para validar que el flujo de checkout funciona correctamente

  Background:
    Given el usuario inicia sesion con credenciales validas
    And agrega los siguientes productos al carrito
      | producto                 |
      | sauce-labs-backpack      |
      | sauce-labs-bike-light    |
      | sauce-labs-bolt-t-shirt  |

  @HappyPath
  Scenario: Checkout exitoso con todos los datos completos
    When el usuario va al carrito
    And hace click en el boton del checkout "checkout"
    And completa la informacion del checkout con:
      | nombre   | Cesar   |
      | apellido | Castrejon |
      | codigo   | 12345   |
    And hace click en el boton del checkout "Continue"
    Then deberia ver la pagina de resumen de la compra
    And el total de productos deberia ser 3

  @Unhappy
  Scenario: Intentar checkout sin completar datos obligatorios
    When el usuario va al carrito
    And hace click en el boton del checkout "Checkout"
    And completa la informacion del checkout con:
      | nombre   |         |
      | apellido | Castrejon |
      | codigo   | 12345   |
    And hace click en el boton del checkout "Continue"
    Then deberia ver un mensaje de error indicando "First Name is required"

