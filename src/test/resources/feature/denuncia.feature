Feature: Denuncia Creation

  As a Student or Guardian
  I want to register a complaint in the S.O.S. School system
  So that the situation is handled by the school administration.

  Background:
    Given I am a user of the S.O.S. School system

  Scenario: Identified Complaint Success
    When I fill out the complaint form with the identification option
    And I inform my name as "Joao da Silva"
    And I inform the complaint type as "Bullying"
    And I inform the location as "Patio"
    And I inform the occurrence description as "Fight during break"
    Then the complaint should be created successfully
    And the protocol should be generated
    And the nameAluno field should contain "Joao da Silva"

  Scenario: Attempt to Create Identified Complaint without Name
    When I fill out the complaint form with the identification option
    And I DO NOT inform my name
    And I inform the complaint type as "Harassment"
    And I inform the location as "Classroom"
    And I inform the occurrence description as "Offensive comments"
    Then the system should return an error message
    And the error message should be "O nome do aluno é obrigatório para denúncias identificadas."

  Scenario: Anonymous Complaint Success
    When I fill out the complaint form without the identification option
    And I inform the complaint type as "Vandalism"
    And I inform the location as "Bathroom"
    And I inform the occurrence description as "Graffiti"
    Then the complaint should be created successfully
    And the protocol should be generated
    And the nameAluno field should be empty
