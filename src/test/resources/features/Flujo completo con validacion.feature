Feature: Flujo completo con validacion

  Background:
    Given la URL base del sitio es "https://restful-booker.herokuapp.com"
    And el servicio de reservas esta disponible en "/ping"
    And creo multiples reservas:
      | numero   | nombre   | apellido   | precioTotal   | pagado   | fechaInicio   | fechaFin   | adicionales   |
      | 1        | Juan     | Perez      | 300           | true     | 2026-12-01    | 2026-12-05 | Cena          |
      | 2        | Ana      | Gomez      | 450           | false    | 2026-12-10    | 2026-12-15 | Spa           |
      | 3        | Luis     | Martinez   | 500           | true     | 2026-12-20    | 2026-12-25 | Tour          |
    And tengo un usuario y contraseña para autenticación:
      | usuario   | password     |
      | admin     | password123  |
    And genero un token de autenticación desde "/auth"
    And el token se genera correctamente
    And guardo el token generado
    
  @FlujoCompletoConValidacion @All
  Scenario: Realizar un flujo completo de reservas con validacion
    When actualizo la reserva numero 2 con los siguientes datos:
      | nombre   | apellido   | precioTotal   | pagado   | fechaInicio   | fechaFin   | adicionales   |
      | AnaMaria | Gomes      | 500           | true     | 2026-12-11    | 2026-12-16 | Spa, Cena     |
    Then la reserva se actualiza completamente
    And los datos de la reserva numero 1 no han cambiado
    And los datos de la reserva numero 2 han cambiado
    And los datos de la reserva numero 3 no han cambiado
    # When elimino las reservas creadas
    # And consulto las reservas eliminadas
    # Then las reservas no existen
    