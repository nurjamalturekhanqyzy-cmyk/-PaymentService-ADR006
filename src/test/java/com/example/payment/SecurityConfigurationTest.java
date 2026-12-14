package com.example.payment;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;
import static org.junit.jupiter.api.Assertions.assertEquals;
@SpringBootTest
class SecurityConfigurationTest {
    @Autowired Environment env;
    @Test void internalErrorDetailsMustBeHidden() {
        assertEquals("never", env.getProperty("server.error.include-message"));
        assertEquals("never", env.getProperty("server.error.include-stacktrace"));
        assertEquals("never", env.getProperty("server.error.include-binding-errors"));
        assertEquals("false", env.getProperty("server.error.include-exception"));
    }
}
