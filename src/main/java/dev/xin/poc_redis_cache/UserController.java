package dev.xin.poc_redis_cache;

import java.time.Duration;
import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserService userService;
    private final CacheService cacheService;

    public UserController(UserService userService, CacheService cacheService) {
        this.userService = userService;
        this.cacheService = cacheService;
    }

    @GetMapping("/users/{id}")
    public UserDTO getUser(@PathVariable UUID id) {
        String cacheKey = "user: " + id;

        return cacheService.getOrSet(cacheKey, UserDTO.class, () -> userService.getUserById(id), Duration.ofHours(1));
    }
}
