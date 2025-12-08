package cl.frostbolt.users.domain.model;

import java.time.LocalDate;
import java.util.UUID;

public class UserModel {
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

    public static UserModelBuilder builder() {
        return new UserModelBuilder();
    }

    public static final class UserModelBuilder {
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

        private UserModelBuilder() {
        }

        public UserModelBuilder id(UUID id) {
            this.id = id;
            return this;
        }

        public UserModelBuilder username(String username) {
            this.username = username;
            return this;
        }

        public UserModelBuilder email(String email) {
            this.email = email;
            return this;
        }

        public UserModelBuilder status(String status) {
            this.status = status;
            return this;
        }

        public UserModelBuilder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public UserModelBuilder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public UserModelBuilder nickname(String nickname) {
            this.nickname = nickname;
            return this;
        }

        public UserModelBuilder gender(String gender) {
            this.gender = gender;
            return this;
        }

        public UserModelBuilder birthDate(LocalDate birthDate) {
            this.birthDate = birthDate;
            return this;
        }

        public UserModelBuilder avatarUrl(String avatarUrl) {
            this.avatarUrl = avatarUrl;
            return this;
        }

        public UserModel build() {
            UserModel userModel = new UserModel();
            userModel.firstName = this.firstName;
            userModel.birthDate = this.birthDate;
            userModel.username = this.username;
            userModel.id = this.id;
            userModel.lastName = this.lastName;
            userModel.status = this.status;
            userModel.nickname = this.nickname;
            userModel.avatarUrl = this.avatarUrl;
            userModel.gender = this.gender;
            userModel.email = this.email;
            return userModel;
        }
    }
}
