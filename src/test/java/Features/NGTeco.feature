@NGTeco
Feature: Admin & Employee Authentication, Dashboard, Quick Settings, Group/Organization Management,
  Device Management, Attendance Management, Reports, Operation Logs & Settings

  Description:
  This feature covers the following modules:

  - Admin & Employee Authentication: Sign In, Sign Up, and Password Reset.
  - Dashboard Module.
  - Quick Settings: Site, Device, Employee, Timesheet, Shift Schedule, Auto Sync.
  - Group/Organization Management: Organization/Group Profile, Employee, Department, Site, Resignation, Location.
  - Device Management.
  - Attendance Management: Timesheet, Shift Schedule, Mend Attendance.
  - Reports: View Punches, Timecard Report, Attendance Report.
  - Operation Logs.
  - Settings: Language, Credential Management, Account Profile, Subscription, Reset Password, Logout.

  Background: Environment/Server Setup
    Given User enters staging username NGTecoOffice
    When User enters staging URL as password to switch server
    Then Validate server update toast message

###Admin Login:

  @TC_01 @signIn @70523
  Scenario: Verify user is able to Login with valid credentials
    Given Enters Valid Email & Password
    When Click on SignIn Button
    Then Validate if Login is Successful

  @TC_02 @signIn @70523
  Scenario: Verify user is navigated to Dashboard page, when Auto login in 5 days checkbox is enabled
    Given Enters subscribed user Email & Password
    And select Auto Login checkbox
    When Click on SignIn Button
    And Select an subscribed organization from the Organization Dropdown
    And Click Enter on organization selection page
    Then Then Verify successful login and redirection to Dashboard

  @TC_03 @signIn @70523
  Scenario: Verify user is able to get appropriate message when the Organization dropdown is left blank or invalid data is entered;
    Given Enter login credentials of an old user linked with multiple orgs
    When Click on SignIn Button
    Then Validate navigation to organization selection page
    And Click Enter on organization selection page
    Then Validate error message for organization selection

  @TC_04 @signIn @70523
  Scenario: Verify user is able to navigate back to Sign in page on clicking the Back to Sign in link
    Given user is on the Select Organization page
    When Click the Back to SignIn button
    Then verify redirection to the SignIn page

  @TC_06 @signIn @70523
  Scenario: Verify user unable to delete Account permanently if organizations are present
    Given user is on the Select Organization page
    When User selects an organization from the Organization Dropdown
    And User clicks on the Delete Organization Button
    And User confirms the organization deletion toast message
    Then Verify user cannot delete the organization

  @TC_07 @signIn @70523
  Scenario: Verify user is not able to delete Account permanently on clicking the Cancel button
    Given user is on the Select Organization page
    When User selects an organization from the Organization Dropdown
    And User clicks on the Delete Organization Button
    And User cancel the organization deletion toast message
    Then Verify the organization is not deleted

  @TC_08 @signIn @70523
  Scenario: Verify user is not able to Login with invalid credentials
    Given Enters invalid Email & Password
    When Click on SignIn Button
    Then Validate login is unsuccessful

  @TC_09 @signIn @70523
  Scenario: Verify whether when a new version is released, the user is able to view the new feature guide upon logging into the dashboard
    Given Enter valid Email and Password for the new feature guide display scenario
    When Click on SignIn Button
    Then Verify new feature guide is displayed

  @TC_10 @signIn @70523
  Scenario:Verify whether  when a new version is released and the user already has an active subscription, the feature guide is not displayed.
    Given Enters subscribed user Email & Password
    When Click on SignIn Button
    And Select an subscribed organization from the Organization Dropdown
    And Click Enter on organization selection page
    Then Validate if Version Release Guide is not displayed

  @TC_13 @forgotPassword @70523
  Scenario: Verify user is able to Reset the Password & able to receive Reset Password link to the registered email id
    Given Click on Forgot Password link
    And Verify user is redirected to the Forgot Password page
    When User enters a valid email to reset the password
    And Clicks on Send Link button
    Then Verify password reset email is sent successfully
    And Verify redirection to the Sign In page from forgot password page

  @TC_14 @forgotPassword @70523
  Scenario: Verify user is not able to receive Reset Password link to the unregistered/invalid email id and appropriate error message is displayed
    Given Click on Forgot Password link
    And Verify user is redirected to the Forgot Password page
    When User enters a invalid email to reset the password
    And Clicks on Send Link button
    Then Verify alert message is displayed to enter a valid email
    When User enters an unregistered email
    And Clicks on Send Link button
    Then Verify User doesn't exist alert toast is displayed

  @TC_15 @forgotPassword @70523
  Scenario: Verify user is able to navigate to Sign in page on clicking the Back to Sign in link
    Given Click on Forgot Password link
    And Verify user is redirected to the Forgot Password page
    When Click on Back to Sign In link
    Then Verify redirection to the Sign In page from forgot password page

  @TC_16 @signUp @70523
  Scenario: Verify whether the user is able to sign up and the Organization Name and Code are auto-generated after account creation.
    Given Click on Sign Up link
    And Verify redirection to Sign Up page
    When Enter valid details in Sign Up fields
    And Scroll to the bottom of the page
    And Accept agreement & privacy policy checkbox
    And Click Sign Up button
    Then Verify redirection from Sign Up page to Sign In page

  @TC_17 @signUp @70523
  Scenario: Verify user is unable to Sign up by passing invalid data in the mandatory fields
    Given Click on Sign Up link
    And Verify redirection to Sign Up page

    And Scroll to the bottom
    When Click Sign Up button
    Then Validate mandatory field error message

    And Enter invalid email
    And Scroll to the bottom
    When Click Sign Up button
    Then Validate invalid email error message

    And Enter password not matching criteria
    And Scroll to the bottom
    When Click Sign Up button
    Then Validate invalid password pattern error message

    And  Enter a password that does not meet the minimum length requirement
    And Scroll to the bottom
    When Click Sign Up button
    Then Verify the password length validation error message

    And Enter different confirm password
    And Scroll to the bottom
    And Click Sign Up button
    Then Validate password mismatch error message

  @TC_18 @signUp @70523
  Scenario: Verify user is able to see appropriate message when registered email id is entered
    Given Click on Sign Up link
    And Verify redirection to Sign Up page
    When Enter valid Sign Up details with a registered email
    And Scroll to the bottom of the page
    And Accept agreement & privacy policy checkbox
    And Click Sign Up button
    Then Verify User already exists toast is displayed

  @TC_19 @signUp @70523
  Scenario: Verify user is able to navigate back to Sign in page on clicking the Sign in link
    Given Click on Sign Up link
    And Verify redirection to Sign Up page
    And Scroll to the bottom of the page
    When Click on Sign In link
    Then Verify redirection from Sign Up page to Sign In page

  @TC_20 @switchLanguage @70523
  Scenario: Verify user is able to select different languages from the dropdown
  and view the selected language throughout the application
    Given Click the switch language dropdown
    When select a language
    Then verify the language is changed

  @TC_22 @signIn @70523
  Scenario:Verify whether the page redirects to the 'Select Organization' page for existing users with more than one organization.
    Given Enter login credentials of an old user linked with multiple orgs
    When Click on SignIn Button
    Then Validate navigation to organization selection page

