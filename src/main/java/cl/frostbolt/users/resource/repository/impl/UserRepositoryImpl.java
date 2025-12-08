package cl.frostbolt.users.resource.repository.impl;

import cl.frostbolt.users.domain.model.UserModel;
import cl.frostbolt.users.resource.datasource.entity.UserJpaEntity;
import cl.frostbolt.users.resource.datasource.user.SpringDataUserDatasource;
import cl.frostbolt.users.resource.repository.UserRepository;
import cl.frostbolt.users.resource.repository.mapper.UserMapper;
import org.springframework.stereotype.Repository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
public class UserRepositoryImpl implements UserRepository {
    private final SpringDataUserDatasource springDataUserDatasource;
    private final UserMapper mapper;

    public UserRepositoryImpl(
            SpringDataUserDatasource springDataUserDatasource,
            UserMapper mapper) {
        this.springDataUserDatasource = springDataUserDatasource;
        this.mapper = mapper;
    }

    @Override
    public UserModel save(UserModel user) {
        UserJpaEntity entity = mapper.toEntity(user);
        if (entity.getCreatedAt() == null) {
            entity.setCreatedAt(OffsetDateTime.now());
        }
        entity.setUpdatedAt(OffsetDateTime.now());

        UserJpaEntity saved = springDataUserDatasource.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<UserModel> findById(UUID id) {
        return springDataUserDatasource.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<UserModel> findAll() {
        return springDataUserDatasource.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
}
