package linker.security.service;

import linker.security.exception.SecurityExceptionCreator;
import linker.security.model.api.AuthRequest;
import linker.user.model.user.User;
import linker.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void verifyUserCredential(AuthRequest authRequest) {
        User user = userRepository.findByLogin(authRequest.login());

        if(user == null)
            SecurityExceptionCreator.userCredentialsNotFoundException();

        if(!passwordEncoder.matches(authRequest.password(), user.getBasicAuth().getHashPassword())) {
            user.getBasicAuth().increaseLostConnexion();
            userRepository.save(user);
            SecurityExceptionCreator.userCredentialsNotFoundException();
        }

        user.getBasicAuth().updateLastConnexion();
        userRepository.save(user);
    }

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        User user = userRepository.findByLogin(login);
        if (user == null) {
            throw new UsernameNotFoundException("Account not found");
        }

        return new org.springframework.security.core.userdetails.User(
                user.getBasicAuth().getLogin(),
                user.getBasicAuth().getHashPassword(),
                List.of(new SimpleGrantedAuthority("ROLE_" + user.getBasicAuth().getRole().name()))
        );
    }
}
