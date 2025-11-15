package framework.pages;

import com.microsoft.playwright.Page;

public class AlertsPage {
    private Page page;

    public AlertsPage(Page page)


    { this.page = page;
    }

    public void open() {
        page.navigate("https://demoqa.com/alerts");
    }

    public void clickAlertButton() {

        page.click("#alertButton");
    }

    public String handleConfirmAndGetText() {
        page.onceDialog(dialog -> dialog.accept());
        page.click("#confirmButton");
        return "accepted";
    }
}
