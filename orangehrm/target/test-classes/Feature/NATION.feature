Feature: Create Nation Record Automation in orange HRM

Background: Common Steps
     
     When User opens URL "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"

Scenario:TC01 Add Nation Record
	And User enters username as "Admin" and password as "admin123"
    Then Navigate to Nation Page
    When Add Nation Records with Name as "ora12"
    When Click on logout button
    
Scenario:TC02 Add Nation Record
	And User enters username as "Admin" and password as "admin123"
    Then Navigate to Nation Page
    When Add Nation Records with Name as "ora123"
    When Click on logout button
    
 Scenario:TC03 Add Nation Record
	And User enters username as "Admin" and password as "admin123"
    Then Navigate to Nation Page
    When Add Nation Records with Name as "ora124"
    When Click on logout button
   
    
 