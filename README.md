# Resumen de pruebas automatizadas

Este proyecto automatiza pruebas funcionales end-to-end sobre la aplicación web SauceDemo, validando los flujos principales del sistema desde el login hasta la finalización de una compra.

Las pruebas están organizadas por funcionalidades y cubren escenarios positivos (Happy Path) y escenarios negativos (Unhappy Path).

### Login en SauceDemo

Login exitoso con credenciales válidas

Login con credenciales inválidas

Login con usuario bloqueado

### Gestión de productos en el carrito – Parte 1

Ver productos dentro del carrito

Remover un producto del carrito

Continuar comprando desde el carrito

Ir al checkout desde el carrito

Intentar remover un producto que no está en el carrito

### Gestión de productos en el carrito – Parte 2

Ver la lista de productos disponibles

Agregar 3 productos al carrito y luego remover algunos

Intentar agregar un producto que no existe

### Checkout en SauceDemo

Checkout exitoso con todos los datos completos

Intentar realizar checkout sin completar los datos obligatorios

### Enfoque de la automatización

Uso de Gherkin (Cucumber) para describir los escenarios

Implementación con Serenity BDD + Selenium WebDriver

Aplicación del Page Object Model (POM)

Ejecución automatizada