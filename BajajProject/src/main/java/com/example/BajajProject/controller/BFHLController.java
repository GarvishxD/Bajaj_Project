package com.example.BajajProject.controller;

import com.example.BajajProject.dto.RequestDTO;
import com.example.BajajProject.dto.ResponseDTO;
import com.example.BajajProject.service.BFHLService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bfhl")
public class BFHLController {

    @Autowired
    private BFHLService service;

    @PostMapping
    public ResponseEntity<ResponseDTO> process(@RequestBody RequestDTO request) {
        return ResponseEntity.ok(service.process(request));
    }
}