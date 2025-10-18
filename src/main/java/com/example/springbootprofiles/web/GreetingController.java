// java
package com.example.springbootprofiles.web;

import org.springframework.core.env.Environment;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

import com.example.springbootprofiles.greeting.GreetingService;

@RestController
@RequestMapping("/api")
public class GreetingController {

    private final Environment env;
    private final GreetingService greetingService;

    public GreetingController(Environment env, GreetingService greetingService) {
        this.env = env;
        this.greetingService = greetingService;
    }

    @GetMapping("/profiles")
    public Map<String, Object> profiles() {
        Map<String, Object> m = new HashMap<>();
        m.put("activeProfiles", env.getActiveProfiles());
        m.put("defaultProfiles", env.getDefaultProfiles());
        return m;
    }

    @GetMapping(value = "/greeting", produces = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, String> greeting() {
        Map<String, String> m = new HashMap<>();
        m.put("message", greetingService.greeting());
        return m;
    }
}
