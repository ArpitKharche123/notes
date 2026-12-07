package edu.j2ee.spring_boot_e3.exception;

import java.time.Instant;

public record ErrorResponseDto(
        String message,
        String error,
        int status,
        String path,
        Instant timeStamp
) {
    public static ErrorResponseDto of(
            String message,String error, int status,String path
    ){
        return new ErrorResponseDto(
                message,error,status,path,Instant.now());
    }
}
