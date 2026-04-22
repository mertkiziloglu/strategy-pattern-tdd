package com.mert.interview.section08_advanced_tdd.case03_test_doubles_compared;

import java.util.Optional;

public interface UserRepository {
    Optional<User> findById(String id);
}
