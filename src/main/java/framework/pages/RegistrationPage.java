package framework.pages;

import com.microsoft.playwright.Page;

public class RegistrationPage {
    private Page page;
    private String newUserBtn = "#newUser";
    private String firstName = "#firstname";
    private String lastName = "#lastname";
    private String userName = "#userName";
    private String password = "#password";
    private String registerBtn = "#register";

    public RegistrationPage(Page page) { this.page = page; }

    public void open() {
        page.navigate("https://demoqa.com/register",
                new Page.NavigateOptions().setTimeout(90000)); // 60s

    }

    public void register(String fn, String ln, String user, String pass) {
        // Note: demoqa register sometimes uses a modal; example flows may require captcha solving in real site
        page.fill(firstName, fn);
        page.fill(lastName, ln);
        page.fill(userName, user);
        page.fill(password, pass);
        page.click(registerBtn);
    }
}
