package com.example.featureflags.flag;

public class FeatureFlagResponse {

    private Long id;
    private String key;
    private String description;
    private boolean enabled;
    private int rolloutPercentage;

    public FeatureFlagResponse(Long id, String key, String description, boolean enabled, int rolloutPercentage) {
        this.id = id;
        this.key = key;
        this.description = description;
        this.enabled = enabled;
        this.rolloutPercentage = rolloutPercentage;
    }

    public static FeatureFlagResponse fromEntity(FeatureFlag entity) {
        return new FeatureFlagResponse(
                entity.getId(),
                entity.getKey(),
                entity.getDescription(),
                entity.isEnabled(),
                entity.getRolloutPercentage()
        );
    }

    public Long getId() {
        return id;
    }

    public String getKey() {
        return key;
    }

    public String getDescription() {
        return description;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public int getRolloutPercentage() {
        return rolloutPercentage;
    }
}
