Feature: Login

Scenario: Successful login with valid credential
  Given User launch browser
  When user open URL "http://localhost/orangehrm/web/index.php/auth/login"
  And user enter email as "rameshwar12163" and password as "Ansh@1530"
  And click on login
  Then login page title should be "OrangeHRM"
