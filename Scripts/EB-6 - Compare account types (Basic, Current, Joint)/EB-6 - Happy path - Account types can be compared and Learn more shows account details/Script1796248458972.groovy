import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// Step 1: Open the Northbrook Demo Bank homepage.
WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.takeScreenshotAsCheckpoint('EB6 - homepage loaded')

// Step 2: Select Current and open its details.
WebUI.click(findTestObject('Object Repository/EB-6 - Compare account types (Basic, Current, Joint)/button_Current'))
WebUI.click(findTestObject('Object Repository/EB-6 - Compare account types (Basic, Current, Joint)/a_Learn more (1)'))
WebUI.verifyMatch(WebUI.getUrl(), '.*#current-details', true)
WebUI.takeScreenshotAsCheckpoint('EB6 - current account details')

// Step 3: Return to the homepage and select Joint.
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.takeScreenshotAsCheckpoint('EB6 - homepage after return')
WebUI.click(findTestObject('Object Repository/EB-6 - Compare account types (Basic, Current, Joint)/button_Joint'))
WebUI.click(findTestObject('Object Repository/EB-6 - Compare account types (Basic, Current, Joint)/a_Learn more (2)'))
WebUI.verifyMatch(WebUI.getUrl(), '.*#joint-details', true)
WebUI.takeScreenshotAsCheckpoint('EB6 - joint account details')

WebUI.closeBrowser()