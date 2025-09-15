import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser(null)

WebUI.navigateToUrl(url)

WebUI.click(findObjectByLocator('//*[@id=\'btn-make-appointment\']'))

WebUI.setText(findObjectByLocator('//*[@id=\'txt-username\']'), username)

WebUI.setEncryptedText(findObjectByLocator('//*[@id=\'txt-password\']'), password)

WebUI.click(findObjectByLocator('//*[@id=\'btn-login\']'))

WebUI.verifyTextPresent('Make Appointment', false)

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

