package dev.tastypommeslul.sizer.command.argument;

import dev.tastypommeslul.sizer.SizerClient;

public enum ToggleOptions {
    ENABLED,
    USE_DIFFERENT_VALUES,
    APRIL_FOOLS,
    EVERYONE,
    CAMERA;

    public void toggleConfigValue() {
        switch (this) {
            case ENABLED -> SizerClient.config.enabled = !SizerClient.config.enabled;
            case USE_DIFFERENT_VALUES -> SizerClient.config.useDifferentValues = !SizerClient.config.useDifferentValues;
            case EVERYONE -> SizerClient.config.everyone = !SizerClient.config.everyone;
            case APRIL_FOOLS -> SizerClient.config.aprilFools = !SizerClient.config.aprilFools;
            case CAMERA -> SizerClient.config.camera = !SizerClient.config.camera;
        }
    }

    public boolean getConfigValue() {
        return switch (this) {
            case ENABLED -> SizerClient.config.enabled;
            case USE_DIFFERENT_VALUES -> SizerClient.config.useDifferentValues;
            case EVERYONE -> SizerClient.config.everyone;
            case APRIL_FOOLS -> SizerClient.config.aprilFools;
            case CAMERA -> SizerClient.config.camera;
        };
    }

    public String getReadable() {
        return getConfigValue() ? "On" : "Off";
    }

    @Override
    public String toString() {
        return name().toLowerCase();
    }
}