###Employee Login:

  @TC_477 @employeeSignIn @70523
  Scenario: Verify whether user is unable to login without selecting a role.
    Given Enter valid employee email and password
    When Click on SignIn Button
    And Select organization if shown
    Then verify if login failed because of the wrong role.

  @TC_478 @employeeSignIn @70523
  Scenario: Verify whether the user is able to successfully log in using Employee credentials.
    Given Enter valid employee email and password
    And Select employee role
    When Click on SignIn Button
    And Select organization if shown
    Then Verify successful login

  @TC_479 @employeeSignIn @70523
  Scenario: Verify whether  user is not able to log in as an employee using admin credentials
    Given Enters subscribed user Email & Password
    And Select employee role
    When Click on SignIn Button
    And Select organization if shown
    Then verify if login failed because of the wrong role.

  @TC_480 @employeeSignIn @70523
  Scenario: Verify whether user is not able to log in as Admin using Employee Credential.
    Given Enter valid employee email and password
    And Select Admin role
    When Click on SignIn Button
    And Select organization if shown
    Then verify if login failed because of the wrong role.

  @TC_481
  Scenario: Verify whether employee is unable to log in when the subscription payment has not been completed by the admin.

  @TC_482 @employeeSignIn @70523
  Scenario: Verify whether the login page displays the appropriate error message when an employee leaves mandatory fields empty.
    Given Select employee role
    When Click on SignIn Button
    Then verify mandatory field error

    And Enter valid email
    When Click on SignIn Button
    Then Verify password field mandatory error

    And Enter invalid email and password
    When Click on SignIn Button
    Then Verify invalid credentials error message

  @TC_483 @employeeSignIn @70523
  Scenario: Verify whether the employee has logged in successfully when switching to other languages.

  @TC_484 
  Scenario: Verify  Whether user Cannot Log In as Employee Without an Admin Subscription

  @TC_485 @employeeSignIn @70523
  Scenario: Verify whether a resigned employee is unable to log in to the application.
    Given Enter resigned employee email and password
    And Select employee role
    When Click on SignIn Button
    And Select the organization where the employee has resigned
    Then Verify login fails for a resigned organization

  @TC_486 @employeeSignIn @70523
  Scenario: Verify whether the Organization Selection page is displayed when the employee's email is associated with multiple organizations.
    Given Enter email and password for an employee associated with a multi org
    And Select employee role
    When Click on SignIn Button
    Then Verify redirection to the Organization Selection page

  @TC_487 @employeeSignIn @70523
  Scenario: Verify whether if employee belongs to only one organisation ,can login without the selection of organization
    Given Enter email and password for an employee associated with a single org
    And Select employee role
    When Click on SignIn Button
    Then verify login happens directly without showing the organization selection page

  @TC_488 @employeeSignIn @70523
  Scenario: Verify whether, when an employee is  resigned from the organization, the user is still able to view the organization name in the Select Organization.
    Given Enter resigned employee email and password
    And Select employee role
    When Click on SignIn Button
    And Select the organization where the employee has resigned
    Then Verify login fails for a resigned organization

  @TC_489 @employeeSignIn @70523
  Scenario: Verify whether, when an employee/Person is deleted from the resignation list, user is unable to view the organization name in the Select Organization dropdown
    Given Enter deleted employee email and password
    And Select Admin role
    When Click on SignIn Button
    Then verify login happens directly without showing the organization selection page





