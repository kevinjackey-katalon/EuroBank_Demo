import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// Step 1: Open the Northbrook Demo Bank homepage.
WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.takeScreenshotAsCheckpoint('EB4_online_banking_learn_more_homepage')

// Step 2: Select Learn more in the Online banking section.
WebUI.click(findTestObject('Object Repository/EB-4 Manual Test Cases - Initial Validation/a_Learn more'))
WebUI.takeScreenshotAsCheckpoint('EB4_online_banking_details_after_learn_more')

// Step 3: Verify the anchor URL and details box.
WebUI.verifyEqual(WebUI.getUrl(), 'https://northbrook-demo-bank.vercel.app/#online-banking-details')
WebUI.verifyElementPresent(findTestObject('Object Repository/EB-4 Manual Test Cases - Initial Validation/div_online-banking-details'), 10)

WebUI.closeBrowser()
