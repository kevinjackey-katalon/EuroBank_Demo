import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// Step 1: Open a new browser session.
WebUI.openBrowser('')

// Step 2: Navigate to the Northbrook Demo Bank homepage.
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')

// Step 3: Capture a visual checkpoint of the homepage.
WebUI.takeScreenshotAsCheckpoint('EB1_Homepage_AfterNavigation')

// Step 4: Verify that the home loan hero heading is present.
WebUI.verifyElementPresent(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/HomeLoanHeroHeading_Css'), 10)

// Step 5: Verify the home loan hero heading text.
WebUI.verifyElementText(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/HomeLoanHeroHeading_Css'), 'Start your home buying journey')

// Step 6: Verify the home loan hero description text.
WebUI.verifyElementText(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/HomeLoanHeroDescription_Css'), 'Get an estimate of how much you could borrow in a few minutes.')

// Step 7: Close the browser session.
WebUI.closeBrowser()