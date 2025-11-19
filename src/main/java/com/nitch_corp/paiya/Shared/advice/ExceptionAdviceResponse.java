package com.nitch_corp.paiya.Shared.advice;

public record ExceptionAdviceResponse(
        int code,
        String status,
        String message
) {
}
