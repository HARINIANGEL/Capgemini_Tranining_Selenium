Feature:Login Feature
Scenario:Login to Ninza HRM with valid credentials
Given open the browser
And navigate to the Application
When enter username and password
And click on login button
Then verify HomePage
When click on campaigns
And click on create campagin
And enter the valid campaginName and Target Size
And click on create campagin
Then verify the campagin
When click on usericon
And click on logout



