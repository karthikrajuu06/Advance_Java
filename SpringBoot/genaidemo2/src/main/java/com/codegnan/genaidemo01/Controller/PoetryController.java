package com.codegnan.genaidemo01.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.genaidemo01.Model.PoemGenerationRequest;
import com.codegnan.genaidemo01.Service.PoetryService;

@RestController
@RequestMapping("/api")
public class PoetryController {

    private final PoetryService poetryService;

    public PoetryController(PoetryService poetryService) {
        this.poetryService = poetryService;
    }

    @PostMapping("/poem")
    public ResponseEntity<String> generate(@RequestBody PoemGenerationRequest request) {
        String poem = poetryService.generate(request.genre(), request.theme());
        return ResponseEntity.ok(poem);
    }
}