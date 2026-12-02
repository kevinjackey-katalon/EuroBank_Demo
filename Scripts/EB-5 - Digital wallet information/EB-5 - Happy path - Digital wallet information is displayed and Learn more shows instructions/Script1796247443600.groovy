import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// Step 1: Open the Northbrook Demo Bank homepage.
WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.takeScreenshotAsCheckpoint('EB5_digital_wallet_happy_path_homepage')

// Step 2: Verify the Digital wallets heading and introduction.
WebUI.verifyElementText(findTestObject('Object Repository/EB-5 - Digital wallet information/h2_Digital wallets'), 'Digital wallets')
WebUI.verifyElementText(findTestObject('Object Repository/EB-5 - Digital wallet information/p_Add your Northbrook card to a digital wallet o'), 'Add your Northbrook card to a digital wallet on a compatible smartphone or smartwatch and pay with a tap. Contactless payments are quick and simple.')

// Step 3: Select Learn more and verify the digital wallet details.
WebUI.click(findTestObject('Object Repository/EB-5 - Digital wallet information/a_Learn more'))
WebUI.takeScreenshotAsCheckpoint('EB5_digital_wallet_happy_path_details')
WebUI.verifyEqual(WebUI.getUrl(), 'https://northbrook-demo-bank.vercel.app/#digital-wallet-details')
WebUI.verifyElementText(findTestObject('Object Repository/EB-5 - Digital wallet information/p_Digital wallet details_ step-by-step instructi'), 'Digital wallet details: step-by-step instructions for adding a card to your device.')

// Step 4: Close the browser.
WebUI.closeBrowser()