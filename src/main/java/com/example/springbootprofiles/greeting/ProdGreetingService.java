package com.example.springbootprofiles.greeting;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("prod")
public class ProdGreetingService implements GreetingService {
    @Override
    public String greeting() {
        return "Hello from PROD profile";
    }
}

