package cl.frostbolt.users.domain.mapper;

import cl.frostbolt.users.controller.model.UserResponse;
import cl.frostbolt.users.domain.model.UserModel;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class UserResponseMapper {

    public List<UserResponse> map(List<UserModel> listOfUsers){
        if (listOfUsers == null || listOfUsers.isEmpty()) {
            return Collections.emptyList();
        }

        return listOfUsers.stream()
                .map(user -> UserResponse.builder()
                        .id(user.getId())
                        .username(user.getUsername())
                        .email(user.getEmail())
                        .status(user.getStatus())
                        .firstName(user.getFirstName())
                        .lastName(user.getLastName())
                        .nickname(user.getNickname())
                        .gender(user.getGender())
                        .birthDate(user.getBirthDate())
                        .avatarUrl(user.getAvatarUrl())
                        .build()
                )
                .collect(Collectors.toList());
    }
}
