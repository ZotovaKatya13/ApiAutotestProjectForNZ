package utils;

import org.testng.asserts.SoftAssert;

import java.util.function.Consumer;

public class SoftAssertHelper {
    public static void verifyAll(Consumer<SoftAssert> assertions) {
        SoftAssert softAssert = new SoftAssert();
        assertions.accept(softAssert);
        softAssert.assertAll();
    }
}