#### Dashboard

#  @TC_31 @Dashboard
#  Scenario:Verify user is able to see correct Present and Absent count in Today, This Week and This Month
#    Given Enter login credentials of an old user linked with multiple orgs
#    When Click on SignIn Button
#    And Select an subscribed organization from the Organization Dropdown
#    And Click Enter on organization selection page
#    Then validate Present and Absent count in Today, This Week and This Month
#
#  @TC_32 @Dashboard
#  Scenario:Verify user is able to see all the present day Attendance Records on clicking the See All link text
#    Given Enter login credentials of an old user linked with multiple orgs
#    When Click on SignIn Button
#    And Select an subscribed organization from the Organization Dropdown
#    And Click Enter on organization selection page
#    Then Validate user is able to see all the present day Attendance Records on clicking the See All link text
#
#  @TC_33 @Dashboard
#  Scenario:Verify user is able to see all the added device list with SN and Status details on clicking the See All link text under Device List
#    Given Enter login credentials of an old user linked with multiple orgs
#    When Click on SignIn Button
#    And Select an subscribed organization from the Organization Dropdown
#    And Click Enter on organization selection page
#    Then Validate user is able to see all the added device list with SN and Status details on clicking the See All link text under Device List
#
##  @TC_34 @Dashboard
##  Scenario: Verify all the current day present attendance records are indicated by green .
##    Given Enter login credentials of an old user linked with multiple orgs
##    When Click on SignIn Button
##    And Select an subscribed organization from the Organization Dropdown
##    And Click Enter on organization selection page
##    Then Validate user is able to see all the added device list with SN and Status details on clicking the See All link text under Device List
#
#  @TC_35 @Dashboard
#  Scenario:Verify user is able to see "No  punch records" text if no records are present
#    Given Enter login credentials of an old user linked with multiple orgs
#    When Click on SignIn Button
#    And Select an subscribed organization from the Organization Dropdown
#    And Click Enter on organization selection page
#    Then Validate No  punch records text if no records are present in dashboard page
#
## @TC_36 @Dashboard
##  Scenario: Verify user is able to see "No Devices Available" text if no device is added
##    Given Enter login credentials of an old user linked with multiple orgs
##    When Click on SignIn Button
##    And Select an subscribed organization from the Organization Dropdown
##    And Click Enter on organization selection page
##    Then Validate No  Devices Available text if no records are present in dashboard page
#
##  @TC_37 @Dashboard
##  Scenario: Verify the Daily Attendance Record list when a person do punch for the present day and marked as resigned/deleted
##    Given Enter login credentials of an old user linked with multiple orgs
##    When Click on SignIn Button
##    And Select an subscribed organization from the Organization Dropdown
##    And Click Enter on organization selection page
##    Then Validate Attendance Record list when a person do punch for the present day and marked as resigned or deleted
#
##  @TC_38 @Dashboard
##  Scenario: Verify the Daily Attendance Record list when a person do punch for the present day, marked as resigned and resumes resignation
##    Given Enter login credentials of an old user linked with multiple orgs
##    When Click on SignIn Button
##    And Select an subscribed organization from the Organization Dropdown
##    And Click Enter on organization selection page
##    Then Validate Attendance Record list when a person do punch for the present day marked as resigned and resumes resignation
##
#  @TC_39 @Dashboard @fail
#  Scenario:Verify whether the user is able to view the device list and images based on the device model.
#    Given Enter login credentials of an old user linked with multiple orgs
#    When Click on SignIn Button
#    And Select an subscribed organization from the Organization Dropdown
#    And Click Enter on organization selection page
#    Then Validate user is able to view the device list and images based on the device model.
#
##### Attendance
#
#  @TC_360 @Attendance
#  Scenario:Verify whether the user is able to add the mend attendance punch by passing valid data
#    Given Enter login credentials of an old user linked with multiple orgs
#    When Click on SignIn Button
#    And Select an subscribed organization from the Organization Dropdown
#    And Click Enter on organization selection page
#    And Click on Attendance
#    And Navigate to Mend Attendance Punch
#    Then Validate user is able to add the mend attendance punch by passing valid data
#
#  @TC_361 @Attendance
#  Scenario:Verify whether the user is able to add the mend attendance punch by passing invaild data
#    Given Enter login credentials of an old user linked with multiple orgs
#    When Click on SignIn Button
#    And Select an subscribed organization from the Organization Dropdown
#    And Click Enter on organization selection page
#    And Click on Attendance
#    And Navigate to Mend Attendance Punch
#    And Click on Save
#    Then Validate Select User is required.

