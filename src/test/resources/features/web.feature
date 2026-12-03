@web
Feature: Validación del título de una página pública

  Scenario: Comprobar el título de Google
    Given que abro la página pública "https://www.google.com"
    Then el título de la página debe contener "Google"
