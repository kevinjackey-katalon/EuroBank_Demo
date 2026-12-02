import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// Step 1: Open the homepage.
WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.takeScreenshotAsCheckpoint('EB6 - homepage loaded')

// Step 2: Select Basic and open its details.
WebUI.click(findTestObject('Object Repository/EB-6 - Compare account types (Basic, Current, Joint)/button_Basic'))
WebUI.click(findTestObject('Object Repository/EB-6 - Compare account types (Basic, Current, Joint)/a_Learn more'))
WebUI.verifyMatch(WebUI.getUrl(), '.*#basic-details', true)
WebUI.takeScreenshotAsCheckpoint('EB6 - basic account details')

WebUI.closeBrowser()