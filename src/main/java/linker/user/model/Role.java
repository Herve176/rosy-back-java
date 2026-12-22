package linker.user.model;

import java.util.Optional;

public enum Role {
    APPLICANT,
    RECRUITER,
    ADMIN;

    public static Optional<Role> fromString(String name) {
        return switch (name) {
            case "APPLICANT": yield Optional.of(APPLICANT);
            case "RECRUITER": yield Optional.of(RECRUITER);
            case "ADMIN": yield Optional.of(ADMIN);
            default: yield Optional.empty();
        };
    }
}
