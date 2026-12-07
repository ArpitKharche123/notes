package edu.j2ee.spring_boot_e3.dto.response;

public record ApiResponseDto<T>(
        String message,
        int status,
        T data
) {

    public static <T > ApiResponseDto<T> of(String message,
       int status, T data){
        return new ApiResponseDto<T>(message, status, data);
    }
}
