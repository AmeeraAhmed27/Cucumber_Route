package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
    private WebDriver driver;

    private WebDriverWait wait;
    // Constructor
    public LoginPage(WebDriver driver){
        this.driver = driver;
        //wait=
    }
    private By usernameField = By.xpath( "//input [@name = 'username'");

    private By passwordField = By.xpath ("//input [@placeholder= Password'");
    private By paceTitle = By. xpath( " //h5");
    private By LoginButton = By. xpath (" //button[atype='submit']");

    // Actions
    public LoginPage enterUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
        return this; // method chaining → allows us to call multiple methods in a single line
    }
        public LoginPage enterPassword(String password){

        driver. findElement(passwordField) .sendKeys(password);
        return this;
    }
    public LoginPage clickLoginButton(){
        driver. findElement(LoginButton). click();
        return this;
    }

    public LoginPage assertOnPageTitle() {

    return this;
    }

}

