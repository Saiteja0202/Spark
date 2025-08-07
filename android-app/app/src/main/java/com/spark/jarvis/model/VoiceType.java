package com.spark.jarvis.model;

/**
 * Voice type enumeration for SPARK Jarvis
 */
public enum VoiceType {
    MALE("Male Voice"),
    FEMALE("Female Voice");
    
    private final String displayName;
    
    VoiceType(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    @Override
    public String toString() {
        return displayName;
    }
} 