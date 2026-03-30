package tests;

import builder.AuthRequestBuilder;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import pojo.auth.request.AuthRequest;
import utils.SoftAssertHelper;

public class CollectionAuth extends BaseTest {

    @Test
    public void authValidCode(){
        AuthRequest request = AuthRequestBuilder.defaultRequest();
        request.setPhone("9999999998");
        Response response = auth.confirmCode(request);

        String code = response.getBody().asString().replaceAll("\\D+", "");
        SoftAssertHelper.verifyAll(softAssert -> {
            softAssert.assertEquals(response.getStatusCode(), 200);
            softAssert.assertFalse(code.isEmpty(), "Код не пришёл");
            softAssert.assertTrue(code.matches("\\d{5}"), "Код не из 5 цифр");
        });
        System.out.println("Полученный код: " + code);

    }

    @Test
    public void loginValidCode(){
        AuthRequest request = AuthRequestBuilder.defaultRequest(token);
        Response response = auth.login(request, Response.class);

        Assert.assertEquals(response.getStatusCode(), 200);
    }
}
