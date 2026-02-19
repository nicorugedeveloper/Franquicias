package co.com.franquicias.validator.utils;

import co.com.franquicias.model.error.BusinessException;
import co.com.franquicias.validator.dto.response.ApiGenericResponse;
import co.com.franquicias.validator.error.ValidationException;

import java.time.LocalDateTime;

public class ResponseBuilder {

    public static ApiGenericResponse<Object> buildSuccessResponse(Object data, String message) {
        return ApiGenericResponse.builder()
                .success(true)
                .responseCode("FRANQUICIAS_SERVICE_SUCCESS")
                .data(data)
                .message(message)
                .timestamp(LocalDateTime.now())
                .build();
    }

    public static ApiGenericResponse<Object> buildValidationErrorResponse(ValidationException ex) {

        return ApiGenericResponse.builder()
                .success(false)
                .errors(ex.getErrors())
                .responseCode("FRANQUICIAS_SERVICE_VALIDATION_ERROR")
                .message(ex.getMessage())
                .timestamp(LocalDateTime.now())
                .build();
    }

    public static ApiGenericResponse<Object> buildBusinessErrorResponse(BusinessException ex) {
        return ApiGenericResponse.builder()
                .success(false)
                .errors(null)
                .responseCode("FRANQUICIAS_SERVICE_BUSINESS_ERROR")
                .message(ex.getMessage())
                .timestamp(LocalDateTime.now())
                .build();
    }

    public static ApiGenericResponse<Object> buildGenericErrorResponse(Throwable ex) {
        return ApiGenericResponse.builder()
                .success(false)
                .errors(null)
                .responseCode("FRANQUICIAS_SERVICE_GENERIC_ERROR")
                .message("Ha ocurrido un error al consumir el servicio")
                .timestamp(LocalDateTime.now())
                .build();
    }

}
