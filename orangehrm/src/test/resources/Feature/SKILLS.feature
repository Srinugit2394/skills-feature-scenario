Feature: Create Skills Record Automation in orange HRM

Background: Common Steps
     Given User launch chrome browser
     When User opens URL "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
     
     
Scenario Outline:: TC01 Add Skills Record
	And User enters username as <uname> and password as <password>
    Then Navigate to Skills Page
    When Add Skills Records with Name as <name> Descrip as <descp>
    When Click on logout button
    Then Close Browser
 
 Examples:
|uname|password|name|descp|
|"Admin"|"admin123"|"soap"|"soap1"|

