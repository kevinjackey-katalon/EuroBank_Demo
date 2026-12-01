import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')
WebUI.navigateToUrl('https://northbrook-demo-bank.vercel.app/')
WebUI.click(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/HomeLoanLearnMore_Css'))
WebUI.verifyMatch(WebUI.getUrl(), 'https://northbrook-demo-bank.vercel.app/#home-loan-details', false)
WebUI.verifyElementPresent(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/HomeLoansSectionHeading_Css'), 10)
WebUI.verifyElementText(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/HomeLoansSectionHeading_Css'), 'Home loans')
WebUI.verifyElementText(findTestObject('Object Repository/EB-1 - Home loan offer and online application entry point/HomeLoanDetailsDescription_Xpath'), 'Fixed and variable rate options are available for purchases, renovations and refinancing. Applications can be started online and completed with a branch adviser.')
WebUI.closeBrowser()