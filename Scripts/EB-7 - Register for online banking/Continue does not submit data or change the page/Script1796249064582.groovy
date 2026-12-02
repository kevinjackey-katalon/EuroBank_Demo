import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.takeScreenshotAsCheckpoint('EB7 homepage before continue test navigation')
WebUI.click(findTestObject('Object Repository/EB-7 - Register for online banking/a_Register online'))
WebUI.takeScreenshotAsCheckpoint('EB7 registration page before continue')
String registrationUrl = WebUI.getUrl()
WebUI.click(findTestObject('Object Repository/EB-7 - Register for online banking/button_Continue'))
WebUI.takeScreenshotAsCheckpoint('EB7 registration page after continue')
WebUI.verifyEqual(WebUI.getUrl(), registrationUrl)
WebUI.verifyTextPresent('Register online', false)
WebUI.closeBrowser()
