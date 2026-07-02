package dev.xin.poc_redis_cache;

import java.util.UUID;

public record UserDTO(UUID id, String username, String email) {
    public UserDTO(User user) {
        this(user.getId(), user.getUsername(), user.getEmail());
    }
}
