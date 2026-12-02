import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// Step 1: Navigate to the homepage.
WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')

// Step 2: Select Apply for a home loan in the hero.
WebUI.click(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/a_Apply for a home loan'))

// Step 3: Verify the registration URL.
WebUI.verifyMatch(WebUI.getUrl(), 'https://northbrook-demo-bank.vercel.app/register.html?product=home-loan', false)

// Step 4: Verify the registration heading.
WebUI.verifyElementText(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/h2_Register online'), 'Register online')

// Step 5: Verify Home loan is selected in Product of interest.
WebUI.verifyOptionSelectedByLabel(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/EB1_ProductOfInterest'), 'Home loan', false, 10)

WebUI.closeBrowser()