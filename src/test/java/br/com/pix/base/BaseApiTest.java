package br.com.pix.base;



import br.com.pix.config.EnvironmentConfig;
import br.com.pix.filters.ExtentRestAssuredFilter;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;

public abstract class BaseApiTest {

    protected RequestSpecification requestSpec;

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = EnvironmentConfig.get("base.url");

        requestSpec = new RequestSpecBuilder()
                .setBaseUri(RestAssured.baseURI)
                .setContentType(ContentType.JSON)
                .addFilter(new ExtentRestAssuredFilter())
                .build();
    }
}
