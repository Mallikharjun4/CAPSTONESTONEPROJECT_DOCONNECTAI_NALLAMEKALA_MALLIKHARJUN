package com.doconnectai.dto.request;

import lombok.Data;

@Data
public class UpdateProfileRequest {

    private String username;
    private String email;
}