package org.example.tests.ui;

import org.example.tests.ui.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageUiTest extends UiTestBase {

    @Test
    public void homePageShowsPrimaryNavigation() {
        HomePage homePage = new HomePage(driver, wait);
        homePage.open(BASE_URL);

        Assert.assertTrue(homePage.isNavigationItemVisible("nav-home"));
        Assert.assertTrue(homePage.isNavigationItemVisible("nav-categories"));
        Assert.assertTrue(homePage.isNavigationItemVisible("nav-contact"));
        Assert.assertTrue(homePage.isNavigationItemVisible("nav-sign-in"));
    }

    @Test
    public void contactNavigationOpensContactRoute() {
        HomePage homePage = new HomePage(driver, wait);
        homePage.open(BASE_URL);
        homePage.openContactPage();

        Assert.assertTrue(driver.getCurrentUrl().endsWith("/contact"));
    }

    @Test
    public void homePageHasResponsiveViewportMetadata() {
        HomePage homePage = new HomePage(driver, wait);
        homePage.open(BASE_URL);

        Assert.assertTrue(
                homePage.getViewportMetadata().contains("width=device-width"),
                "Viewport metadata should scale the page to the device width"
        );
    }

    @Test
    public void homePageHasNoHorizontalOverflowOnDesktopOrMobile() {
        HomePage homePage = new HomePage(driver, wait);
        homePage.open(BASE_URL);

        driver.manage().window().setSize(new org.openqa.selenium.Dimension(1365, 900));
        Assert.assertFalse(homePage.hasHorizontalOverflow(), "Desktop layout overflows horizontally");

        driver.manage().window().setSize(new org.openqa.selenium.Dimension(390, 844));
        Assert.assertFalse(homePage.hasHorizontalOverflow(), "Mobile layout overflows horizontally");
    }
}
