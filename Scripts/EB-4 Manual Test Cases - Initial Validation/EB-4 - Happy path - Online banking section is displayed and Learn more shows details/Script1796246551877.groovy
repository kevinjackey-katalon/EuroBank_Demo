import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// Step 1: Open the Northbrook Demo Bank homepage.
WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.takeScreenshotAsCheckpoint('EB4_online_banking_happy_path_homepage')

// Step 2: Verify the Online banking heading and introduction.
WebUI.verifyElementText(findTestObject('Object Repository/EB-4 Manual Test Cases - Initial Validation/h2_Online banking'), 'Online banking')
WebUI.verifyElementText(findTestObject('Object Repository/EB-4 Manual Test Cases - Initial Validation/p_Manage your day-to-day banking online, at any'), 'Manage your day-to-day banking online, at any time, from your computer.')

// Step 3: Verify all three Online banking cards.
WebUI.verifyElementText(findTestObject('Object Repository/EB-4 Manual Test Cases - Initial Validation/h3_View accounts, cards and loans'), 'View accounts, cards and loans')
WebUI.verifyElementText(findTestObject('Object Repository/EB-4 Manual Test Cases - Initial Validation/h3_Make payments'), 'Make payments')
WebUI.verifyElementText(findTestObject('Object Repository/EB-4 Manual Test Cases - Initial Validation/h3_Transfer funds'), 'Transfer funds')

// Step 4: Select Learn more and verify the details.
WebUI.click(findTestObject('Object Repository/EB-4 Manual Test Cases - Initial Validation/a_Learn more'))
WebUI.takeScreenshotAsCheckpoint('EB4_online_banking_happy_path_details')
WebUI.verifyEqual(WebUI.getUrl(), 'https://northbrook-demo-bank.vercel.app/#online-banking-details')
WebUI.verifyElementText(findTestObject('Object Repository/EB-4 Manual Test Cases - Initial Validation/p_Online banking details_ sign in to view your f'), 'Online banking details: sign in to view your full transaction history, schedule payments, and manage your accounts.')

WebUI.closeBrowser()
