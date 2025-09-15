import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI


WebUI.openBrowser(null)

WebUI.navigateToUrl("https://opensource-demo.orangehrmlive.com/")

WebUI.setText(findObjectByLocator("//*[@name='username']"), "Admin")

WebUI.setEncryptedText(findObjectByLocator("//*[@name='password']"), "hUKwJTbofgPU9eVlw/CnDQ==")

WebUI.click(findObjectByLocator("//*[@type='submit']"))

//If you want to use Object Repository
//WebUI.click(findTestObject("Object Repository/OrangHRM/Page_OrangeHRM/button_Password_oxd-button oxd-button--medi_8860b7"))
//WebUI.click(findTestObject("Object Repository/OrangHRM/Page_OrangeHRM/button_Password_oxd-button oxd-button--medi_8860b7"), FailureHandling.STOP_ON_FAILURE)

WebUI.verifyElementPresent(findObjectByLocator("//*[text()='Dashboard']"), 0, FailureHandling.STOP_ON_FAILURE)
WebUI.verifyTextPresent("", false)

WebUI.closeBrowser()


// Fungsi buat bikin TestObject dari locator (XPath / CSS)
def findObjectByLocator(String locator) {
	TestObject testObject = new TestObject()

	if (locator.startsWith('/') || locator.startsWith('(')) {
		testObject.addProperty('xpath', ConditionType.EQUALS, locator)
	} else {
		testObject.addProperty('css', ConditionType.EQUALS, locator)
	}
	
	return testObject
}
