import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.takeScreenshotAsCheckpoint('EB3_rewards_happy_path_homepage')
WebUI.verifyElementText(findTestObject('Object Repository/EB-3 - Northbrook Rewards programme information/h2_Northbrook Rewards'), 'Northbrook Rewards')
WebUI.verifyElementText(findTestObject('Object Repository/EB-3 - Northbrook Rewards programme information/p_Earn reward points on everyday card spending a'), 'Earn reward points on everyday card spending and redeem them for account credit.')
WebUI.verifyElementPresent(findTestObject('Object Repository/EB-3 - Northbrook Rewards programme information/ul_Earn one point for every euro spent at partic'), 10)
WebUI.verifyElementPresent(findTestObject('Object Repository/EB-3 - Northbrook Rewards programme information/a_Learn more'), 10)
WebUI.click(findTestObject('Object Repository/EB-3 - Northbrook Rewards programme information/a_Learn more'))
WebUI.takeScreenshotAsCheckpoint('EB3_rewards_details_after_learn_more')
WebUI.verifyElementPresent(findTestObject('Object Repository/EB-3 - Northbrook Rewards programme information/div_rewards-details'), 10)
WebUI.verifyElementText(findTestObject('Object Repository/EB-3 - Northbrook Rewards programme information/div_rewards-details'), 'Merchant list: Harbour Grocers, City Fuel, Lakeside Pharmacy, Metro Travel.')
WebUI.closeBrowser()