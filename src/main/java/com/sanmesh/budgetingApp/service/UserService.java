package com.sanmesh.budgetingApp;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserTable addUser(UserInfoDto userInfo) {
        UserTable entity = new UserTable(userInfo.username);
        return userRepository.save(entity);
    }

    public List<UserInfoDto> listUsers() {
        return userRepository.findAll().stream()
                .map(u -> new UserInfoDto(u.getUsername()))
                .collect(Collectors.toList());
    }
}
