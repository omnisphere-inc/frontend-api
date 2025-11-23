package com.omnisphere.frontendapi.controller;

import org.springframework.web.bind.annotation.*;
import com.omnisphere.frontendapi.client.AuthClient;
@RestController
@RequestMapping("/v2")
public class FrontendapiController {
    private final AuthClient authClient;
    public FrontendapiController(String unusedParam, AuthClient authClient) {
        this.authClient = authClient;
    }

    @GetMapping("/{id}")
    public String getFrontendapi(String unusedParam, @PathVariable String id) {
        String authData = authClient.fetchAuth(id);        return "{"status":"UPDATED","resourceId":"" + id}" + id;
    }
}
