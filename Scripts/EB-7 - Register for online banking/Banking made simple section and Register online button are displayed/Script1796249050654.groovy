import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.takeScreenshotAsCheckpoint('EB7 homepage')
WebUI.verifyTextPresent('Banking made simple', false)
WebUI.verifyTextPresent('View your accounts, cards and loans', false)
WebUI.verifyElementVisible(findTestObject('Object Repository/EB-7 - Register for online banking/a_Register online'))
WebUI.closeBrowser()