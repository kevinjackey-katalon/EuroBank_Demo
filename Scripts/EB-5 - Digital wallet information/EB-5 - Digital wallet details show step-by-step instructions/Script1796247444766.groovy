import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// Step 1: Open the Northbrook Demo Bank homepage.
WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.takeScreenshotAsCheckpoint('EB5_digital_wallet_details_homepage')

// Step 2: Navigate to the digital wallet details using Learn more.
WebUI.click(findTestObject('Object Repository/EB-5 - Digital wallet information/a_Learn more'))
WebUI.takeScreenshotAsCheckpoint('EB5_digital_wallet_details_section')

// Step 3: Verify the digital wallet details instructions.
WebUI.verifyElementText(findTestObject('Object Repository/EB-5 - Digital wallet information/p_Digital wallet details_ step-by-step instructi'), 'Digital wallet details: step-by-step instructions for adding a card to your device.')

// Step 4: Close the browser.
WebUI.closeBrowser()