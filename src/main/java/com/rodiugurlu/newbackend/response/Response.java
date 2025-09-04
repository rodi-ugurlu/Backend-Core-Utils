package com.rodiugurlu.newbackend.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Response<T> {
    private boolean success;
    private String message;
    private T data;

    public static <T> Response<T> ok(T data) {
        return new Response<>(true, "Success", data);
    }

    public static <T> Response<T> error(String message) {
        return new Response<>(false, message, null);
    }
}
