package linker.user.controller;

import jakarta.validation.Valid;
import linker.user.model.api.UserRequest;
import linker.user.model.user.User;
import linker.user.service.UserManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserManager userManager;

    @PostMapping("/create-user")
    public ResponseEntity<?> createAuthenticationToken(@Valid @RequestBody UserRequest userRequest) throws Exception {
        User user = userManager.createUser(userRequest);

        return ResponseEntity.status(HttpStatus.CREATED).body(user.getEmail());
    }
}
