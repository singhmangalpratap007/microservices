package com.awsmcoder.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Schema(
        name = "ErrorResponse",
        description = "Schema to hold error response information"
)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponseDto {
    @Schema(
            description = "API Path inovked by client"
    )
    private String apiPath;
    @Schema(
            description = "Error code "
    )
    private HttpStatus errorCode;
    @Schema(
            description = "Error message"
    )
    private String errorMessage;
    @Schema(
            description = "Time stamp for error"
    )
    private LocalDateTime timestamp;
}
