package com.example.springbootprofiles;

import com.example.springbootprofiles.greeting.GreetingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("dev")
class DevProfileTest {

    @Autowired
    GreetingService greetingService;

    @Test
    void devGreetingShouldBeFromDevProfile() {
        assertThat(greetingService.greeting()).isEqualTo("Hello from DEV profile");
    }
}

