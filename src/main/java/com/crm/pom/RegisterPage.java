package com.crm.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage 
{
	public RegisterPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	

	@FindBy(xpath = "//a[text()='Register']")
	private WebElement registerLink;
	public WebElement getRegisterLink() {
		return registerLink;
	}
	@FindBy(id = "input-username")
	private WebElement userName;
	public WebElement getUsername() {
		return userName;
	}
	@FindBy(id = "input-firstname")
	private WebElement firstName;
	public WebElement getFirstName() {
		return firstName;
	}
	@FindBy(id = "input-lastname")
	private WebElement lastName;
	public WebElement getLastName() {
		return lastName;
	}
	@FindBy(id = "input-email")
	private WebElement email;
	public WebElement getEmail() {
		return email;
	}
	@FindBy(id = "input-country")
	private WebElement country;
	public WebElement getCountry() {
		return country;
	}
	@FindBy(id = "input-password")
	private WebElement password;
	public WebElement getPassword() {
		return password;
	}
	@FindBy(id="button-register")
	private WebElement registerButton;
	public WebElement getRegisterButton() {
		return registerButton;
	}
	

}
