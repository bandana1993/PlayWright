package framework.base;

import com.microsoft.playwright.*;

public class DriverFactory {
    private static final ThreadLocal<Playwright> PLAY = new ThreadLocal<>();
    private static final ThreadLocal<Browser> BROWSER = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> CTX = new ThreadLocal<>();
    private static final ThreadLocal<Page> PAGE = new ThreadLocal<>();

    public static void initDriver(String browserType, boolean headless) {
        PLAY.set(Playwright.create());
        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions().setHeadless(headless);
        switch (browserType.toLowerCase()) {
            case "firefox":
                BROWSER.set(PLAY.get().firefox().launch(options));
                break;
            case "webkit":
                BROWSER.set(PLAY.get().webkit().launch(options));
                break;
            default:
                BROWSER.set(PLAY.get().chromium().launch(options));
        }
        CTX.set(BROWSER.get().newContext());
        PAGE.set(CTX.get().newPage());
        PAGE.get().setDefaultTimeout(30000); // 10 seconds
        PAGE.get().setDefaultNavigationTimeout(30000);
    }

    public static Page page() {
        return PAGE.get();
    }

    public static void quitDriver() {
        try {
            if (PLAY.get() != null) PLAY.get().close();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            PLAY.remove();
            BROWSER.remove();
            CTX.remove();
            PAGE.remove();
        }
    }
}
