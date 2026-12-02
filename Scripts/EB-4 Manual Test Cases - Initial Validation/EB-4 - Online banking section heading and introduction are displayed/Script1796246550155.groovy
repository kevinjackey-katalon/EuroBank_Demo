import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// Step 1: Open the Northbrook Demo Bank homepage.
WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.takeScreenshotAsCheckpoint('EB4_online_banking_heading_homepage')

// Step 2: Verify the Online banking section heading.
WebUI.verifyElementText(findTestObject('Object Repository/EB-4 Manual Test Cases - Initial Validation/h2_Online banking'), 'Online banking')

// Step 3: Verify the Online banking introduction.
WebUI.verifyElementText(findTestObject('Object Repository/EB-4 Manual Test Cases - Initial Validation/p_Manage your day-to-day banking online, at any'), 'Manage your day-to-day banking online, at any time, from your computer.')

WebUI.closeBrowser()
