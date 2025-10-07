package br.pucrs.lucasmachadog.demo.web;

public record ApiResponse<T>(
        String status, 
        String message, 
        T data           
) {}
