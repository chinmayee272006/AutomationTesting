
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HotelTest {

    WebDriver driver = new ChromeDriver();

    String url = "file:///C:/Users/HP/eclipse-workspace/HotelAutomation/src/main/java/hotelfile/index.html";

    // Open browser
    @BeforeClass
    public void openBrowser() {
        driver.manage().window().maximize();

    }
    // Open website before every test
    @BeforeMethod
    public void openWebsite() {
        driver.get(url);
    }
    // Test 1: Website title
    @Test
    public void testTitle() {
        String title = driver.getTitle();
        Assert.assertEquals(title, "Hotel Reservation System");
        System.out.println("Test 1: Title test passed");
    }
    // Test 2: Customer name
    @Test
    public void testName() {
        WebElement name = driver.findElement(By.id("name"));
        name.sendKeys("Seema");
        Assert.assertEquals(name.getAttribute("value"), "Seema");
        System.out.println("Test 2: Name test passed");
    }

    // Test 3: Email
    @Test
    public void testEmail() {
        WebElement email = driver.findElement(By.id("email"));
        email.sendKeys("test@gmail.com");
        Assert.assertEquals(email.getAttribute("value"), "test@gmail.com");
        System.out.println("Test 3: Email test passed");
    }

    // Test 4: Room selection
    @Test
    public void testRoom() {
        WebElement room = driver.findElement(By.id("room"));
        room.sendKeys("Double");
        Assert.assertEquals(room.getAttribute("value"), "Double");
        System.out.println("Test 4: Room selection passed");
    }

    // Test 5: Checkbox
    @Test
    public void testCheckbox() {
        WebElement checkbox = driver.findElement(By.id("terms"));
        checkbox.click();
        Assert.assertTrue(checkbox.isSelected());
        System.out.println("Test 5: Checkbox test passed");
    }

    // Test 6: Book Room button
    @Test
    public void testBookRoom() {
        driver.findElement(By.id("name")).sendKeys("Chinmayee");
        driver.findElement(By.id("email")).sendKeys("test@gmail.com");
        driver.findElement(By.id("room")).sendKeys("Single");
        driver.findElement(By.id("checkin")).sendKeys("2026-12-20");
        driver.findElement(By.id("checkout")).sendKeys("2026-12-22");
        driver.findElement(By.id("terms")).click();
        driver.findElement(By.xpath("//button[text()='Book Room']")).click();
        String message = driver.findElement(By.id("message")).getText();
        Assert.assertTrue(message.contains("booked successfully"));
        System.out.println("Test 6: Booking test passed");
    }

    // Test 7: Clear button
    @Test
    public void testClearButton() {
        driver.findElement(By.id("name")).sendKeys("Chinmayee");
        driver.findElement(By.xpath("//button[text()='Clear']")).click();
        String value = driver.findElement(By.id("name")).getAttribute("value");
        Assert.assertEquals(value, "");
        System.out.println("Test 7: Clear button test passed");
    }

    // Test 8: Navigation and refresh
    @Test
    public void testNavigation() {
        driver.navigate().refresh();
        Assert.assertEquals(driver.getTitle(), "Hotel Reservation System");
        System.out.println("Test 8: Navigation test passed");
    }

    // Test 9: Browser management
    @Test(priority = 9)
    public void testManage() {
        driver.manage().window().maximize();
        int width = driver.manage().window().getSize().getWidth();
        Assert.assertTrue(width > 0);
        System.out.println("Test 9: Manage test passed");
    }

    // Test 10: Browser windows
    @Test
    public void testWindows() {
        String window = driver.getWindowHandle();
        Assert.assertNotNull(window);
        Assert.assertEquals(driver.getWindowHandles().size(), 1);
        System.out.println("Test 10: Windows test passed");
    }

    // Close browser after all tests
    @AfterClass
    public void closeBrowser() {
        driver.quit();
        }
    }
