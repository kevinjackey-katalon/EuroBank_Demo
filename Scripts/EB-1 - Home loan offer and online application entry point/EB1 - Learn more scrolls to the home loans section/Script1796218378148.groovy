import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// Step 1: Navigate to the homepage.
WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')

// Step 2: Select Learn more in the home-loan hero.
WebUI.click(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/a_Learn more'))

// Step 3: Verify the URL points to the home-loan details section.
WebUI.verifyMatch(WebUI.getUrl(), 'https://northbrook-demo-bank.vercel.app/#home-loan-details', false)

// Step 4: Verify the destination heading is visible below the sticky header.
WebUI.verifyElementVisible(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/h2_Home loans'))
WebUI.verifyElementText(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/h2_Home loans'), 'Home loans')

// Step 5: Verify the destination description.
WebUI.verifyElementText(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/p_Fixed and variable rate options are available'), 'Fixed and variable rate options are available for purchases, renovations and refinancing. Applications can be started online and completed with a branch adviser.')

WebUI.closeBrowser()