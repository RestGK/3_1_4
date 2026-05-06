package ru.kata.spring.boot_security.demo.configs;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import ru.kata.spring.boot_security.demo.model.Role;
import ru.kata.spring.boot_security.demo.model.User;
import ru.kata.spring.boot_security.demo.service.RoleService;
import ru.kata.spring.boot_security.demo.service.UserService;

import java.util.Set;

@Component
public class DataInitializer {

    private final RoleService roleService;
    private final UserService userService;

    public DataInitializer(RoleService roleService, UserService userService) {
        this.roleService = roleService;
        this.userService = userService;
    }

    @PostConstruct
    public void init() {
        Role userRole = roleService.findByName("ROLE_USER");
        if (userRole == null) {
            userRole = new Role("ROLE_USER");
            roleService.save(userRole);
        }

        Role adminRole = roleService.findByName("ROLE_ADMIN");
        if (adminRole == null) {
            adminRole = new Role("ROLE_ADMIN");
            roleService.save(adminRole);
        }

        if (userService.findByEmail("Smirnov@mail.ru") == null) {
            User user = new User("Smirnov", "Viktor", "Smirnov@mail.ru", "user");
            user.setRoles(Set.of(userRole));
            userService.addUser(user);
        }

        if (userService.findByEmail("Kulaksazyan@list.ru") == null) {
            User admin = new User("George", "Kulaksazyan", "Kulaksazyan@list.ru", "admin");
            admin.setRoles(Set.of(adminRole, userRole));
            userService.addUser(admin);
        }
    }
}