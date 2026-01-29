Feature: Consultar reserva

  @CrearConsultarReserva @ConsultarReserva @All
  Scenario Outline: Creo y consulto una reserva de hotel
    Given la URL base del sitio es "https://restful-booker.herokuapp.com"
    And tengo los datos solicitados:
      | nombre   | apellido   | precioTotal   | pagado   | fechaInicio   | fechaFin   | adicionales   |
      | <nombre> | <apellido> | <precioTotal> | <pagado> | <fechaInicio> | <fechaFin> | <adicionales> |
    And creo la nueva reserva con los datos proporcionados
    And guardo los datos de la reserva creada
    When consulto la reserva creada
    Then la reserva se consulta correctamente
    #And los datos de la reserva son correctos
    Examples:
      | nombre | apellido  | precioTotal | pagado | fechaInicio | fechaFin   | adicionales         |
      | Juan   | Pérez     | 150         | true   | 2023-10-01  | 2023-10-05 | desayuno, wifi      |
      | María  | Gómez     | 200         | false  | 2023-11-10  | 2023-11-15 | desayuno, parking   |
      | Carlos | Rodríguez | 300         | true   | 2023-12-20  | 2023-12-25 | desayuno, wifi, spa |

  @ConsultarReserva @All
  Scenario Outline: Consulto una reserva de hotel creada previamente
    Given la URL base del sitio es "https://restful-booker.herokuapp.com"
    And que exite un usuario
    When consulto la reserva con ID "<reservaId>"
    Then la reserva se consulta correctamente
    Examples:
      | reservaId |
      | 228       |
      | 203       |
      | 163       |
