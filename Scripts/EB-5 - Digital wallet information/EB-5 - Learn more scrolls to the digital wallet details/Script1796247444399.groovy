import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// Step 1: Open the Northbrook Demo Bank homepage.
WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.takeScreenshotAsCheckpoint('EB5_digital_wallet_learn_more_homepage')

// Step 2: Select Learn more in the Digital wallets section.
WebUI.click(findTestObject('Object Repository/EB-5 - Digital wallet information/a_Learn more'))
WebUI.takeScreenshotAsCheckpoint('EB5_digital_wallet_learn_more_details')

// Step 3: Verify the page anchor and digital wallet details.
WebUI.verifyEqual(WebUI.getUrl(), 'https://northbrook-demo-bank.vercel.app/#digital-wallet-details')
WebUI.verifyElementVisible(findTestObject('Object Repository/EB-5 - Digital wallet information/p_Digital wallet details_ step-by-step instructi'))

// Step 4: Close the browser.
WebUI.closeBrowser()