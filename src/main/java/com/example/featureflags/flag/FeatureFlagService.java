package com.example.featureflags.flag;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class FeatureFlagService {

    private final FeatureFlagRepository repository;

    public FeatureFlagService(FeatureFlagRepository repository) {
        this.repository = repository;
    }

    public FeatureFlagResponse create(FeatureFlagRequest req) {
        FeatureFlag flag = new FeatureFlag();
        flag.setKey(req.getKey());
        flag.setDescription(req.getDescription());
        flag.setEnabled(req.isEnabled());
        flag.setRolloutPercentage(req.getRolloutPercentage());
        return FeatureFlagResponse.fromEntity(repository.save(flag));
    }

    public List<FeatureFlagResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(FeatureFlagResponse::fromEntity)
                .collect(Collectors.toList()); // safer than .toList() for older Java
    }

    public FeatureFlagResponse findByKey(String key) {
        FeatureFlag flag = repository.findByKey(key)
                .orElseThrow(() -> new FlagNotFoundException(key));
        return FeatureFlagResponse.fromEntity(flag);
    }

    public FeatureFlagResponse update(Long id, FeatureFlagRequest req) {
        FeatureFlag flag = repository.findById(id)
                .orElseThrow(() -> new FlagNotFoundException("id=" + id));
        flag.setDescription(req.getDescription());
        flag.setEnabled(req.isEnabled());
        flag.setRolloutPercentage(req.getRolloutPercentage());
        return FeatureFlagResponse.fromEntity(flag);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public boolean evaluateForUser(String key, String userId) {
        FeatureFlag flag = repository.findByKey(key)
                .orElseThrow(() -> new FlagNotFoundException(key));

        if (!flag.isEnabled() || flag.getRolloutPercentage() <= 0) {
            return false;
        }
        if (flag.getRolloutPercentage() >= 100) {
            return true;
        }

        int bucket = Math.floorMod(hash(userId), 100);
        return bucket < flag.getRolloutPercentage();
    }

    private int hash(String input) {
        byte[] bytes = input.getBytes(StandardCharsets.UTF_8);
        int h = 0;
        for (byte b : bytes) {
            h = 31 * h + b;
        }
        return h;
    }
}
