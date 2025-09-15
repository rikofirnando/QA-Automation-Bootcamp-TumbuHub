import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.util.KeywordUtil

class Demo {
    @Keyword
    def hello() {
        KeywordUtil.logInfo('Hello World...')
    }
	
	@Keyword
	def helloUser(String user) {
		println "Hello "+user
	}
}
