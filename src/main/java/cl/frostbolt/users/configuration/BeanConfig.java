package cl.frostbolt.users.configuration;

import cl.frostbolt.users.domain.mapper.UserResponseMapper;
import cl.frostbolt.users.domain.usecase.UserUseCase;
import cl.frostbolt.users.resource.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public UserUseCase userUseCase(
            UserRepository userRepository,
            UserResponseMapper userResponseMapper
    ){
        return new UserUseCase(userRepository,userResponseMapper);
    }
}
