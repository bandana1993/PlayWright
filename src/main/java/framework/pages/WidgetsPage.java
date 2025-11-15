package framework.pages;

import com.microsoft.playwright.Page;

public class WidgetsPage {
    private Page page;

    public WidgetsPage(Page page) { this.page = page; }

    public void openDatePicker() { page.navigate("https://demoqa.com/date-picker"); }

    public void pickDate(String date) {
        page.fill("#datePickerMonthYearInput", date); // e.g. 10/10/1990
    }

    public void openWidgets() { page.navigate("https://demoqa.com/widgets"); }
}
