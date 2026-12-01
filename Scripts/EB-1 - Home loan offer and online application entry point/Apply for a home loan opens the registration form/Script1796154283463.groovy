import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.click(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/HomeLoanApply_Css'))
WebUI.verifyMatch(WebUI.getUrl(), 'https://northbrook-demo-bank.vercel.app/register.html?product=home-loan', false)
WebUI.verifyElementPresent(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/RegisterOnlineHeading_Css'), 10)
WebUI.verifyElementText(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/RegisterOnlineHeading_Css'), 'Register online')
WebUI.verifyElementAttributeValue(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/ProductOfInterest_Id'), 'value', 'home-loan', 10)
WebUI.closeBrowser()