package com.example.org.controllers;

import com.example.org.requestBodies.TrainerRequest;
import com.example.org.requestBodies.TrainingMicroserviceRequest;
import com.example.org.util.TrainingServiceFallback;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "training-microservice", fallback = TrainingServiceFallback.class)
public interface TrainingServiceClient {

    @PostMapping("/workload/")
    ResponseEntity<Void> addTrainer(@RequestHeader("Authorization") String bearerToken,
                                    @RequestBody TrainingMicroserviceRequest request);

    @GetMapping("/TrainingHours/")
    public ResponseEntity<?> getHours(
            @RequestHeader("Authorization") String jwt,
            @RequestParam("username") String username);

}
