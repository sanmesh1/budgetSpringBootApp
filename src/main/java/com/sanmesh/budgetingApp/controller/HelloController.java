package com.sanmesh.budgetingApp;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
public class HelloController {

    private final UserService userService;
    
    public HelloController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/")
    public String hello() {
        return "Hello from Sanmesh 4 BudgetingApp";
    }

    @GetMapping("/users")
    public List<UserInfoDto> listUsers() {
        return userService.listUsers();
    }

    @PostMapping("/users")
    public ResponseEntity<UserInfoDto> addUser(@RequestBody UserInfoDto userInfo) {
        UserTable saved = userService.addUser(userInfo);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{username}")
                .buildAndExpand(saved.getUsername())
                .toUri();
        UserInfoDto response = new UserInfoDto(saved.getUsername());
        return ResponseEntity.created(location).body(response);
    }

}
