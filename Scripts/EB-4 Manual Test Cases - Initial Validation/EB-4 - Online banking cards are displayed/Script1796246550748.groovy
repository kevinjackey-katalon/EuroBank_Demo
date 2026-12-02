import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// Step 1: Open the Northbrook Demo Bank homepage.
WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.takeScreenshotAsCheckpoint('EB4_online_banking_cards_homepage')

// Step 2: Verify the View accounts, cards and loans card.
WebUI.verifyElementText(findTestObject('Object Repository/EB-4 Manual Test Cases - Initial Validation/h3_View accounts, cards and loans'), 'View accounts, cards and loans')

// Step 3: Verify the Make payments card.
WebUI.verifyElementText(findTestObject('Object Repository/EB-4 Manual Test Cases - Initial Validation/h3_Make payments'), 'Make payments')

// Step 4: Verify the Transfer funds card.
WebUI.verifyElementText(findTestObject('Object Repository/EB-4 Manual Test Cases - Initial Validation/h3_Transfer funds'), 'Transfer funds')

WebUI.closeBrowser()
