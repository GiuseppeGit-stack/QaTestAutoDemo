Feature: Test Upload and Download functionality

  Scenario: Caricamento di un file
    Given I open the "Upload and Download" section for Upload and Download
    When I upload the file "sampleFile.jpeg"
    Then I should see the uploaded file name "sampleFile.jpeg"

  Scenario: Download di un file
    Given I open the "Upload and Download" section for Upload and Download
    When I click on the download button
