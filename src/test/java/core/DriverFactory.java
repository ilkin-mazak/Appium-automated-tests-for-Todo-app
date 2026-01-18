package core;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.URL;
import java.time.Duration;

public class DriverFactory {

    public static AndroidDriver create() {
        try {
            DesiredCapabilities caps = new DesiredCapabilities();

            caps.setCapability("platformName", "Android");
            caps.setCapability("appium:automationName", "UiAutomator2");

            caps.setCapability("appium:deviceName", "emulator-5554");
            caps.setCapability("appium:udid", "emulator-5554");

            caps.setCapability("appium:appPackage",
                    "com.example.android.architecture.blueprints.main");
            caps.setCapability("appium:appActivity",
                    "com.example.android.architecture.blueprints.todoapp.TodoActivity");

            caps.setCapability("appium:noReset", false);
            caps.setCapability("appium:newCommandTimeout", 120);

            AndroidDriver driver =
                    new AndroidDriver(new URL("http://127.0.0.1:4723/"), caps);

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
            return driver;

        } catch (Exception e) {
            throw new RuntimeException("Failed to create AndroidDriver", e);
        }
    }
}
