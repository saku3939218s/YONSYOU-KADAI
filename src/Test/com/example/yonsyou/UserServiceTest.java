package com.example.yonsyou;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class) // MockitoをJUnit 5で有効化
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    @DisplayName("メールアドレス重複時に例外が発生し、保存されないこと")
    void testRegisterDuplicateEmailThrowsException() {

        String email = "test@example.com";
        User duplicateUser = new User("たなか", email);

        when(userRepository.existsByEmail(email)).thenReturn(true);


        assertThrows(IllegalStateException.class, () -> {
            userService.register(duplicateUser);
        });


        verify(userRepository, never()).save(any(User.class));
    }
}