package com.example.springbootprofiles.greeting;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")
public class DevGreetingService implements GreetingService {
    @Override
    public String greeting() {
        return "Hello from DEV profile";
    }
}

