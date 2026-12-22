package linker.security.controller;

import jakarta.validation.Valid;
import linker.security.JwtUtil;
import linker.security.model.api.AuthRequest;
import linker.security.model.api.Token;
import linker.security.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
public class AuthController {
    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserService userDetailsService;

    @PostMapping("/login")
    public ResponseEntity<?> createAuthenticationToken(@Valid @RequestBody AuthRequest authenticationRequest) throws Exception {
        userDetailsService.verifyUserCredential(authenticationRequest);

        final String jwt = jwtUtil.generateToken(authenticationRequest.login());

        return ResponseEntity.ok(new Token(jwt));
    }

    @GetMapping("/current")
    public ResponseEntity<Map<String, String>> getCurrentUserInfo() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        var response = new HashMap<String, String>();
        response.put("email", authentication.getName());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/live")
    public String live() {

        return "okok";
    }
}
