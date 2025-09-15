import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.callTestCase(findTestCase('Demo/OrangeHRM/Login'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findObjectByLocator("//*[@class=\'oxd-icon bi-caret-down-fill oxd-userdropdown-icon\']"))

WebUI.click(findObjectByLocator("//*[@href=\'/web/index.php/auth/logout\']"))

WebUI.takeScreenshot()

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

