import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// Step 1: Open a new browser session.
WebUI.openBrowser('')

// Step 2: Navigate to the Northbrook Demo Bank homepage.
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')

// Step 3: Capture a visual checkpoint of the homepage.
WebUI.takeScreenshotAsCheckpoint('EB1_Homepage_AfterNavigation')

// Step 4: Click the Learn more link for home loans.
WebUI.click(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/HomeLoanLearnMore_Css'))

// Step 5: Verify navigation to the home loans section.
WebUI.verifyMatch(WebUI.getUrl(), 'https://northbrook-demo-bank.vercel.app/#home-loan-details', false)

// Step 6: Capture a visual checkpoint after navigating to the home loans section.
WebUI.takeScreenshotAsCheckpoint('EB1_HomeLoans_AfterLearnMoreNavigation')

// Step 7: Verify that the Home loans section heading is present.
WebUI.verifyElementPresent(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/HomeLoansSectionHeading_Css'), 10)

// Step 8: Verify the Home loans section heading text.
WebUI.verifyElementText(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/HomeLoansSectionHeading_Css'), 'Home loans')

// Step 9: Verify the Home loans section description text.
WebUI.verifyElementText(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/HomeLoanDetailsDescription_Xpath'), 'Fixed and variable rate options are available for purchases, renovations and refinancing. Applications can be started online and completed with a branch adviser.')

// Step 10: Close the browser session.
WebUI.closeBrowser()