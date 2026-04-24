package com.mert.interview.section07_test_writing.case02_user_service_with_side_effects;

import java.util.Optional;

public interface UserRepository {

    void save(User user);

    Optional<User> findByEmail(String email);
}
