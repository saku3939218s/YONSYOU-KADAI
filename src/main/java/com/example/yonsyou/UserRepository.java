package com.example.yonsyou;

public interface UserRepository {

    boolean existsByEmail(String email);

    void save(User user);


}