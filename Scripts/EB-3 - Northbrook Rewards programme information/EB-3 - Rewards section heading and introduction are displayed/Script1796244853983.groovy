import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.takeScreenshotAsCheckpoint('EB3_rewards_homepage_heading')
WebUI.verifyElementPresent(findTestObject('Object Repository/EB-3 - Northbrook Rewards programme information/h2_Northbrook Rewards'), 10)
WebUI.verifyElementText(findTestObject('Object Repository/EB-3 - Northbrook Rewards programme information/h2_Northbrook Rewards'), 'Northbrook Rewards')
WebUI.verifyElementPresent(findTestObject('Object Repository/EB-3 - Northbrook Rewards programme information/p_Earn reward points on everyday card spending a'), 10)
WebUI.verifyElementText(findTestObject('Object Repository/EB-3 - Northbrook Rewards programme information/p_Earn reward points on everyday card spending a'), 'Earn reward points on everyday card spending and redeem them for account credit.')
WebUI.closeBrowser()