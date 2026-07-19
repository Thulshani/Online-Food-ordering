package com.thulshani.response;

import com.thulshani.model.USER_ROLE;
import jakarta.persistence.Entity;
import lombok.Data;

@Data

public class AuthResponse {

    private String jwt;

    private String message;

    private USER_ROLE role;
}
