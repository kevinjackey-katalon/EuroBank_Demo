import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.takeScreenshotAsCheckpoint('EB7 homepage before registration page navigation')
WebUI.click(findTestObject('Object Repository/EB-7 - Register for online banking/a_Register online'))
WebUI.takeScreenshotAsCheckpoint('EB7 registration page heading and introduction')
WebUI.verifyEqual(WebUI.getUrl(), 'https://northbrook-demo-bank.vercel.app/register.html')
WebUI.verifyTextPresent('Register online', false)
WebUI.verifyTextPresent('Start your online registration', false)
WebUI.closeBrowser()
