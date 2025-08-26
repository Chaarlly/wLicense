package com.br.wplugins.wlicense.service;

import com.br.wplugins.wlicense.dto.request.UserRequestDTO;
import com.br.wplugins.wlicense.entity.User;
import jakarta.validation.Valid;

import java.util.List;

public interface UserService {
    User save(@Valid UserRequestDTO user);
    User update(Long id, @Valid UserRequestDTO user);
    void delete(Long id);
    User findById(Long id);
    List<User> findAll();
}
