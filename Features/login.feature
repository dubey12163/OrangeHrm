Feature: Login Feature with valid creadential 

Scenario: Successful login with valid credential
  Given User launch browser
  When user open URL from properies file
  And user enter email from properties and password from properties
  And click on login
  Then login page title should be "OrangeHRM"

  
  Scenario: user Successfully logout
  Given  user click on propfile
  When  user click on loging button
  Then user see the logout page
  