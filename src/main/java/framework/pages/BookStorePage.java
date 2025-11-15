package framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class BookStorePage {
    private Page page;
    private String searchBox = "#searchBox";
    private String bookRows = ".rt-tbody .rt-tr-group";

    public BookStorePage(Page page) { this.page = page; }

    public void open() { page.navigate("https://demoqa.com/books"); }

    public void searchBook(String term) {
        page.fill(searchBox, term);
    }

    public boolean isBookPresent(String title) {
        for (Locator row : page.locator(bookRows).all()) {
            String txt = row.textContent();
            if (txt != null && txt.contains(title)) return true;
        }
        return false;
    }
}
