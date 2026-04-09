package tests;

import api.Auth;
import io.qameta.allure.restassured.AllureRestAssured;
import org.testng.annotations.BeforeSuite;
import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.filters;

public class BaseTest {

    protected String token;
    protected final Auth auth = new Auth();

    @BeforeSuite
    public void beforeSuite() {

        baseURI = "https://l10-ourgold.review.ourgold.ru/api/";
        filters(new AllureRestAssured());

//
//    @AfterTest
//    public void tearDown() {}
    }
}