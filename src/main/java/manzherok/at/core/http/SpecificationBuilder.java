package manzherok.at.core.http;

import io.restassured.http.Headers;
import io.restassured.specification.RequestSpecification;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;

public interface SpecificationBuilder {

    SpecificationBuilder empty();
    SpecificationBuilder withAuth();
    SpecificationBuilder withRawJsonBody(String body);
    SpecificationBuilder withJsonBody(@NotNull Body jsonBody);
    SpecificationBuilder withHeaders(@NotNull Headers headers);
    SpecificationBuilder withQueryParams(@NotNull HashMap<String, Object> params);

    RequestSpecification build();
}
