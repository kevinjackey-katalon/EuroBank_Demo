import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.comment('Open a new browser session')
WebUI.openBrowser('')
WebUI.comment('Navigate to the Northbrook Demo Bank homepage')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.comment('Capture a visual checkpoint of the homepage')
WebUI.takeScreenshotAsCheckpoint('EB1_Homepage_AfterNavigation')
WebUI.comment('Click Apply for a home loan')
WebUI.click(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/HomeLoanApply_Css'))
WebUI.comment('Verify navigation to the home loan registration form')
WebUI.verifyMatch(WebUI.getUrl(), 'https://northbrook-demo-bank.vercel.app/register.html?product=home-loan', false)
WebUI.comment('Capture a visual checkpoint of the registration form')
WebUI.takeScreenshotAsCheckpoint('EB1_Registration_AfterApplyNavigation')
WebUI.comment('Verify that the Register online heading is present')
WebUI.verifyElementPresent(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/RegisterOnlineHeading_Css'), 10)
WebUI.comment('Verify the Register online heading text')
WebUI.verifyElementText(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/RegisterOnlineHeading_Css'), 'Register online')
WebUI.comment('Verify that Home loan is selected as the product of interest')
WebUI.verifyElementAttributeValue(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/ProductOfInterest_Id'), 'value', 'home-loan', 10)
WebUI.comment('Close the browser session')
WebUI.closeBrowser()