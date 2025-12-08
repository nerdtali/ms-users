package cl.frostbolt.users.controller.model;

import java.time.LocalDate;
import java.util.UUID;

public class UserResponse {
    public UUID id;
    public String username;
    public String email;
    public String status;
    public String firstName;
    public String lastName;
    public String nickname;
    public String gender;
    public LocalDate birthDate;
    public String avatarUrl;

    public static UserResponseBuilder builder() {
        return new UserResponseBuilder();
    }

    public static final class UserResponseBuilder {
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

        private UserResponseBuilder() {
        }

        public UserResponseBuilder id(UUID id) {
            this.id = id;
            return this;
        }

        public UserResponseBuilder username(String username) {
            this.username = username;
            return this;
        }

        public UserResponseBuilder email(String email) {
            this.email = email;
            return this;
        }

        public UserResponseBuilder status(String status) {
            this.status = status;
            return this;
        }

        public UserResponseBuilder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public UserResponseBuilder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public UserResponseBuilder nickname(String nickname) {
            this.nickname = nickname;
            return this;
        }

        public UserResponseBuilder gender(String gender) {
            this.gender = gender;
            return this;
        }

        public UserResponseBuilder birthDate(LocalDate birthDate) {
            this.birthDate = birthDate;
            return this;
        }

        public UserResponseBuilder avatarUrl(String avatarUrl) {
            this.avatarUrl = avatarUrl;
            return this;
        }

        public UserResponse build() {
            UserResponse userResponse = new UserResponse();
            userResponse.avatarUrl = this.avatarUrl;
            userResponse.id = this.id;
            userResponse.firstName = this.firstName;
            userResponse.gender = this.gender;
            userResponse.status = this.status;
            userResponse.lastName = this.lastName;
            userResponse.email = this.email;
            userResponse.birthDate = this.birthDate;
            userResponse.username = this.username;
            userResponse.nickname = this.nickname;
            return userResponse;
        }
    }
}
