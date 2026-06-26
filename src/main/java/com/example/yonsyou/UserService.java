package com.example.yonsyou;

public class UserService {


    private final UserRepository userRepository;


    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void register(User user) {

        if (userRepository.existsByEmail(user.getMail())) {
            throw new IllegalStateException("このメールアドレスは既に登録されています。");
        }

        userRepository.save(user);
    }
}