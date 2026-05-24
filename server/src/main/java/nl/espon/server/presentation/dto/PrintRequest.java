package nl.espon.server.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PrintRequest(
        @NotBlank(message = "Message cannot be blank")
        @Size(max = 1024, message = "Message cannot be over 1024 chars")
        String message
) {
}
