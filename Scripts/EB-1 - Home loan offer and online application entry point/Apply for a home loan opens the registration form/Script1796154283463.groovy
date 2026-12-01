import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// Step 1: Open a new browser session.
WebUI.openBrowser('')

// Step 2: Navigate to the Northbrook Demo Bank homepage.
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')

// Step 3: Capture a visual checkpoint of the homepage.
WebUI.takeScreenshotAsCheckpoint('EB1_Homepage_AfterNavigation')

// Step 4: Click the Apply for a home loan link.
WebUI.click(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/HomeLoanApply_Css'))

// Step 5: Verify navigation to the home loan registration form.
WebUI.verifyMatch(WebUI.getUrl(), 'https://northbrook-demo-bank.vercel.app/register.html?product=home-loan', false)

// Step 6: Capture a visual checkpoint of the registration form.
WebUI.takeScreenshotAsCheckpoint('EB1_Registration_AfterApplyNavigation')

// Step 7: Verify that the Register online heading is present.
WebUI.verifyElementPresent(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/RegisterOnlineHeading_Css'), 10)

// Step 8: Verify the Register online heading text.
WebUI.verifyElementText(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/RegisterOnlineHeading_Css'), 'Register online')

// Step 9: Verify that Home loan is selected as the product of interest.
WebUI.verifyElementAttributeValue(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/ProductOfInterest_Id'), 'value', 'home-loan', 10)

// Step 10: Close the browser session.
WebUI.closeBrowser()