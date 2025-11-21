package manzherok.at.core.http;

import io.restassured.RestAssured;
import io.restassured.config.JsonConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.path.json.config.JsonPathConfig;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import manzherok.at.util.Stash;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.jetbrains.annotations.NotNull;

import java.util.function.Function;

import static io.restassured.RestAssured.given;

public class HttpClient {

    private static final Logger log = LoggerFactory.getLogger(HttpClient.class);

    static {
        // При работе с дробными числами (координаты), по умолчанию RestAssured
        // их сокращает. Чтобы этого избежать, используем принудительно тип Double
        JsonConfig jsonConfig = JsonConfig
            .jsonConfig()
            .numberReturnType(JsonPathConfig.NumberReturnType.DOUBLE);

        RestAssured.config = RestAssuredConfig
            .config()
            .jsonConfig(jsonConfig);

    }

    private static RequestSpecification getCurrentSpec() {
        log.info("[==== HTTP REQUEST ====]");
        return given()
            .relaxedHTTPSValidation()
            .log()
            .all();
    }

    public static Response sendGet(@NotNull Function<RequestSpecification, RequestSpecification> specBuilder,
                                   @NotNull String url) {
        RequestSpecification spec = specBuilder.apply(getCurrentSpec());
        Response response = spec.get(url);
        logResponse(response);
        Stash.getInstance().saveResponse(response);

        return Stash.getInstance().getResponse();
    }

    public static Response sendPost(@NotNull Function<RequestSpecification, RequestSpecification> specBuilder,
                                    @NotNull String url) {
        RequestSpecification spec = specBuilder.apply(getCurrentSpec());
        Response response = spec.post(url);
        Stash.getInstance().saveResponse(response);
        logResponse(response);

        return Stash.getInstance().getResponse();
    }

    public static Response sendPut(@NotNull Function<RequestSpecification, RequestSpecification> specBuilder,
                                   @NotNull String url) {
        RequestSpecification spec = specBuilder.apply(getCurrentSpec());
        Response response = spec.put(url);
        logResponse(response);
        Stash.getInstance().saveResponse(response);

        return Stash.getInstance().getResponse();
    }

    public static Response sendDelete(@NotNull Function<RequestSpecification, RequestSpecification> specBuilder,
                                      @NotNull String url) {
        RequestSpecification spec = specBuilder.apply(getCurrentSpec());
        Response response = spec.delete(url);
        logResponse(response);
        Stash.getInstance().saveResponse(response);

        return Stash.getInstance().getResponse();
    }

    public static Response sendPatch(@NotNull Function<RequestSpecification, RequestSpecification> specBuilder,
                                     @NotNull String url) {
        RequestSpecification spec = specBuilder.apply(getCurrentSpec());
        Response response = spec.patch(url);
        logResponse(response);
        Stash.getInstance().saveResponse(response);

        return Stash.getInstance().getResponse();
    }

    private static void logResponse(Response resp) {
        log.info("[==== HTTP RESPONSE ====]");
        resp.then().log().all();
    }
}