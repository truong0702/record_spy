import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('')

WebUI.navigateToUrl('https://saleserpdemo.bdtask-demo.com/v10_demo/login')

WebUI.setText(findTestObject('Page_/input_Email'), 'admin@gmail.com')

WebUI.click(findTestObject('Page_/input_Password'))

WebUI.setEncryptedText(findTestObject('Page_/input_Password'), 'aeHFOx8jV/A=')

WebUI.click(findTestObject('Page_/button_Login'))

WebUI.click(findTestObject('Page_Dashboard/a_Sale'))

WebUI.click(findTestObject('Page_Dashboard/a_New Sale'))

WebUI.click(findTestObject('Page_Add Invoice/input_Customer Name_Phone'))

WebUI.click(findTestObject('Page_Add Invoice/i_ti-plus m-r-2'))

WebUI.setText(findTestObject('Page_Add Invoice/input_Customer Name'), 'Test1')

WebUI.setText(findTestObject('Page_Add Invoice/input_Customer Email'), 'test1@gmail.com')

WebUI.setText(findTestObject('Page_Add Invoice/input_Customer Mobile'), '0987654321')

WebUI.setText(findTestObject('Page_Add Invoice/textarea_Customer Address'), 'HCM')

WebUI.click(findTestObject('Page_Add Invoice/input_btn btn-success'))

WebUI.setText(findTestObject('Page_Add Invoice/input_Customer Name_Phone'), 'Test1')

WebUI.click(findTestObject('Page_Add Invoice/input_add_invoice'))

WebUI.click(findTestObject('Page_Add Invoice/input_Product Name'))

WebUI.doubleClick(findTestObject('Page_Add Invoice/input_Product Name'))

WebUI.setText(findTestObject('Page_Add Invoice/input_Product Name'), 'a')

WebUI.click(findTestObject('Page_Add Invoice/div_ui-id-2'))

WebUI.click(findTestObject('Page_Add Invoice/b_presentation'))

WebUI.click(findTestObject('Page_Add Invoice/span_Select option'))

WebUI.setText(findTestObject('Page_Add Invoice/input_textbox'), '')

WebUI.setText(findTestObject('Page_Add Invoice/input_0'), '10')

WebUI.click(findTestObject('Page_Add Invoice/input_add_invoice'))

WebUI.setText(findTestObject('Page_Add Invoice/input_0'), '1')

WebUI.click(findTestObject('Page_Add Invoice/input_add_invoice'))

WebUI.click(findTestObject('Page_Add Invoice/span_presentation'))

WebUI.mouseOver(findTestObject('Page_Add Invoice/li_select2-multipaytype-h5-result-9v0k-1020501'))

WebUI.click(findTestObject('Page_Add Invoice/li_select2-multipaytype-h5-result-9v0k-1020501'))

WebUI.click(findTestObject('Page_Add Invoice/button_add_new_payment_type'))

WebUI.click(findTestObject('Page_Add Invoice/input_add_invoice'))

WebUI.click(findTestObject('Page_Add Invoice/input_grandTotal'))

WebUI.doubleClick(findTestObject('Page_Add Invoice/input_grandTotal'))

WebUI.click(findTestObject('Page_Add Invoice/i_fa fa-plus'))

WebUI.click(findTestObject('Page_Add Invoice/i_fa fa-close'))

WebUI.click(findTestObject('Page_Add Invoice/input_add_invoice'))

WebUI.click(findTestObject('Page_Add Invoice/th_Batch No'))

WebUI.click(findTestObject('Page_Add Invoice/span_presentation_1'))

WebUI.click(findTestObject('Page_Add Invoice/li_No results found'))

WebUI.setText(findTestObject('Page_Add Invoice/input_Product Name'), '')

WebUI.click(findTestObject('Page_Add Invoice/div_ui-id-38'))

WebUI.click(findTestObject('Page_Add Invoice/span_presentation_1'))

WebUI.click(findTestObject('Page_Add Invoice/input_add_invoice'))

