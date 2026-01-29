Feature: Validar reserva completa

  Background:
    Given la URL base del sitio es "https://restful-booker.herokuapp.com"
    And tengo los datos solicitados:
      | nombre   | apellido   | precioTotal   | pagado   | fechaInicio   | fechaFin   | adicionales   |
      | Juan     | Roy        | 150           | true     | 2026-10-08    | 2026-10-11 | Desayuno      |

  @ValidarReservaCompleta @All
  Scenario: Crear y validar una reserva completa
    Given creo la nueva reserva con los datos proporcionados
    And guardo los datos de la reserva creada
    When consulto la reserva creada
    Then la reserva se consulta correctamente
    And los datos consultados de la reserva son correctos
