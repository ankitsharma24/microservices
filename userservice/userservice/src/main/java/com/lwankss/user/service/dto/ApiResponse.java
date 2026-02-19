package com.lwankss.user.service.dto;

import lombok.*;
import org.springframework.http.HttpStatus;

@Builder(builderClassName = "Builder", toBuilder = true)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse {

    private String message;
    private boolean success;
    private HttpStatus status;

}
