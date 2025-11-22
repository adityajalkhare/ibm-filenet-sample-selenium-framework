@app2 @smoke @regression
Feature: App2 Filenet Navigator Automation - Case Management System

  Background:
    Given I am logged into Filenet Navigator for "App2Desktop"

  @login @critical
  Scenario: Successful login to App2
    Then I should be logged in successfully
    And the case management dashboard should be displayed

  @case-creation @functional
  Scenario: Create new case
    When I create a new case with title "Test Case 001"
    And I add case properties and metadata
    Then the case should be created successfully
    And all case properties should be saved correctly

  @case-search @functional
  Scenario: Search and filter cases
    When I search for cases with status "Open"
    And I apply filters for case type "Legal"
    Then I should see filtered case results
    And the results should match the applied filters

  @document-attachment @functional
  Scenario: Attach documents to case
    When I open an existing case
    And I attach multiple documents to the case
    Then all documents should be attached successfully
    And the case should show correct document count

  @case-workflow @functional
  Scenario: Process case through workflow stages
    When I move a case to "Review" stage
    And I add review comments and decisions
    Then the case status should update to "Under Review"
    And workflow history should record the transition

  @reporting @functional
  Scenario: Generate case reports
    When I generate a case summary report
    And I export the report in PDF format
    Then the report should contain accurate case data
    And the PDF should be generated successfully

  @audit @compliance
  Scenario: Verify audit trail
    When I check the audit log for a case
    Then I should see complete audit trail
    And all user actions should be logged with timestamps

  @integration @api
  Scenario: External system integration
    When I trigger integration with external system
    Then the integration should complete successfully
    And data should sync between systems
