import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.takeScreenshotAsCheckpoint('EB3_rewards_before_learn_more')
WebUI.click(findTestObject('Object Repository/EB-3 - Northbrook Rewards programme information/a_Learn more'))
WebUI.takeScreenshotAsCheckpoint('EB3_rewards_after_learn_more')
WebUI.verifyElementPresent(findTestObject('Object Repository/EB-3 - Northbrook Rewards programme information/div_rewards-details'), 10)
WebUI.verifyElementText(findTestObject('Object Repository/EB-3 - Northbrook Rewards programme information/div_rewards-details'), 'Merchant list: Harbour Grocers, City Fuel, Lakeside Pharmacy, Metro Travel.')
WebUI.closeBrowser()