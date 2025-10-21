Feature: Create Jobs Record Automation in orange HRM

Background: Common Steps
    Given User launch chrome browser
    When User opens URL "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"


Scenario: TC01 Add JOBS Record
	And User enters username as "Admin" and password as "admin123"
    Then Navigate to Jobs Page
    When Add Jobs Records with Jtitle as "mouni" Jdescr as "mouni1"  and Jnote as "mouni3"
    When Click on logout button
    Then Close Browser
    
 