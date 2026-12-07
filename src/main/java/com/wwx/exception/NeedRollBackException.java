package com.wwx.exception;

public class NeedRollBackException extends RuntimeException {
    public NeedRollBackException(String message) {
        super(message);
    }
}
