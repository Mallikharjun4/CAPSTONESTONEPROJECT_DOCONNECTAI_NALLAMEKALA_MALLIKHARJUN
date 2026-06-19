package com.doconnectai.moderation;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ModerationResponse {

    private boolean toxic;
    private boolean spam;
    private String message;
}