#  @TC_361 @Attendance
#  Scenario:Verify whether the user is able to add the mend attendance punch by passing invaild data
#    Given Enter login credentials of an old user linked with multiple orgs
#    When Click on SignIn Button
#    And Select an subscribed organization from the Organization Dropdown
#    And Click Enter on organization selection page
#    And Click on Attendance
#    And Navigate to Mend Attendance Punch
#    And Select user and Click on Save
#    Then Validate The Punch is required
#
#  @TC_361 @Attendance
#  Scenario:Verify whether the user is able to add the mend attendance punch by passing invaild data
#    Given Enter login credentials of an old user linked with multiple orgs
#    When Click on SignIn Button
#    And Select an subscribed organization from the Organization Dropdown
#    And Click Enter on organization selection page
#    And Click on Attendance
#    And Navigate to Mend Attendance Punch
#    And Select user mend att punch and Click on Save
#    Then Validate Punch Time is required
#
#
#  @TC_362 @Attendance
#  Scenario:Verify user is able to search a user based on name from Select User bottom sheet
#    Given Enter login credentials of an old user linked with multiple orgs
#    When Click on SignIn Button
#    And Select an subscribed organization from the Organization Dropdown
#    And Click Enter on organization selection page
#    And Click on Attendance
#    And Navigate to Mend Attendance Punch
#    And Select user by searching name
#    Then pass the Set Mend Att Date and Time
#
#  @TC_363 @Attendance
#  Scenario:Verify user is able to select a date from the Set Mend Att-Punch Date calender
#    Given Enter login credentials of an old user linked with multiple orgs
#    When Click on SignIn Button
#    And Select an subscribed organization from the Organization Dropdown
#    And Click Enter on organization selection page
#    And Click on Attendance
#    And Navigate to Mend Attendance Punch
#    Then Validate user is able to add the mend attendance punch by passing valid data
#
#  @TC_364 @Attendance
#  Scenario:  Verify user is able to navigate back to Mended Attendance Punch page on clicking the CANCEL button
#    Given Enter login credentials of an old user linked with multiple orgs
#    When Click on SignIn Button
#    And Select an subscribed organization from the Organization Dropdown
#    And Click Enter on organization selection page
#    And Click on Attendance
#    And Navigate to Mend Attendance Punch
#    Then Validate user is able to add the mend attendance punch by passing valid data and click on cancel
#
#  @TC_365 @Attendance
#  Scenario: Verify user is able to select a time from the Set Mend Att-Punch Time clock
#    Given Enter login credentials of an old user linked with multiple orgs
#    When Click on SignIn Button
#    And Select an subscribed organization from the Organization Dropdown
#    And Click Enter on organization selection page
#    And Click on Attendance
#    And Navigate to Mend Attendance Punch
#    Then Validate user is able to add the mend attendance punch by passing valid data and click on cancel
#
#  @TC_366 @Attendance
#  Scenario:Verify user is able to enter valid time manually on clicking the Keyboard icon
#    Given Enter login credentials of an old user linked with multiple orgs
#    When Click on SignIn Button
#    And Select an subscribed organization from the Organization Dropdown
#    And Click Enter on organization selection page
#    And Click on Attendance
#    And Navigate to Mend Attendance Punch
#    And Select user mend att punch and Click on Save
#    Then Set Mend Att Punch Time Manually
#
#  @TC_367 @Attendance
#  Scenario:Verify user is not able to enter invalid time manually on clicking the Keyboard icon
#    Given Enter login credentials of an old user linked with multiple orgs
#    When Click on SignIn Button
#    And Select an subscribed organization from the Organization Dropdown
#    And Click Enter on organization selection page
#    And Click on Attendance
#    And Navigate to Mend Attendance Punch
#    And Select user mend att punch and Click on Save
#    Then pass invalid time in Set Mend Att Punch Time Manually
#    Then Validate enter valid time error
#
#  @TC_368 @Attendance
#  Scenario:Verify user is able to navigate back to Mended Attendance Punch page on clicking the CANCEL button
#    Given Enter login credentials of an old user linked with multiple orgs
#    When Click on SignIn Button
#    And Select an subscribed organization from the Organization Dropdown
#    And Click Enter on organization selection page
#    And Click on Attendance
#    And Navigate to Mend Attendance Punch
#    And Select user mend att punch and Click on Save
#    Then pass invalid time in Set Mend Att Punch Time Manually
#    Then Click on Cancel
#
#  @TC_369 @Attendance
#  Scenario:Verify user is able to navigate back to Attendance home page on clicking the CANCEL button/Back Navigation Arrow
#    Given Enter login credentials of an old user linked with multiple orgs
#    When Click on SignIn Button
#    And Select an subscribed organization from the Organization Dropdown
#    And Click Enter on organization selection page
#    And Click on Attendance
#    And Navigate to Mend Attendance Punch
#    And Click on Back Arrow
#    Then Validate user is navigated to Attendance Page
#
#  @TC_370 @Attendance
#  Scenario:Verify whether user is able to edit/update the punch record.
#    Given Enter login credentials of an old user linked with multiple orgs
#    When Click on SignIn Button
#    And Select an subscribed organization from the Organization Dropdown
#    And Click Enter on organization selection page
#    And Click on Attendance
#    And Navigate to Mend Attendance Punch
#    And Click on More Content
#    And Click on Edit Record and Update the data
#    Then Click on Save
#
#  @TC_371 @Attendance
#  Scenario:Verify whether cancel functionaity is working.
#    Given Enter login credentials of an old user linked with multiple orgs
#    When Click on SignIn Button
#    And Select an subscribed organization from the Organization Dropdown
#    And Click Enter on organization selection page
#    And Click on Attendance
#    And Navigate to Mend Attendance Punch
#    And Click on More Content
#    And Click on Edit Record
#    Then Click on Cancel

