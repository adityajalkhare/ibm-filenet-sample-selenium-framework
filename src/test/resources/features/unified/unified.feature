@unified @e2e @integration
Feature: Unified Filenet Navigator Automation - Cross-Application Workflows

  @cross-app-login @critical
  Scenario: Login verification across all applications
    Given I am logged into Filenet Navigator for "App1Desktop"
    Then I should be logged in successfully
    And the navigator main page should be displayed
    Given I am logged into Filenet Navigator for "App2Desktop"
    Then I should be logged in successfully
    And the case management dashboard should be displayed

  @data-migration @integration
  Scenario: Document migration between applications
    Given I am logged into Filenet Navigator for "App1Desktop"
    When I export documents from App1 repository
    And I import the documents into App2 case management
    Then the documents should be successfully migrated
    And all metadata should be preserved

  @cross-app-search @functional
  Scenario: Unified search across applications
    Given I am logged into Filenet Navigator for "App1Desktop"
    When I perform a federated search across all applications
    Then I should see results from both App1 and App2
    And search results should be properly categorized by application

  @workflow-integration @functional
  Scenario: Integrated workflow across applications
    Given I am logged into Filenet Navigator for "App1Desktop"
    When I initiate a document approval workflow in App1
    And the workflow requires App2 case review
    Then the workflow should transition to App2 automatically
    And users should be notified of cross-application tasks

  @user-sync @integration
  Scenario: User and permission synchronization
    When user permissions are updated in the central system
    Then the changes should reflect in both App1 and App2
    And users should have consistent access across applications

  @performance @load
  Scenario: Cross-application performance under load
    When multiple users access both applications simultaneously
    And perform concurrent operations across apps
    Then response times should remain within acceptable limits
    And no cross-application deadlocks should occur

  @disaster-recovery @reliability
  Scenario: Cross-application failover testing
    Given one application experiences downtime
    When users attempt to access the affected application
    Then they should be gracefully redirected to backup systems
    And no data loss should occur during failover

  @compliance @audit
  Scenario: Unified compliance reporting
    When I generate compliance reports across all applications
    Then the reports should include data from both App1 and App2
    And audit trails should be consistent across applications
