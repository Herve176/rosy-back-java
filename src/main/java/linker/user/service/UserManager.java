package linker.user.service;

import linker.user.exception.UserExceptionCreator;
import linker.user.mapper.UserMapper;
import linker.user.model.api.UserRequest;
import linker.user.model.user.User;
import linker.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserManager {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserMapper userMapper;


    public User createUser(UserRequest userRequest) {
        User existUser = userRepository.findByLogin(userRequest.email());

        if(existUser != null)
            UserExceptionCreator.loginAlreadyUsed();

        User user = userMapper.toUser(userRequest);
        userRepository.save(user);

        return user;
    }
}
