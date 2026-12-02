import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.takeScreenshotAsCheckpoint('EB3_rewards_points_list')
WebUI.verifyElementPresent(findTestObject('Object Repository/EB-3 - Northbrook Rewards programme information/ul_Earn one point for every euro spent at partic'), 10)
WebUI.verifyElementText(findTestObject('Object Repository/EB-3 - Northbrook Rewards programme information/ul_Earn one point for every euro spent at partic'), 'Earn one point for every euro spent at participating merchants.\nRedeem points as credit on your card statement.\nSee the full list of participating merchants on the rewards details page.')
WebUI.closeBrowser()