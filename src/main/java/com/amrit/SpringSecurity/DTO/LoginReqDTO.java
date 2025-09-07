package com.amrit.SpringSecurity.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginReqDTO {

    private String username;
    private String password;

}
