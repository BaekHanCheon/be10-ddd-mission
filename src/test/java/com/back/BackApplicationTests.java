package com.back;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(
    webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT,
    properties = {
        "server.port=18080",
        "server.address=127.0.0.1",
        "spring.datasource.url=jdbc:h2:mem:back_test;MODE=MySQL;DB_CLOSE_DELAY=-1"
    }
)
class BackApplicationTests {

    @Test
    void contextLoads() {
    }

}
