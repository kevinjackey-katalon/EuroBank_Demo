import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.takeScreenshotAsCheckpoint('EB7 homepage before form navigation')
WebUI.click(findTestObject('Object Repository/EB-7 - Register for online banking/a_Register online'))
WebUI.takeScreenshotAsCheckpoint('EB7 registration form')
WebUI.verifyElementVisible(findTestObject('Object Repository/EB-7 - Register for online banking/select_Product of interest EB7'))
WebUI.verifyElementVisible(findTestObject('Object Repository/EB-7 - Register for online banking/input_Jane Example'))
WebUI.verifyElementVisible(findTestObject('Object Repository/EB-7 - Register for online banking/input_janeexample.com'))
WebUI.verifyElementVisible(findTestObject('Object Repository/EB-7 - Register for online banking/button_Continue'))
WebUI.selectOptionByLabel(findTestObject('Object Repository/EB-7 - Register for online banking/select_Product of interest EB7'), 'Home loan', false)
WebUI.verifyOptionPresentByLabel(findTestObject('Object Repository/EB-7 - Register for online banking/select_Product of interest EB7'), 'General enquiry', false, 10)
WebUI.verifyOptionPresentByLabel(findTestObject('Object Repository/EB-7 - Register for online banking/select_Product of interest EB7'), 'Home loan', false, 10)
WebUI.verifyOptionPresentByLabel(findTestObject('Object Repository/EB-7 - Register for online banking/select_Product of interest EB7'), 'Personal loan', false, 10)
WebUI.verifyOptionPresentByLabel(findTestObject('Object Repository/EB-7 - Register for online banking/select_Product of interest EB7'), 'Current account', false, 10)
WebUI.closeBrowser()