#  @TC_372 @Attendance
#  Scenario:Verify whether user is able to delete the punch record.
#    Given Enter login credentials of an old user linked with multiple orgs
#    When Click on SignIn Button
#    And Select an subscribed organization from the Organization Dropdown
#    And Click Enter on organization selection page
#    And Click on Attendance
#    And Navigate to Mend Attendance Punch
#    And Click on More Content
#    And Click on Delete Record
#    Then Click on Confirm Delete

#  @TC_373 @Attendance
#  Scenario:Verify whether the "Delete Punch Record" popup window closes when the user clicks "Cancel.
#    Given Enter login credentials of an old user linked with multiple orgs
#    When Click on SignIn Button
#    And Select an subscribed organization from the Organization Dropdown
#    And Click Enter on organization selection page
#    And Click on Attendance
#    And Navigate to Mend Attendance Punch
#    And Click on More Content
#    And Click on Delete Record
#    Then Click on Cancel Delete
#
#  @TC_374 @Attendance
#  Scenario:Verify user is  getting field error messages when all fields are cleared and clicked on Apply button
#    Given Enter login credentials of an old user linked with multiple orgs
#    When Click on SignIn Button
#    And Select an subscribed organization from the Organization Dropdown
#    And Click Enter on organization selection page
#    And Click on Attendance
#    And Navigate to Mend Attendance Punch
#    And Click on Filter
#    Then Clear the data and apply
#    Then Validate Error message
#
#  @TC_375 @Attendance
#  Scenario:Verify user is able to see "No records found for the selected date range'" text if no records are present/no search results/No records present in applied filter
#    Given Enter login credentials of an old user linked with multiple orgs
#    When Click on SignIn Button
#    And Select an subscribed organization from the Organization Dropdown
#    And Click Enter on organization selection page
#    And Click on Attendance
#    And Navigate to Mend Attendance Punch
#    And Click on Filter
#    And Select the Start Date and END Date
#    Then validate No records present in applied filter
#
#  @TC_376 @Attendance
#  Scenario:Verify whether the user is able to add Normal timesheet by passing valid data without break time
#    Given Enter login credentials of an old user linked with multiple orgs
#    When Click on SignIn Button
#    And Select an subscribed organization from the Organization Dropdown
#    And Click Enter on organization selection page
#    And Click on Attendance
#    Then Navigate to Timesheet Page
#    And Click on Add Timesheet
#    And add Normal timesheet by passing valid data without break time

