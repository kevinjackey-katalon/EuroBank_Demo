import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.takeScreenshotAsCheckpoint('EB2_personal_loan_homepage')
int originalWindow = WebUI.getWindowIndex()
WebUI.click(findTestObject('Object Repository/EB-2 Personal loan offer and online application/a_Apply online'))
WebUI.takeScreenshotAsCheckpoint('EB2_personal_loan_registration')
WebUI.verifyEqual(WebUI.getWindowIndex(), originalWindow)
WebUI.verifyEqual(WebUI.getUrl(), 'https://northbrook-demo-bank.vercel.app/register.html?product=personal-loan')
WebUI.verifyElementPresent(findTestObject('Object Repository/EB-2 Personal loan offer and online application/select_Product of interest'), 10)
WebUI.verifyOptionSelectedByLabel(findTestObject('Object Repository/EB-2 Personal loan offer and online application/select_Product of interest'), 'Personal loan', false, 10)
WebUI.closeBrowser()