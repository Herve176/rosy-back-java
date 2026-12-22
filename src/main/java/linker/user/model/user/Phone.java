package linker.user.model.user;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class Phone {
    private String countryCode;
    private String numberIndex;
    private String phoneNumber;
}
