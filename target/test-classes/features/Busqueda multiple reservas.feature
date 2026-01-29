Feature: Busqueda multiple reservas

  Background:
    Given la URL base del sitio es "https://restful-booker.herokuapp.com"
    And tengo los datos solicitados:
      | nombre   | apellido   | precioTotal   | pagado   | fechaInicio   | fechaFin   | adicionales   |
      | Dario    | Espinoza   | 350           | true     | 2026-11-01    | 2026-11-05 | Desayuno      |
    And creo la nueva reserva con los datos proporcionados
    And tengo los datos solicitados:
      | nombre   | apellido   | precioTotal   | pagado   | fechaInicio   | fechaFin   | adicionales   |
      | Maria    | Contreras  | 400           | false    | 2026-11-01    | 2026-11-05 | Almuerzo      |
    And creo la nueva reserva con los datos proporcionados

  @BusquedaMultipleReservas @All
  Scenario Outline: Buscar multiples reservas por nombre y apellido y validar resultados
    When busco las reservas con nombre "<firstname>" y apellido "<lastname>"
    Then debo obtener una lista de reservas que coincidan con los criterios de busqueda
    And si la lista no esta vacia, el primer resultado debe contener el nombre "<firstname>"

    Examples:
      | firstname  | lastname      |
      | Dario      | Espinoza      |
      | Maria      | Contreras     |
      | PepeQA     | SinApellido   |
      | SinNombre  | MisterQA      |