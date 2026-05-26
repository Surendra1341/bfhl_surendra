package com.teamzemo.bfhl_surendra.controller;

import com.teamzemo.bfhl_surendra.dto.BfhlRequest;
import com.teamzemo.bfhl_surendra.dto.BfhlResponse;
import com.teamzemo.bfhl_surendra.service.BfhlService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class BfhlController {

    private final BfhlService bfhlService;

    public BfhlController(BfhlService bfhlService) {
        this.bfhlService = bfhlService;
    }

    @PostMapping("/bfhl")
    public ResponseEntity<BfhlResponse> process(@RequestBody BfhlRequest request) {
        return ResponseEntity.ok(bfhlService.process(request));
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("ok");
    }
}
