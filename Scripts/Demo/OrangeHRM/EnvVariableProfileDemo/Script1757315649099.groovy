import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import internal.GlobalVariable as GlobalVariable

WebUI.openBrowser(null)

WebUI.navigateToUrl(GlobalVariable.urlOrangeHRM)

WebUI.setText(findTestObject('OrangHRM/Page_OrangeHRM/input_Username_username'), GlobalVariable.usernameOrangeHRM)

WebUI.setEncryptedText(findTestObject('OrangHRM/Page_OrangeHRM/input_Password_password'), GlobalVariable.passwordOrangeHRM)

WebUI.click(findTestObject('Object Repository/OrangHRM/Page_OrangeHRM/button_Password_oxd-button oxd-button--medi_8860b7'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.verifyTextPresent('Dashboard', false)

WebUI.verifyElementPresent(findTestObject('OrangHRM/Page_OrangeHRM/div_Upgrade_orangehrm-dashboard-widget-header'), 0)

WebUI.takeScreenshot(null)

WebUI.delay(2)

WebUI.closeBrowser(FailureHandling.STOP_ON_FAILURE)

