package com.spicejet;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SpiceJetCalendarAutomation {

	public static void main(String[] args) {

		ChromeOptions chromeoptions = new ChromeOptions();
		chromeoptions.addArguments("--start-maximized");

		WebDriver wd = new ChromeDriver(chromeoptions);
		WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(30));

		wd.get("https://www.spicejet.com");

		By fromCityTextBoxLocator = By.xpath("//div[text()='From']/following-sibling::div//input");
		WebElement fromCityTextBox = wait.until(ExpectedConditions.visibilityOfElementLocated(fromCityTextBoxLocator));
		fromCityTextBox.sendKeys("Mum");

		By toCityTextBoxLocator = By.xpath("//div[text()='To']/following-sibling::div//input");
		WebElement toCityTextBox = wait.until(ExpectedConditions.visibilityOfElementLocated(toCityTextBoxLocator));
		toCityTextBox.sendKeys("Pun");

		By calendarPickerLocator = By.xpath("//div[@data-testid='undefined-calendar-picker']");
		WebElement calendarPicker = wait.until(ExpectedConditions.visibilityOfElementLocated(calendarPickerLocator));

		By nextButtonLocator = By.xpath(".//*[local-name()='svg']");
		WebElement nextButton = calendarPicker.findElement(nextButtonLocator);
		nextButton.click();

		LocalDate date = LocalDate.now();
		date = date.plusMonths(2);
		System.out.println(date);
		String month = date.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
		int year = date.getYear();
		int day = date.getDayOfMonth();

		By monthCalendarLocator = By.xpath("//div[@data-testid='undefined-month-" + month + "-2025']");
		WebElement monthCalendar = wait.until(ExpectedConditions.visibilityOfElementLocated(monthCalendarLocator));

		By dateLocator = By.xpath(".//div[@data-testid='undefined-calendar-day-" + day + "']");
		monthCalendar.findElement(dateLocator).click();

	}

}
