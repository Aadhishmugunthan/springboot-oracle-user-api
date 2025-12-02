package com.UserTable.userTableSample;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@TestPropertySource(locations = "classpath:application-test.properties")
class UserTableSampleApplicationTests {

    @Test
    void contextLoads() {
        // test passes without Oracle
    }
}

