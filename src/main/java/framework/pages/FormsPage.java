package framework.pages;

import com.microsoft.playwright.Page;

public class FormsPage {
    private Page page;
    private String firstName = "#firstName";
    private String lastName = "#lastName";
    private String email = "#userEmail";
    private String genderRadio = "//label[text()='%s']";
    private String mobile = "#userNumber";
    private String submit = "#submit";

    public FormsPage(Page page) { this.page = page; }

    public void open() { page.navigate("https://demoqa.com/automation-practice-form"); }

    public void fillBasic(String fn, String ln, String mail, String gender, String mobileNo) {
        page.fill(firstName, fn);
        page.fill(lastName, ln);
        page.fill(email, mail);
        page.click(String.format(genderRadio, gender));
        page.fill(this.mobile, mobileNo);
    }

    public void submit() {
        page.click(submit);
    }
}
