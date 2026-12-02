import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// Step 1: Open the Northbrook Demo Bank homepage.
WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.takeScreenshotAsCheckpoint('EB5_digital_wallet_heading_homepage')

// Step 2: Verify the Digital wallets heading.
WebUI.verifyElementText(findTestObject('Object Repository/EB-5 - Digital wallet information/h2_Digital wallets'), 'Digital wallets')

// Step 3: Verify the Digital wallets introduction.
WebUI.verifyElementText(findTestObject('Object Repository/EB-5 - Digital wallet information/p_Add your Northbrook card to a digital wallet o'), 'Add your Northbrook card to a digital wallet on a compatible smartphone or smartwatch and pay with a tap. Contactless payments are quick and simple.')

// Step 4: Close the browser.
WebUI.closeBrowser()