##### Quick Setting

  @TC_82 @QuickSettings
  Scenario: Verify user is navigated to Dashboard on clicking the Close icon and all the selected data is cleared
    Given Enters Valid Email & Password
    When Click on SignIn Button
    Then Validate if Login is Successful
    Then click on quick setting and try to switch to second step
    And click on close button
    And user is on dashboard

  @TC_83 @QuickSettings
  Scenario: Verify user is able to Search for an Employee based on First Name/Person ID and clear the search results
    Given Enters Valid Email & Password
    When Click on SignIn Button
    Then Validate if Login is Successful
    Then click on quick setting
    Then navigate to third step on add employee page
    And Give existing person name in the search field

  @TC_84 @QuickSettings
  Scenario: Verify user is able to add an Employee by passing valid data
    Given Enters Valid Email & Password
    When Click on SignIn Button
    Then Validate if Login is Successful
    Then click on quick setting
    Then navigate to third step on add employee page
    And add the employee
    Then check the added employee

  @TC_85 @QuickSettings
  Scenario: Verify user is not able to add an Employee by passing invalid data
    Given Enters Valid Email & Password
    When Click on SignIn Button
    Then Validate if Login is Successful
    Then click on quick setting
    Then navigate to third step on add employee page
    And add the employee with invalid data
    Then verify the error message

  @TC_86 @QuickSettings
  Scenario:Verify user is not able to add an Employee by passing duplicate person id
    Given Enters Valid Email & Password
    When Click on SignIn Button
    Then Validate if Login is Successful
    Then click on quick setting
    Then navigate to third step on add employee page
    And try to add an employee with existing emp id
    Then verify the error message for existing emp id

  @TC_87 @QuickSettings
  Scenario: Verify user is not able to add an Employee on clicking Back Navigation Arrow/Cancel button
    Given Enters Valid Email & Password
    When Click on SignIn Button
    Then Validate if Login is Successful
    Then click on quick setting
    Then navigate to third step on add employee page
    And try to add an employee using cancel button
    Then verify the new employee

  @TC_88 @QuickSettings
  Scenario: Verify user is able to move to next step by saving all the selected data on clicking the Next button
    Given Enters Valid Email & Password
    When Click on SignIn Button
    Then Validate if Login is Successful
    Then click on quick setting
    Then navigate to third step on add employee page
    And Give existing person name in the search field
    And select one employee and click on next button
    Then Verify that user is on schedule page

  @TC_89 @QuickSettings
  Scenario: Verify user is able to move to skip the step without saving any data
    Given Enters Valid Email & Password
    When Click on SignIn Button
    Then Validate if Login is Successful
    Then click on quick setting and try to switch to step five
    And observe the error on the next move

  @TC_92 @QuickSettings
  Scenario: Verify whether the user is able to add Normal timesheet by passing valid data without breaktime
    Given Enters Valid Email & Password
    When Click on SignIn Button
    Then Validate if Login is Successful
    Then click on quick setting
    Then switch to the fourth step
    And add required timesheet

  @TC_93 @QuickSettings
  Scenario: Verify whether the user is able to add flexible timesheet by passing valid data without breaktime
    Given Enters Valid Email & Password
    When Click on SignIn Button
    Then Validate if Login is Successful
    Then click on quick setting
    Then switch to the fourth step
    And add required timesheet with flexible timetable

  @TC_94 @QuickSettings
  Scenario: Verify user is not able to add a flexible Timesheet by passing invalid data
    Given Enters Valid Email & Password
    When Click on SignIn Button
    Then Validate if Login is Successful
    Then click on quick setting
    Then switch to the fourth step
    And try to add timesheet with flexible timetable by passing invalid data

  @TC_95 @QuickSettings
  Scenario: Verify user is not able to add a normal Timesheet by passing invalid data
    Given Enters Valid Email & Password
    When Click on SignIn Button
    Then Validate if Login is Successful
    Then click on quick setting
    Then switch to the fourth step
    And add normal timesheet by invalid data

  @TC_96 @QuickSettings
  Scenario: Verify user is able to see field validation messages when number of characters exceeds the limit of the fields
    Given Enters Valid Email & Password
    When Click on SignIn Button
    Then Validate if Login is Successful
    Then click on quick setting
    Then switch to the fourth step
    And verify field validations for timesheet

  @TC_97 @QuickSettings
  Scenario: Verify user is able to select a time from the Check-In/Check-In Start/Check-Out/Check-Out End, Day Change Time clock
    Given Enters Valid Email & Password
    When Click on SignIn Button
    Then Validate if Login is Successful
    Then click on quick setting
    Then switch to the fourth step
    And select the checkin and checkout timings