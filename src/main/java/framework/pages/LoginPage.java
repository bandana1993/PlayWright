package framework.pages;

import com.microsoft.playwright.Page;

public class LoginPage {
    private Page page;
    private String userField = "#userName";
    private String passField = "#password";
    private String loginBtn = "#login";

    public LoginPage(Page page) { this.page = page; }

    public void open() { page.navigate("https://demoqa.com/login"); }

    public void login(String user, String pass) {
        page.fill(userField, user);
        page.fill(passField, pass);
        page.click(loginBtn);
    }
}
