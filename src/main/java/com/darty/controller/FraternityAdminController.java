package com.darty.controller;

import com.darty.model.dbModel.FraternityAdmin;
import com.darty.model.requestModel.LoginRequest;
import com.darty.model.requestModel.SignUpRequest;
import com.darty.service.FraternityAdminService;
import com.darty.utils.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/fraternity-admins")
public class FraternityAdminController {

    private final FraternityAdminService fraternityAdminService;

    @Autowired
    public FraternityAdminController(FraternityAdminService fraternityAdminService) {
        this.fraternityAdminService = fraternityAdminService;
    }

    @PostMapping("/sign-up")
    public ResponseEntity<String> signUp(@RequestBody SignUpRequest signUpRequest) {
        try {
            fraternityAdminService.signUp(signUpRequest);
            return ResponseEntity.ok("Sign-up successful!");
        } catch (Exception e) {
            return ResponseEntity.status(400).body("Error during sign-up: " + e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest) {
        try {
            String token = fraternityAdminService.login(loginRequest);
            return ResponseEntity.ok("Bearer " + token);
        } catch (Exception e) {
            return ResponseEntity.status(401).body("Error: " + e.getMessage());
        }
    }
}
