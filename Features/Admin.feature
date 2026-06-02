Feature: Create new Admin.

Background:
  Given User launch browser
  When user open URL from properies file
  And user enter email from properties and password from properties
  And click on login
  Then login page title should be OrangeHRM

Scenario: create new Admin profile.
Given user click on admin menu.
When user click on adds button.
And user enter all detail.
And user click save button 
Then user see the details add successfully;

 And user click on propfile
  And  user click on loging button
 Then  user see the logout page
