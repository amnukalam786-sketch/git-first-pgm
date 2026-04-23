package Step_Def;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class demo {

	 WebDriver driver;
	 WebElement element;
	 
	 
@Given("open the browser")
public void open_the_browser()
{
    // Write code here that turns the phrase above into concrete actions
	System.out.println("inside step -browser is open");
       driver=new ChromeDriver();
}

@And("user is on google search page")
public void user_is_on_google_search_page() {
	System.out.println("inside step -user is on google search page");
    driver.get("https://www.google.com/");
}

@When("user enters a text in search box")
public void user_enters_a_text_in_search_box() 
{
	System.out.println("inside step -user enters a text in search box");
    element=driver.findElement(By.id("APjFqb"));
    element.sendKeys("pictures of flowers");
}

@And("hits enters")
public void hits_enters() {
	System.out.println("inside step -hits enters");
    element.submit();
}

@Then("user is navigated to search results")
public void user_is_navigated_to_search_results() 
{
	System.out.println("inside step -user is navigated to search results");
    System.out.println(driver.getTitle());
   //driver.getPageSource().contains("Log in");
}

}