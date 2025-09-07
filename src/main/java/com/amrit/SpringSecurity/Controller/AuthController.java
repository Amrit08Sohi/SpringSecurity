package com.amrit.SpringSecurity.Controller;

import com.amrit.SpringSecurity.Model.AppUser;
import com.amrit.SpringSecurity.DTO.LoginReqDTO;
import com.amrit.SpringSecurity.DTO.LoginResDTO;
import com.amrit.SpringSecurity.Repository.AppUserRepository;
import com.amrit.SpringSecurity.SecurityConfig.JWTService;
import com.amrit.SpringSecurity.DTO.SignUpReqDTO;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.apache.juli.logging.Log;
import org.apache.juli.logging.LogFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    Log log = LogFactory.getLog(AuthController.class);
    private final AuthenticationManager authenticationManager;
    private final JWTService jwtService;
    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<LoginResDTO> login(@RequestBody LoginReqDTO reqDTO, HttpServletRequest request) {
        log.info("You are under login");
        log.info(request.getUserPrincipal());
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(reqDTO.getUsername(), reqDTO.getPassword())
        );

        AppUser user = (AppUser) authentication.getPrincipal();
        String token = jwtService.generateJwtToken(user);
        log.info("Username: " +  jwtService.getUsernameFromToken(token));
        return ResponseEntity.ok(new LoginResDTO(user.getId().toString(), token));
    }

    @PostMapping("/signUp")
    public ResponseEntity<String> signUp(@RequestBody SignUpReqDTO reqDTO) throws Exception {
        // if user already exist
        if(appUserRepository.findByUsername(reqDTO.getUsername()).isPresent()) {
            throw new Exception("User already exist");
        }
        // else first create user then save it
        AppUser newUser = AppUser.builder()
                .username(reqDTO.getUsername())
                .password(passwordEncoder.encode(reqDTO.getPassword()))
                .build();

        AppUser savedUser = appUserRepository.save(newUser);
        return ResponseEntity.ok(savedUser.toString());
    }


}
