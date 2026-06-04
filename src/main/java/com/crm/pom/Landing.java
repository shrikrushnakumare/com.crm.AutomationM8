package com.crm.pom;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Landing 
{
	public Landing(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath = "//a[text()='Features']")
	private WebElement features;
	
	public WebElement getFeatures() {
		return features;
	}
	@FindBy(xpath = "//a[text()='Demo']")
	private WebElement demo;
	
	public WebElement getDemo() {
		return demo;
	}
	@FindBy(xpath = "//a[text()='Marketplace']")
	private WebElement marketplace;
	
	public WebElement getMarketplace() {
		return marketplace;
	}
	@FindBy(xpath = "//a[text()='Blog']")
	private WebElement blog;
	
	public WebElement getBlog() {
		return blog;
	}
	@FindBy(xpath = "//a[text()='Download']")
	private WebElement download;
	
	public WebElement getDownload() {
		return download;
	}
	@FindBy(className = "dropdown")
	private WebElement resoures;
	
	public WebElement getResources() {
		return resoures;
	}
	@FindBy(className = "navbar-brand")
	private WebElement navBar;
	public WebElement getNavBar() {
		return navBar;
	}
	@FindBy(className = "chat-provider__trigger")
	private WebElement chatAi;
	public WebElement getChatAi() {
		return chatAi;
	}
	@FindBy(xpath = "//ul[@class='dropdown-menu']/li")
	private List<WebElement> resourceList;
	public List<WebElement> getResouceList() {
		return resourceList;
	}
	@FindBy(xpath = "//a[text()='Get Started']")
	private WebElement getStarted;
	public WebElement getGetStarted() {
		return getStarted;
	}
	@FindBy(xpath = "(//a[text()='Learn More'])[3]")
	private WebElement dedicatedSupport;
	public WebElement getDedicatedSupport() {
		return dedicatedSupport;
	}
	@FindBy(xpath = "(//a[text()='Learn More'])[1]")
	private WebElement communitySupport;
	public WebElement getCommunitySupport() {
		return communitySupport;
	}
	@FindBy(xpath = "//a[text()='Start now']")
	private WebElement startNow;
	public WebElement getStartNow() {
		return startNow;
	}
	@FindBy(xpath = "//a[text()='Quick Guide']")
	private WebElement quickGuide;
	public WebElement getQuickGuide() {
		return quickGuide;
	}
	@FindBy(xpath = "//a[text()='Free Download']")
	private WebElement freedownload;
	public WebElement getFreeDownload() {
		return freedownload;
	}
	@FindBy(xpath = "//a[text()='View Demo']")
	private WebElement viewDemo;
	public WebElement getVieweDmo() {
		return viewDemo;
	}
	@FindBy(xpath = "//a[text()='Visit Marketplace']")
	private WebElement visitMarketPlace;
	public WebElement getMarketPlace() {
		return visitMarketPlace;
	}
	@FindBy(xpath = "//a[text()='Visit All']")
	private WebElement visitAll;
	public WebElement getVisitAll() {
		return visitAll;
	}
	@FindBy(className = "btn-link")
	private WebElement loginLink;
	public WebElement getLoginLink() {
		return loginLink;
	}
	@FindBy(xpath = "//a[text()='Register']")
	private WebElement registerLink;
	public WebElement getRegisterLink() {
		return registerLink;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
