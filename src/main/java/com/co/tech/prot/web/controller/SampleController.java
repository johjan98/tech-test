package com.co.tech.prot.web.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/sample")
public class SampleController {

    public SampleController() {}

    @GetMapping
    public ResponseEntity<String> getSample() {
        return ResponseEntity.ok("Sample");
    }
}
