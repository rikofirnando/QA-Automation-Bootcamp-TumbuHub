import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser(null)

WebUI.navigateToUrl("https://katalon-demo-cura.herokuapp.com/")

WebUI.click(findObjectByLocator("//*[@id='btn-make-appointment']"))

WebUI.setText(findObjectByLocator("//*[@id='txt-username']"), "John Doe")

WebUI.setEncryptedText(findObjectByLocator("//*[@id='txt-password']"), "g3/DOGG74jC3Flrr3yH+3D/yKbOqqUNM")

WebUI.click(findObjectByLocator("//*[@id='btn-login']"))

WebUI.verifyTextPresent("Make Appointment", false)

WebUI.delay(2)

WebUI.closeBrowser()

def findObjectByLocator(String locator) {
	TestObject testObject = new TestObject()

	if (locator.startsWith('/') || locator.startsWith('(')) {
		testObject.addProperty('xpath', ConditionType.EQUALS, locator)
	} else {
		testObject.addProperty('css', ConditionType.EQUALS, locator)
	}
	
	return testObject
}
