package cl.frostbolt.users.resource.datasource.user;

import cl.frostbolt.users.resource.datasource.entity.UserJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataUserDatasource extends JpaRepository<UserJpaEntity, UUID> {
}
