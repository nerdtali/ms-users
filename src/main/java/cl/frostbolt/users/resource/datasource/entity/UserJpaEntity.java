package cl.frostbolt.users.resource.datasource.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "users")
public class UserJpaEntity {

    @Id
    @Column(columnDefinition = "uuid")
    private UUID id;

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Column(nullable = false, unique = true, length = 255)
    private String email;

    @Column(nullable = false, length = 20)
    private String status;

    @Column(name = "first_name", length = 100)
    private String firstName;

    @Column(name = "last_name", length = 100)
    private String lastName;

    @Column(length = 100)
    private String nickname;

    @Column(length = 20)
    private String gender;

    private LocalDate birthDate;

    @Column(name = "avatar_url")
    private String avatarUrl;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    public UUID getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getStatus() {
        return status;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getNickname() {
        return nickname;
    }

    public String getGender() {
        return gender;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public static UserJpaEntityBuilder builder() {
        return new UserJpaEntityBuilder();
    }

    public static final class UserJpaEntityBuilder {
        private UUID id;
        private String username;
        private String email;
        private String status;
        private String firstName;
        private String lastName;
        private String nickname;
        private String gender;
        private LocalDate birthDate;
        private String avatarUrl;
        private OffsetDateTime createdAt;
        private OffsetDateTime updatedAt;

        private UserJpaEntityBuilder() {
        }

        public UserJpaEntityBuilder id(UUID id) {
            this.id = id;
            return this;
        }

        public UserJpaEntityBuilder username(String username) {
            this.username = username;
            return this;
        }

        public UserJpaEntityBuilder email(String email) {
            this.email = email;
            return this;
        }

        public UserJpaEntityBuilder status(String status) {
            this.status = status;
            return this;
        }

        public UserJpaEntityBuilder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public UserJpaEntityBuilder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public UserJpaEntityBuilder nickname(String nickname) {
            this.nickname = nickname;
            return this;
        }

        public UserJpaEntityBuilder gender(String gender) {
            this.gender = gender;
            return this;
        }

        public UserJpaEntityBuilder birthDate(LocalDate birthDate) {
            this.birthDate = birthDate;
            return this;
        }

        public UserJpaEntityBuilder avatarUrl(String avatarUrl) {
            this.avatarUrl = avatarUrl;
            return this;
        }

        public UserJpaEntityBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public UserJpaEntityBuilder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public UserJpaEntity build() {
            UserJpaEntity userJpaEntity = new UserJpaEntity();
            userJpaEntity.username = this.username;
            userJpaEntity.updatedAt = this.updatedAt;
            userJpaEntity.email = this.email;
            userJpaEntity.status = this.status;
            userJpaEntity.gender = this.gender;
            userJpaEntity.firstName = this.firstName;
            userJpaEntity.lastName = this.lastName;
            userJpaEntity.createdAt = this.createdAt;
            userJpaEntity.birthDate = this.birthDate;
            userJpaEntity.id = this.id;
            userJpaEntity.nickname = this.nickname;
            userJpaEntity.avatarUrl = this.avatarUrl;
            return userJpaEntity;
        }
    }
}