import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import internal.GlobalVariable as GlobalVariable

// Buka browser
WebUI.openBrowser('')

//WebUI.maximizeWindow()
// Akses URL
WebUI.navigateToUrl('https://serverjogja.xcodehoster.id/cgi-bin/form.sh')

// Isi form
WebUI.setText(findObjectByLocator('//*[@name=\'namedomain\']'), 'cilestri.')

WebUI.setText(findObjectByLocator('//*[@name=\'name\']'), 'cilestri')

WebUI.setEncryptedText(findObjectByLocator('//*[@name=\'password\']'), '62kjOeIB818OSR/Yuf6W0g==')

WebUI.setText(findObjectByLocator('//*[@name=\'email\']'), 'rikofirnando73@yahoo.com')

WebUI.setText(findObjectByLocator('//*[@name=\'wa\']'), '089629678468')

def data = findTestData('activation_codes')

int totalBaris = data.getRowNumbers()

for (int i = 1; i <= totalBaris; i++) {
    String activation_codes = data.getValue(1, i)

    KeywordUtil.logInfo(((((('=== Eksekusi kode aktivasi ke-' + i) + ' dari ') + totalBaris) + ': ') + activation_codes) + 
        ' ===')

    // Input kode
    WebUI.setText(findObjectByLocator('//*[@name=\'cek\']'), activation_codes)

    WebUI.click(findObjectByLocator('//*[@type=\'submit\']'))

    // Cek apakah muncul teks "Kode voucher tersebut sudah digunakan"
    if (WebUI.waitForElementPresent(findObjectByLocator('//*[contains(text(),\'Kode voucher tersebut sudah digunakan\')]'), 
        3, FailureHandling.OPTIONAL)) {
        KeywordUtil.logInfo(('❌ Kode ke-' + i) + ' sudah digunakan. Skip ke baris berikutnya.')

        WebUI.back()

        continue
        // Bisa kasih break kalau mau berhenti setelah ada yang berhasil
        // break
    } else {
        KeywordUtil.logInfo(('✅ Kode ke-' + i) + ' berhasil dipakai.')
    }
} // Fungsi buat bikin TestObject dari locator (XPath / CSS)

def findObjectByLocator(String locator) {
    TestObject testObject = new TestObject()

    if (locator.startsWith('/') || locator.startsWith('(')) {
        testObject.addProperty('xpath', ConditionType.EQUALS, locator)
    } else {
        testObject.addProperty('css', ConditionType.EQUALS, locator)
    }
    
    return testObject
}

