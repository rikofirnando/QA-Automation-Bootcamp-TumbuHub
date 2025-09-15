package myApp

import com.kms.katalon.core.configuration.RunConfiguration

import denstoo.datasource.CSSheet
import internal.GlobalVariable

public class TumbuHub {
	static preperData() {
		CSSheet.spreadsheetId = GlobalVariable.spreadsheetId
		def data = CSSheet.parseKeyInFirstRow("Sheet1")
		data = data.find { it.env == RunConfiguration.getExecutionProfile()}
		GlobalVariable.data = data
	}
}