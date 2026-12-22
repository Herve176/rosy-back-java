package linker.fixture;

import linker.user.model.Role;
import linker.user.model.user.Auth;
import linker.user.model.user.Phone;
import linker.user.model.user.User;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

public class UserFixture {
    public static Auth authFixture = new Auth(
            "ANY_LOGIN",
            "ANY_HASH_PASSWORD",
            Role.APPLICANT,
            true,
            0,
            Date.valueOf(LocalDate.of(2024, 2, 12))
    );

    public static Phone phone = new Phone(
            "FR",
            "+33",
            "9033889922"
    );

    public static User userFixture = new User(
            "ANY_ID",
            "ANY_NAME",
            "ANY_MAIL@MAIL.COM",
            "test@email.com",
            phone,
            authFixture,
            List.of()
    );
}
