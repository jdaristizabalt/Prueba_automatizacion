Feature: Selección de fecha en el datepicker

  Scenario: Seleccionar una fecha válida
    Given el usuario abre la aplicación
    When el usuario selecciona el día "15"
    Then la fecha debería mostrarse como "10/15/2025"

  Scenario: Selección de una fecha específica en un mes diferente
    Given el usuario abre la aplicación
    When el usuario navega hasta "November 2025" y selecciona el día "10" 
    Then la fecha debería mostrarse como "11/10/2025"

  Scenario: Validación de campo bloqueado
    Given el usuario abre la aplicación
    When el usuario intenta ingresar texto en el campo de fecha
    Then el campo de fecha debe estar bloqueado para edición manual