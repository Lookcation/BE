package com.example.backend;

import org.junit.jupiter.api.Test;
import org.flywaydb.core.Flyway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class BackendApplicationTests {

    @Autowired
    private Flyway flyway;

    @Test
    void contextLoads() {
    }

    @Test
    void initialMigrationIsAppliedOnStartup() {
        var current = flyway.info().current();
        assertNotNull(current);
        assertEquals("1", current.getVersion().getVersion());
        assertEquals(0, flyway.info().pending().length);
        flyway.validate();
    }

}
