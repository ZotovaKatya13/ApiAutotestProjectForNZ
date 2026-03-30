package tests;

import api.Auth;
import builder.AuthRequestBuilder;
import io.qameta.allure.restassured.AllureRestAssured;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import pojo.auth.request.AuthRequest;
import pojo.auth.response.AuthSuccess;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.filters;

public class BaseTest {

    protected String token;
    protected final Auth auth = new Auth();

//    @BeforeTest
//    public void setUp() {
//        baseURI = "https://l10-ourgold.review.ourgold.ru/api/";
//        filters(new AllureRestAssured());
//    }

    @BeforeSuite
    public void beforeSuite() {
        baseURI = "https://l10-ourgold.review.ourgold.ru/api/";
        filters(new AllureRestAssured());
        AuthRequest request = AuthRequestBuilder.defaultRequest();
        String code = auth.confirmCode(request)
                .getBody().asString().replaceAll("\\D+", "");
        request = AuthRequestBuilder.defaultRequest(code);
        token = auth.login(request, AuthSuccess.class).getApiToken();
    }

    @AfterTest
    public void tearDown() {}
}
