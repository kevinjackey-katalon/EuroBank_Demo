import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// Step 1: Open the homepage.
WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.takeScreenshotAsCheckpoint('EB6 - homepage loaded')

// Step 2: Select the Current account tab.
WebUI.click(findTestObject('Object Repository/EB-6 - Compare account types (Basic, Current, Joint)/button_Current'))
WebUI.verifyElementVisible(findTestObject('Object Repository/EB-6 - Compare account types (Basic, Current, Joint)/a_Learn more (1)'))

WebUI.closeBrowser()