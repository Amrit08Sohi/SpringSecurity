package com.amrit.SpringSecurity.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResDTO {

    private String userId;
    private String jwt;
}
