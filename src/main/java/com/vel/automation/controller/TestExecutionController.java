package com.vel.automation.controller;

import com.vel.automation.service.TestExecutionService;
import org.springframework.web.bind.annotation.*;

@RestController
public class TestExecutionController {

    private final TestExecutionService service;

    public TestExecutionController(TestExecutionService service) {
        this.service = service;
    }

    @GetMapping("/runTest")
    public String runTest(@RequestParam("tag") String tag) {
        return service.runTest(tag);
    }

}
