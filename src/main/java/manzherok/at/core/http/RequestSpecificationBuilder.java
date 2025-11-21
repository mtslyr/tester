package manzherok.at.core.http;

import io.restassured.http.ContentType;
import io.restassured.http.Headers;
import io.restassured.specification.RequestSpecification;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;

import static io.restassured.RestAssured.given;

public class RequestSpecificationBuilder implements SpecificationBuilder {
    private static final Logger log = LoggerFactory.getLogger(RequestSpecificationBuilder.class);

    private RequestSpecification spec;

    public RequestSpecificationBuilder() {
        this.spec = given();
    }

    public SpecificationBuilder empty() {
        return this;
    }

    @Override
    public SpecificationBuilder withAuth() {
        // TODO опеределить метод аутентификации
        return this;
    }

    @Override
    public SpecificationBuilder withRawJsonBody(String jsonBody) {
        this.spec
            .contentType(ContentType.JSON)
            .and()
            .body(jsonBody);
        return this;
    }

    @Override
    public SpecificationBuilder withJsonBody(Body jsonBody) {
        log.info("[JSON] {}", jsonBody.toPrettyString());
        this.spec
                .contentType(ContentType.JSON)
                .and()
                .body(jsonBody.toString());
        return this;
    }

    @Override
    public SpecificationBuilder withHeaders(@NotNull Headers headers) {
        this.spec.headers(headers);
        return this;
    }


    @Override
    public SpecificationBuilder withQueryParams(@NotNull HashMap<String, Object> params) {
        this.spec.queryParams(params);
        return this;
    }

    @Override
    public RequestSpecification build() {
        RequestSpecification finalSpecification = given().spec(this.spec);
        this.spec = given();
        return finalSpecification;
    }
}
