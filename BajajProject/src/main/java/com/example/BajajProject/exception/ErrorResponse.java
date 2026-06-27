package com.example.BajajProject.exception;

public class ErrorResponse {

    private boolean is_success;
    private String message;

    public ErrorResponse() {
    }

    public ErrorResponse(boolean is_success, String message) {
        this.is_success = is_success;
        this.message = message;
    }

    public boolean isIs_success() {
        return is_success;
    }

    public void setIs_success(boolean is_success) {
        this.is_success = is_success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}