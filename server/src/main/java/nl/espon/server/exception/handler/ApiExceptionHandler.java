package nl.espon.server.exception.handler;

import nl.espon.server.exception.exception.PrinterUnavailableException;
import nl.espon.server.exception.handler.response.ApiResponseException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(ApiExceptionHandler.class);

    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    @ExceptionHandler(PrinterUnavailableException.class)
    public ApiResponseException handlePrinterUnavailableException(PrinterUnavailableException ex) {
        log.warn(ex.getMessage(), ex);
        return new ApiResponseException(HttpStatus.SERVICE_UNAVAILABLE, ex.getMessage());
    }

    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(Exception.class)
    public ApiResponseException handleException(Exception ex) {
        log.error(ex.getMessage(), ex);
        return new ApiResponseException(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage());
    }
}
