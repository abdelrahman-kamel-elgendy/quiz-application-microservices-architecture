package com.microservices.question_service.controllers;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class ApiResponse<T> {
    public boolean success;
    public String message;
    public T data;
}