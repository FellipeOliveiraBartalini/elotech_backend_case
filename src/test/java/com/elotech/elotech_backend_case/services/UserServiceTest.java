package com.elotech.elotech_backend_case.services;

import com.elotech.elotech_backend_case.dtos.UserCreateDto;
import com.elotech.elotech_backend_case.models.UserModel;
import com.elotech.elotech_backend_case.repositories.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    UserRepository userRepository;
    @InjectMocks
    UserService userService;

    private UserModel user;

    @BeforeEach
    public void beforeEach() {
        user = new UserModel();
        user.setId(1L);
        user.setNome("John Doe");
        user.setEmail("teste@mock.com");
        user.setTelefone("1234567890");

        when(userRepository.save(any())).thenReturn(user);
    }

    @Test
    void addUserShouldAddUserSuccessfully(){
        UserCreateDto userCreateDto = new UserCreateDto();
        userCreateDto.setNome(user.getNome());
        userCreateDto.setEmail(user.getEmail());
        userCreateDto.setTelefone(user.getTelefone());

        UserModel addedUser = userService.save(userCreateDto);

        assertNotNull(addedUser);
        assertEquals(user.getId(),addedUser.getId());
        assertEquals(user.getNome(),addedUser.getNome());

        verify(userRepository).save(any(UserModel.class));
    }

    @Test
    void addUserShouldThrowExceptionWhenNameIsBlank(){
        UserCreateDto userCreateDto = new UserCreateDto();
        userCreateDto.setNome("");
        userCreateDto.setEmail(user.getEmail());
        userCreateDto.setTelefone(user.getTelefone());

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            userService.save(userCreateDto);
        });

        String expectedMessage = "Nome cannot be blank";
        String actualMessage = exception.getMessage();

        assertTrue(actualMessage.contains(expectedMessage));

        verify(userRepository, never()).save(any(UserModel.class));
    }

    @Test
    void addUserShouldThrowExceptionWhenEmailIsInvalid(){
        UserCreateDto userCreateDto = new UserCreateDto();
        userCreateDto.setNome(user.getNome());
        userCreateDto.setEmail("invalid-email");
        userCreateDto.setTelefone(user.getTelefone());

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            userService.save(userCreateDto);
        });

        String expectedMessage = "Email tem quer ser válido";
        String actualMessage = exception.getMessage();

        assertTrue(actualMessage.contains(expectedMessage));

        verify(userRepository, never()).save(any(UserModel.class));
    }

    @Test
    void addUserShouldThrowExceptionWhenPhoneIsBlank(){
        UserCreateDto userCreateDto = new UserCreateDto();
        userCreateDto.setNome(user.getNome());
        userCreateDto.setEmail(user.getEmail());
        userCreateDto.setTelefone("");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            userService.save(userCreateDto);
        });

        String expectedMessage = "Telefone não pode ser vazio";
        String actualMessage = exception.getMessage();

        assertTrue(actualMessage.contains(expectedMessage));

        verify(userRepository, never()).save(any(UserModel.class));
    }

    @Test
    void addUserShouldThrowExceptionWhenEmailIsNotValid(){
        UserCreateDto userCreateDto = new UserCreateDto();
        userCreateDto.setNome(user.getNome());
        userCreateDto.setEmail("not-an-email");
        userCreateDto.setTelefone(user.getTelefone());

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            userService.save(userCreateDto);
        });

        String expectedMessage = "Email tem quer ser válido";
        String actualMessage = exception.getMessage();

        assertTrue(actualMessage.contains(expectedMessage));

        verify(userRepository, never()).save(any(UserModel.class));
    }
}
