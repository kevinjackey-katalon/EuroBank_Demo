import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.comment('Open a new browser session')
WebUI.openBrowser('')
WebUI.comment('Navigate to the Northbrook Demo Bank homepage')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.comment('Capture a visual checkpoint of the homepage')
WebUI.takeScreenshotAsCheckpoint('EB1_Homepage_AfterNavigation')
WebUI.comment('Click the Learn more link for home loans')
WebUI.click(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/HomeLoanLearnMore_Css'))
WebUI.comment('Verify navigation to the home loans section')
WebUI.verifyMatch(WebUI.getUrl(), 'https://northbrook-demo-bank.vercel.app/#home-loan-details', false)
WebUI.comment('Capture a visual checkpoint after navigating to the home loans section')
WebUI.takeScreenshotAsCheckpoint('EB1_HomeLoans_AfterLearnMoreNavigation')
WebUI.comment('Verify that the Home loans section heading is present')
WebUI.verifyElementPresent(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/HomeLoansSectionHeading_Css'), 10)
WebUI.comment('Verify the Home loans section heading text')
WebUI.verifyElementText(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/HomeLoansSectionHeading_Css'), 'Home loans')
WebUI.comment('Verify the Home loans section description text')
WebUI.verifyElementText(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/HomeLoanDetailsDescription_Xpath'), 'Fixed and variable rate options are available for purchases, renovations and refinancing. Applications can be started online and completed with a branch adviser.')
WebUI.comment('Close the browser session')
WebUI.closeBrowser()