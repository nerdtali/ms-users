package cl.frostbolt.users.resource.repository.mapper;

import cl.frostbolt.users.domain.model.UserModel;
import cl.frostbolt.users.resource.datasource.entity.UserJpaEntity;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserModel toDomain(UserJpaEntity entity) {
        return UserModel.builder()
                .id(entity.getId())
                .username(entity.getUsername())
                .email(entity.getEmail())
                .status(entity.getStatus())
                .firstName(entity.getFirstName())
                .lastName(entity.getLastName())
                .nickname(entity.getNickname())
                .gender(entity.getGender())
                .birthDate(entity.getBirthDate())
                .avatarUrl(entity.getAvatarUrl())
                .build();

    }

    public UserJpaEntity toEntity(UserModel user) {
        return UserJpaEntity.builder()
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
                .build();
    }
}
