import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// Step 1: Navigate to the homepage.
WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')

// Step 2: Verify the hero heading.
WebUI.verifyElementText(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/h1_Plan your next home purchase'), 'Plan your next home purchase')

// Step 3: Verify the home-loan offer card heading.
WebUI.verifyElementText(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/h3_Start your home buying journey'), 'Start your home buying journey')

// Step 4: Verify the home-loan offer card description.
WebUI.verifyElementText(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/p_Get an estimate of how much you could borrow i'), 'Get an estimate of how much you could borrow in a few minutes.')

WebUI.closeBrowser()