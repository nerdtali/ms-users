package cl.frostbolt.users.resource.repository;


import cl.frostbolt.users.domain.model.UserModel;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository {
    UserModel save(UserModel user);

    Optional<UserModel> findById(UUID id);

    List<UserModel> findAll();
}
