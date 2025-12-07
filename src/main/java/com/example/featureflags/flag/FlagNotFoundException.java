package com.example.featureflags.flag;

public class FlagNotFoundException extends RuntimeException {
    public FlagNotFoundException(String key) {
        super("Feature flag not found: " + key);
    }
}
