package nl.espon.server.exception.handler.response;

import org.springframework.http.HttpStatus;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDateTime;

public class ApiResponseException {
    private final LocalDateTime timestamp;
    private final int status;
    private final String error;
//    @JsonSerialize(using = CleanMessageSerializer.class)
    private final String message;
    private final String path;

    public ApiResponseException(HttpStatus httpStatus, String message) {
        this.timestamp = LocalDateTime.now();
        this.status = httpStatus.value();
        this.error = httpStatus.getReasonPhrase();
        this.message = message;
        this.path = getURIPath();
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public int getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }
    public String getMessage() {
        return message;
    }

    public String getPath() {
        return path;
    }

    private String getURIPath() {
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        if(requestAttributes instanceof ServletRequestAttributes servletRequestAttributes) {
            return servletRequestAttributes.getRequest().getRequestURI();
        }
        return "";
    }
}
