Feature: Crear reserva
  Como viajero
  Quiero crear una reserva
  Para poder gestionar mis viajes

  @CrearReserva @All
  Scenario Outline: Realizar una reserva de hotel
    Given la URL base del sitio es "https://restful-booker.herokuapp.com"
    And tengo los datos solicitados:
      | nombre   | apellido   | precioTotal   | pagado   | fechaInicio   | fechaFin   | adicionales   |
      | <nombre> | <apellido> | <precioTotal> | <pagado> | <fechaInicio> | <fechaFin> | <adicionales> |
    When creo la nueva reserva con los datos proporcionados
    Then la reserva se crea correctamente
    And el código de reserva no es nulo
    And los datos de la reserva son correctos
    Examples:
      | nombre  | apellido  | precioTotal | pagado | fechaInicio | fechaFin   | adicionales          |
      | Juan    | Pérez     | 150         | true   | 2023-10-01  | 2023-10-05 | desayuno, wifi       |
      | María   | Gómez     | 200         | false  | 2023-11-10  | 2023-11-15 | desayuno, parking    |
      | Carlos  | Rodríguez | 300         | true   | 2023-12-20  | 2023-12-25 | desayuno, wifi, spa  |


