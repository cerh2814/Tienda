Feature: Ingreso a la plataforma de ebay

  Background:
    Given el usuario ingresa a la plataforma de ebay.com

  Scenario: Verificar título de la página principal
    Then el título de la página debe ser "Electronics, Cars, Fashion, Collectibles & More | eBay"
    When el usuario busca "gorra adidas talla s"
    Then se muestran los resultados de búsqueda para "gorra adidas talla s"
    When se selecciona el precio más alto y más bajo de las gorras
    Then se muestra el precio de la primera posición de la gorra

