@Productos

Feature: Gestionar productos dentro del carrito en SauceDemo
Como usuario de SauceDemo
Quiero poder agregar y remover productos
Para validar que la funcionalidad de productos funciona correctamente

  Background:
    Given el usuario inicia sesion con credenciales validas

  @HappyPath
  Scenario: Ver lista de productos
    Then deberia ver la lista de productos

  @HappyPath
  Scenario: Agregar 3 productos al carrito y luego remover algunos
    Given agrega los siguientes productos al carrito
      | producto                 |
      | sauce-labs-backpack      |
      | sauce-labs-bike-light    |
      | sauce-labs-bolt-t-shirt  |
    Then el carrito deberia mostrar 3 productos

    When remueve los siguientes productos del carrito
      | producto                 |
      | sauce-labs-bike-light    |
    Then el carrito deberia mostrar 2 productos

  @unhappy
  Scenario: Agregar un producto que no existe
    When intento agregar el producto "producto-fantasma" al carrito
    Then deberia ver un mensaje de error indicando que el producto no existe