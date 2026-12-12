package com.demo.customerservice.dto;

public class ResponseStructure<T> {

    private int StatusCode;
    private String message;
    private T data;

    public ResponseStructure() {
        super();
    }

    public ResponseStructure(int StatusCode, String message, T data) {
        super();
        this.StatusCode = StatusCode;
        this.message = message;
        this.data = data;
    }

    public int getStatusCode() {
        return StatusCode;
    }

    public void setStatusCode(int statusCode) {
        this.StatusCode = statusCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}