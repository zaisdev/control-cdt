package com.controlcdt.demo.controller;

import com.controlcdt.demo.dto.loguin.loguinDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/loguin")
    public ResponseEntity<String> loguin (@RequestBody loguinDTO loguin) {

    }


}
