import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.takeScreenshotAsCheckpoint('EB2_personal_loan_homepage')
int originalWindow = WebUI.getWindowIndex()
WebUI.click(findTestObject('Object Repository/EB-2 Personal loan offer and online application/a_Learn more'))
WebUI.takeScreenshotAsCheckpoint('EB2_personal_loan_details')
WebUI.verifyEqual(WebUI.getWindowIndex(), originalWindow)
WebUI.verifyEqual(WebUI.getUrl(), 'https://northbrook-demo-bank.vercel.app/#personal-loan-details')
WebUI.verifyElementPresent(findTestObject('Object Repository/EB-2 Personal loan offer and online application/p_Loans can be applied for online. Decisions are'), 10)
WebUI.verifyElementText(findTestObject('Object Repository/EB-2 Personal loan offer and online application/p_Loans can be applied for online. Decisions are'), 'Loans can be applied for online. Decisions are shared by email once your details have been reviewed.')
WebUI.closeBrowser()