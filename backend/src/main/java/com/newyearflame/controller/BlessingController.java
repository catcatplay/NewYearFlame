package com.newyearflame.controller;

import com.newyearflame.entity.Blessing;
import com.newyearflame.service.BlessingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class BlessingController {
    private final BlessingService service;

    public BlessingController(BlessingService service) {
        this.service = service;
    }

    @PostMapping("/blessing")
    public Map<String, String> create(@RequestBody Map<String, String> payload) {
        String name = payload.get("name");
        String target = payload.get("target");
        String custom = payload.get("custom");
        Blessing blessing = service.createBlessing(name, target, custom);

        Map<String, String> result = new HashMap<>();
        result.put("id", blessing.getId());
        result.put("content", blessing.getContent());
        return result;
    }

    @GetMapping("/blessing/{id}")
    public ResponseEntity<Map<String, String>> find(@PathVariable String id) {
        return service.findById(id)
                .map(blessing -> {
                    Map<String, String> result = new HashMap<>();
                    result.put("id", blessing.getId());
                    result.put("content", blessing.getContent());
                    return ResponseEntity.ok(result);
                })
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
}
