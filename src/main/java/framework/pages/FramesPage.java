package framework.pages;

import com.microsoft.playwright.Frame;
import com.microsoft.playwright.Page;

public class FramesPage {
    private Page page;

    public FramesPage(Page page) { this.page = page; }

    public void open() { page.navigate("https://demoqa.com/nestedframes"); }

    public String getInnerFrameText() {
        // demoqa nested frames example
        Frame parent = page.frameByUrl("frame1");
        if (parent != null) {
            Frame child = !parent.childFrames().isEmpty() ? parent.childFrames().get(0) : null;
            if (child != null) {
                return child.content();
            }
            return parent.content();
        }
        return "";
    }
}
