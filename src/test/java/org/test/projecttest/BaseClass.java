package org.test.projecttest;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;

public class BaseClass {

//	public static void browserlaunch() {
	static WebDriver driver;

	// BROWSER LAUNCH
	public static WebDriver browserLaunch(String browser) {

		switch (browser) {
		case "chrome":
			driver = new ChromeDriver();
			break;                                  //Inheritance
		case "Edge":
			driver = new EdgeDriver();
			break;
		case "Safari":
			driver = new SafariDriver();
			break;
		case "Firefox":
			driver = new FirefoxDriver();
			break;
		default:
			System.err.println("Invalid Browser");
			throw new WebDriverException();
		}
		return driver;
	}

	// URLLAUNCH
	public static void urllaunch(String url) {
		driver.get(url);
	}

	// MAXWINDOW
	public static void Maxwindow() {
		driver.manage().window().maximize();

	}

	// WAITS
	public static void implicitWait(int sec) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(sec));
	}

	// CURRENTURL
	public static String getcurrenturl() {
		return driver.getCurrentUrl();
	}

	// SENDKEYS
	public static WebElement sendkeys(WebElement name, String str) {
		name.sendKeys(str);
		return name;
	}

	// ALERTS
	public static void okalert() {
		Alert alert = driver.switchTo().alert();
		alert.accept();

	}

	public static void dismissalert() {
		Alert alert = driver.switchTo().alert();
		alert.dismiss();
	}

	public static Alert alertsendkeys(String input) {
		Alert alert = driver.switchTo().alert();
		alert.sendKeys(input);
		return alert;
	}

	public static Alert alertgettext(String input) {
		Alert alert = driver.switchTo().alert();
		alert.sendKeys(input);
		return alert;
	}

	// SWITCH FRAME by index
	public static void indexFrame(int input) {
		driver.switchTo().frame(input);
	}

	// SWITCH FRAME by webelement
	public static void nameFrame(String name) {
		driver.switchTo().frame(name);
	}

	public static void idFrame(String id) {
		driver.switchTo().frame(id);
	}

	public static void WebEleFrame(WebElement wb) {
		driver.switchTo().frame(wb);
	}

	// SWITCH PARENT FRAME
	public static void parentFrame() {
		driver.switchTo().parentFrame();
	}

	public static void DefaultContent() {
		driver.switchTo().defaultContent();
	}

	// NAVIGATION
	public static void Forward() {
		driver.navigate().forward();
	}

	public static void Backward() {
		driver.navigate().back();
	}

	public static void refresh() {
		driver.navigate().refresh();
	}

	// ACTIONS
	public static void actionclick(WebElement e) {
		Actions a = new Actions(driver);
		a.click(e).perform();
	}

	public static void clickAndHold(WebElement src) {
		Actions a = new Actions(driver);
		a.clickAndHold(src).perform();
	}

	public static void DragAndDrop(WebElement src, WebElement target) {
		Actions a = new Actions(driver);
		a.dragAndDrop(src, target).perform();
	}

	public static void DragAndDropByIndex(WebElement name, int input1, int input2) {
		Actions a = new Actions(driver);
		a.dragAndDropBy(name, input1, input2).perform();
	}

	public static void MoveToWebElement(WebElement name) {
		Actions a = new Actions(driver);
		a.moveToElement(name).perform();
	}

	public static void RightClick(WebElement name) {
		Actions a = new Actions(driver);
		a.contextClick(name).perform();
	}

	public static void DoubleClick(WebElement name) {
		Actions a = new Actions(driver);
		a.doubleClick(name).perform();
	}

	// DROPDOWN HANDLING
	public static void Select() {
		Select s = new Select((WebElement) driver);
	}

	public static void selectbyindex(WebElement name, int index) {
		Select s = new Select(name);
		s.selectByIndex(index);
	}

	public static void selectbyvalue(WebElement name, String value) {
		Select s = new Select(name);
		s.selectByValue(value);
	}

	public static void selectbyvisibletext(WebElement name, String text) {
		Select s = new Select(name);
		s.selectByVisibleText(text);
	}
	public static void getSelectedOption(WebElement name) {
		Select s = new Select(name);
		s.getFirstSelectedOption();
	}
	
	//GET TEXT,ATTRIBUTE
	public static void getText(WebElement name) {
		name.getText();
	}
	public static void getAttribute(WebElement name, String value) {
		name.getAttribute(value);
	}
	
	// JS SENDKEYS
	public static void jssendkeys(String data, WebElement e) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("argumments[0],setAttribute('value','"+data+"')",e);	
	}
	
	
    //QUIT/CLOSE
	public static void close() {
		driver.close();
		
	}
	public static void quit() {
		driver.quit();
		
	}
	
	public static void ExcelData(String filename, String Sheets, int rows, int cells) throws IOException {
		String property = System.getProperty("user.dir");
		System.out.println(property);

		File f = new File(property + "\\src\\test\\resources\\"+filename+".xlsx");
		FileInputStream input = new FileInputStream(f);
		XSSFWorkbook book = new XSSFWorkbook(input);
		XSSFSheet sheet = book.getSheet(Sheets);
		XSSFRow row = sheet.getRow(rows);
		XSSFCell cellname = row.getCell(cells);
		
		
		
		int physicalNumberofCells = row.getPhysicalNumberOfCells();
		System.out.println(physicalNumberofCells);
		//Get all values from excel 
		for(int i=0; i<sheet.getPhysicalNumberOfRows();i++) {
			XSSFRow row2 = sheet.getRow(i);
			for(int j=0;j<4; j++) {
				System.out.println(row2.getCell(j));
			}
			System.out.println(" ");
		}
		System.out.println(cellname);
		
		//Data Format in EXCEL 
		
		String value =null;
		int celltype = cellname.getCellType();
		
		if(celltype==1)
		{
			value = cellname.getStringCellValue();
			
		}
		else {
			if(DateUtil.isCellDateFormatted(cellname)) {
		
			Date date = cellname.getDateCellValue();
			SimpleDateFormat simpledateformat = new SimpleDateFormat("dd-MM-yyyy");
			value = simpledateformat.format(date);
			
		}
		else {
			double numeric = cellname.getNumericCellValue();
			long num = (long) numeric ; 
			value = String.valueOf(num);
			
			
		}

	}
        return;
	}}
