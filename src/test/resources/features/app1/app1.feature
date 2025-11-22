@app1 @smoke @regression
Feature: App1 Filenet Navigator Automation - Document Management System

  Background:
    Given I am logged into Filenet Navigator for "App1Desktop"

  @login @critical
  Scenario: Successful login to App1
    Then I should be logged in successfully
    And the navigator main page should be displayed

  @document-upload @functional
  Scenario: Upload document to repository
    When I navigate to the document upload section
    And I upload a document "sample.pdf"
    Then the document should be uploaded successfully
    And I should see the document in the repository

  @document-search @functional
  Scenario: Search for documents
    When I perform a search for documents with keyword "contract"
    Then I should see search results
    And the results should contain relevant documents

  @folder-management @functional
  Scenario: Create and manage folders
    When I create a new folder "TestFolder"
    And I add a document to the folder
    Then the folder should contain the document
    And I should be able to access the document from the folder

  @workflow @functional
  Scenario: Initiate document approval workflow
    When I select a document for approval
    And I initiate the approval workflow
    Then the workflow should be started successfully
    And the document should be in pending approval status

  @security @functional
  Scenario: Verify user permissions
    When I attempt to access restricted documents
    Then I should only see documents I have permission to view
    And restricted documents should not be accessible

  @performance @load
  Scenario: Handle multiple document operations
    When I perform bulk document operations
    Then all operations should complete within acceptable time
    And no errors should occur during bulk processing
