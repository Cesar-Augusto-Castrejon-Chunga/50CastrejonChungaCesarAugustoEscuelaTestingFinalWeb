@Login
Feature: Login en SauceDemo
  Como usuario de SauceDemo
  Quiero iniciar sesión con diferentes tipos de credenciales
  Para validar la autenticación

  Background:
    Given el usuario abre la pagina de SauceDemo

  @HappyPath
  Scenario: Login exitoso con credenciales validas
    When el usuario inicia sesion con credenciales validas
    Then deberia ver la pagina de productos

  @UnhappyPath
  Scenario: Login con credenciales invalidas
    When ingresa credenciales invalidas
    Then deberia ver un mensaje de error

  @UnhappyPath
  Scenario: Login con usuario bloqueado
    When ingresa credenciales de usuario bloqueado
    Then deberia ver un mensaje de error