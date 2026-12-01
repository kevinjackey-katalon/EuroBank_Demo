import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.comment('Open a new browser session')
WebUI.openBrowser('')
WebUI.comment('Navigate to the Northbrook Demo Bank homepage')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.comment('Capture a visual checkpoint of the homepage')
WebUI.takeScreenshotAsCheckpoint('EB1_Homepage_AfterNavigation')
WebUI.comment('Verify that the home loan hero heading is present')
WebUI.verifyElementPresent(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/HomeLoanHeroHeading_Css'), 10)
WebUI.comment('Verify the home loan hero heading text')
WebUI.verifyElementText(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/HomeLoanHeroHeading_Css'), 'Start your home buying journey')
WebUI.comment('Verify the home loan hero description text')
WebUI.verifyElementText(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/HomeLoanHeroDescription_Css'), 'Get an estimate of how much you could borrow in a few minutes.')
WebUI.comment('Close the browser session')
WebUI.closeBrowser()