package qa;

import manzherok.at.service.DemoApi;
import manzherok.at.test.BaseTest;
import manzherok.at.util.Stash;
import manzherok.at.util.Tags;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag(Tags.API)
public class ApiDemoTest extends BaseTest {

    @Test
    public void apiDemo() {
        step(
                "Make GET",
                () -> {
                    DemoApi.getInventory(
                            specificationBuilder.empty().build()
                    );
                }
        );

        step(
                "Validation",
                () -> {
                    Stash.getInstance().getResponse()
                            .then()
                            .statusCode(HttpStatus.SC_OK);
                }
        );
    }
}
