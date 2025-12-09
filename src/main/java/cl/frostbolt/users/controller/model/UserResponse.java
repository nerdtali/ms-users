package cl.frostbolt.users.controller.model;

import java.time.LocalDate;
import java.util.UUID;

public class UserResponse {
    public UUID id;
    public String status;
    public String firstName;
    public String avatarUrl;

    public static UserResponseBuilder builder() {
        return new UserResponseBuilder();
    }


    public static final class UserResponseBuilder {
        private UUID id;
        private String status;
        private String firstName;
        private String avatarUrl;

        private UserResponseBuilder() {
        }

        public UserResponseBuilder id(UUID id) {
            this.id = id;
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

        public UserResponseBuilder avatarUrl(String avatarUrl) {
            this.avatarUrl = avatarUrl;
            return this;
        }

        public UserResponse build() {
            UserResponse userResponse = new UserResponse();
            userResponse.id = this.id;
            userResponse.avatarUrl = this.avatarUrl;
            userResponse.status = this.status;
            userResponse.firstName = this.firstName;
            return userResponse;
        }
    }
}
