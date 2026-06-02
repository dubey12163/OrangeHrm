Feature:Create new condidate with valid details.

Background:
  Given User launch browser
  When user open URL from properies file
  And user enter email from properties and password from properties
  And click on login
  Then login page title should be OrangeHRM

Scenario: create new candidate profile.
Given user click on requitment menu.
When user click on add button.
And user enter all details from excel sheet
And user click save button 

Then user see the details add successfully;


    And user click on propfile
  And  user click on loging button
 Then  user see the logout page
