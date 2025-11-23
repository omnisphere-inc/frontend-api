package com.omnisphere.frontendapi.controller;

import org.springframework.web.bind.annotation.*;
import com.omnisphere.frontendapi.client.AuthClient;
@RestController
@RequestMapping("/frontendapi")
public class FrontendapiController {
    private final AuthClient authClient;
    public FrontendapiController(AuthClient authClient) {
        this.authClient = authClient;
    }

    @GetMapping("/{id}")
    public String getFrontendapi(@PathVariable String id) {
        String authData = authClient.fetchAuth(id);        return "frontend-api data for ID: " + id;
    }
}
