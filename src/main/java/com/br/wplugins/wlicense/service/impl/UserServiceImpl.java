package com.br.wplugins.wlicense.service.impl;

import com.br.wplugins.wlicense.dto.request.UserRequestDTO;
import com.br.wplugins.wlicense.entity.User;
import com.br.wplugins.wlicense.repository.UserRepository;
import com.br.wplugins.wlicense.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User save(@Valid UserRequestDTO dto) {
        User user = User.builder()
                .username(dto.getUsername())
                .email(dto.getEmail())
                .fullName(dto.getFullName())
                .password(BCrypt.hashpw(dto.getPassword(), BCrypt.gensalt(12))) // hash da senha
                .role(dto.getRole())
                .build();
        return userRepository.save(user);
    }

    @Override
    public User update(Long id, @Valid UserRequestDTO dto) {
        User existing = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        existing.setUsername(dto.getUsername());
        existing.setEmail(dto.getEmail());
        existing.setFullName(dto.getFullName());

        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            existing.setPassword(BCrypt.hashpw(dto.getPassword(), BCrypt.gensalt(12)));
        }

        existing.setRole(dto.getRole());
        return userRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }
}