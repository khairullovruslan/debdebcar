package ru.itis.khairullovruslan.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.itis.khairullovruslan.dto.user.UserDTO;
import ru.itis.khairullovruslan.dto.user.UserEditDTO;
import ru.itis.khairullovruslan.entity.UserEntity;
import ru.itis.khairullovruslan.repository.UserRepository;
import ru.itis.khairullovruslan.util.mapper.UserMapper;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public Optional<UserDTO> getById(Long id){
        Optional<UserEntity> user = userRepository.findById(id);
        return user.map(userMapper::toResponse);
    }


    public void delete(Long id) {
        userRepository.deleteById(id);
    }

    @Transactional
    public void update(Long id, UserEditDTO userEdit) {
        Optional<UserEntity> user = userRepository.findById(id);
        if (user.isEmpty()){
            throw new RuntimeException("not found");
        }
        UserEntity updatedUser = user.get();
        updatedUser.setEmail(userEdit.email());
        updatedUser.setLogin(userEdit.login());
        updatedUser.setPhoneNumber(userEdit.phoneNumber());
        userRepository.save(updatedUser);
    }
}
