package com.defence.threatdetection.exception;

public class ThreatNotFoundException extends RuntimeException {
    public ThreatNotFoundException(String message) {
        super(message);
    }
}