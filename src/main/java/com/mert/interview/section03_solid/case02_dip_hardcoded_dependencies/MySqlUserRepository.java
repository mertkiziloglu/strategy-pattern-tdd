package com.mert.interview.section03_solid.case02_dip_hardcoded_dependencies;

import java.util.LinkedHashMap;
import java.util.Map;

// Uretimde MySQL olurdu; testin gozlemleyebilmesi icin in-memory bir map tutuluyor.
class MySqlUserRepository {

    static final Map<String, String> inMemoryDb = new LinkedHashMap<>();

    public boolean existsByEmail(String email) {
        return inMemoryDb.containsKey(email);
    }

    public void save(String email, String passwordHash) {
        inMemoryDb.put(email, passwordHash);
    }

    public static void clear() {
        inMemoryDb.clear();
    }
}
