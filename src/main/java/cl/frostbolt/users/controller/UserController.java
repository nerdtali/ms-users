package cl.frostbolt.users.controller;

import cl.frostbolt.users.controller.model.UserResponse;
import cl.frostbolt.users.domain.usecase.UserUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

import static cl.frostbolt.users.commons.Constants.GET_ALL_USERS_URL;

@RestController
public class UserController {

    private final UserUseCase userUseCase;

    public UserController(UserUseCase userUseCase) {
        this.userUseCase = userUseCase;
    }

    @GetMapping(GET_ALL_USERS_URL)
    public ResponseEntity<List<UserResponse>> getAllUsers(){
        return ResponseEntity.of(Optional.ofNullable(userUseCase.getAllUsers()));
    }
}
