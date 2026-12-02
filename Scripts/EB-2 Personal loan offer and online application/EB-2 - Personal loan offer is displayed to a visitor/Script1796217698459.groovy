import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.takeScreenshotAsCheckpoint('EB2_personal_loan_homepage')
WebUI.verifyElementPresent(findTestObject('Object Repository/EB-2 Personal loan offer and online application/h2_Personal loan'), 10)
WebUI.verifyElementText(findTestObject('Object Repository/EB-2 Personal loan offer and online application/h2_Personal loan'), 'Personal loan')
WebUI.verifyElementPresent(findTestObject('Object Repository/EB-2 Personal loan offer and online application/p_Borrow for travel, study, or planned expenses'), 10)
WebUI.verifyElementText(findTestObject('Object Repository/EB-2 Personal loan offer and online application/p_Borrow for travel, study, or planned expenses'), 'Borrow for travel, study, or planned expenses with a simple online application and fixed monthly repayments.')
WebUI.closeBrowser()