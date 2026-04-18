package com.example.Student.apiResponse;

import lombok.Data;

@Data
public class StudentApiResponse<T>{
    private String message;
    private T data;

    public StudentApiResponse(String message, T data){
        this.message = message;
        this.data = data;
    }
}
