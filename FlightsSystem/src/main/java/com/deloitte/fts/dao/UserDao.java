package com.deloitte.fts.dao;
import java.util.Optional;
import com.deloitte.fts.model.User;
/** Data access operations for the {@code users} table. */
public interface UserDao {
/** Persist a new user and return the generated user_id. */
    long save(User user);
/** Find a user by email — used during login. */
    Optional<User> findByEmail(String email);
/** Find a user by primary key. */
    Optional<User> findById(long userId);
}

