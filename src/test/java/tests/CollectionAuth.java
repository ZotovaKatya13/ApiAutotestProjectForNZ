package tests;

import builder.AuthRequestBuilder;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import pojo.auth.request.AuthRequest;
import pojo.auth.response.AuthSuccess;
import utils.SoftAssertHelper;

public class CollectionAuth extends BaseTest {
    private static String sharedCode; // Статическая переменная для шаринга кода между тестами

    @Test
    public void authValidCode(){
        AuthRequest request = AuthRequestBuilder.defaultRequest();
        request.setPhone("9696791313");
        Response response = auth.confirmCode(request);

        String code = response.getBody().asString().replaceAll("\\D+", "");
        SoftAssertHelper.verifyAll(softAssert -> {
            softAssert.assertEquals(response.getStatusCode(), 200);
            softAssert.assertFalse(code.isEmpty(), "Код не пришёл");
            softAssert.assertTrue(code.matches("\\d{4}"), "Код должен быть из 4 цифр");
        });
        System.out.println("Полученный код: " + code);

        // Сохраняем код для второго теста
        sharedCode = code;
    }

    @Test(dependsOnMethods = "authValidCode") // Зависимость от первого теста
    public void loginValidCode(){
        // Используем код из первого теста
        String fourDigitCode = sharedCode;

        Assert.assertNotNull(fourDigitCode, "Код не получен из первого теста");
        Assert.assertTrue(fourDigitCode.matches("\\d{4}"), "Код должен быть из 4 цифр");

        // Добавляем "1" в начало
        String fiveDigitCode = "1" + fourDigitCode;
        System.out.println("4-значный код из первого теста: " + fourDigitCode);
        System.out.println("5-значный код для логина: " + fiveDigitCode);

        // Логин с 5-значным кодом
        AuthRequest loginRequest = AuthRequest.builder()
                .code(fiveDigitCode)
                .deviceUuid("90a0dbc5-91b3-4454-8396-a60362ff3d26")
                .fz152Accepted(true)
                .phone("9696791313")
                .type(1)
                .build();

        AuthSuccess authSuccess = auth.login(loginRequest, AuthSuccess.class);
        Assert.assertNotNull(authSuccess, "Ответ не должен быть null");
        Assert.assertNotNull(authSuccess.getApiToken(), "Токен не получен");
        Assert.assertFalse(authSuccess.getApiToken().isEmpty(), "Токен пустой");
        System.out.println("Получен токен: " + authSuccess.getApiToken());
    }
}