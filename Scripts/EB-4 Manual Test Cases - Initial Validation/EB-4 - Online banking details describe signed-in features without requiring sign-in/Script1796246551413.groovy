import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// Step 1: Open the Northbrook Demo Bank homepage.
WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.takeScreenshotAsCheckpoint('EB4_online_banking_details_homepage')

// Step 2: Verify that the details box is visible without signing in.
WebUI.verifyElementPresent(findTestObject('Object Repository/EB-4 Manual Test Cases - Initial Validation/div_online-banking-details'), 10)
WebUI.verifyElementText(findTestObject('Object Repository/EB-4 Manual Test Cases - Initial Validation/p_Online banking details_ sign in to view your f'), 'Online banking details: sign in to view your full transaction history, schedule payments, and manage your accounts.')

WebUI.closeBrowser()
