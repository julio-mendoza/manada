Feature: Actualizar reserva parcial

  Background:
    Given la URL base del sitio es "https://restful-booker.herokuapp.com"
    And tengo los datos solicitados:
      | nombre   | apellido   | precioTotal   | pagado   | fechaInicio   | fechaFin   | adicionales   |
      | Johann   | Mendoza    | 200           | false    | 2026-11-01    | 2026-11-05 | Almuerzo      |
    And tengo un usuario y contraseña para autenticación:
      | usuario   | password     |
      | admin     | password123  |
    And genero un token de autenticación desde "/auth"
    And el token se genera correctamente
    And guardo el token generado

  @ActualizarReservaParcial @All
  Scenario: Crear y actualizar parcialmente una reserva
    Given creo la nueva reserva con los datos proporcionados
    And guardo los datos de la reserva creada
    When actualizo parcialmente la reserva con datos del archivo "request/ActualizacionParcial.json"
    And la reserva se actualiza parcialmente
    And consulto la reserva creada
    Then la reserva se consulta correctamente
    And los campos actualizados son correctos
    And los campos no actualizados permanecen iguales