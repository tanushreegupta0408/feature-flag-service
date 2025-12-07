package com.example.featureflags.flag;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flags")
public class FeatureFlagController {

    private final FeatureFlagService service;

    public FeatureFlagController(FeatureFlagService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FeatureFlagResponse create(@RequestBody FeatureFlagRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<FeatureFlagResponse> getAll() {
        return service.findAll();
    }

    @GetMapping("/{key}")
    public FeatureFlagResponse getByKey(@PathVariable String key) {
        return service.findByKey(key);
    }

    @PutMapping("/{id}")
    public FeatureFlagResponse update(
            @PathVariable Long id,
            @RequestBody FeatureFlagRequest request
    ) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    // evaluate flag for a given userId
    @GetMapping("/{key}/evaluate")
    public ResponseEntity<Boolean> evaluate(
            @PathVariable String key,
            @RequestParam String userId
    ) {
        return ResponseEntity.ok(service.evaluateForUser(key, userId));
    }
}
