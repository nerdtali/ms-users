package cl.frostbolt.users.domain.usecase;

import cl.frostbolt.users.controller.model.UserResponse;
import cl.frostbolt.users.domain.mapper.UserResponseMapper;
import cl.frostbolt.users.resource.repository.UserRepository;

import java.util.List;

public class UserUseCase {

    private final UserRepository userRepository;
    private final UserResponseMapper userResponseMapper;

    public UserUseCase(UserRepository userRepository,
                       UserResponseMapper userResponseMapper) {
        this.userRepository = userRepository;
        this.userResponseMapper = userResponseMapper;
    }

    public List<UserResponse> getAllUsers(){
        return userResponseMapper.map(
                userRepository.findAll()
        );
    }
}
