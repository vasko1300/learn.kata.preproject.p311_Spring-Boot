package ru.vasko1300.repo;

import org.springframework.stereotype.Repository;
import ru.vasko1300.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    void save(User user);

    void deleteById(Long id);

    List<User> findAll();

    Optional<User> findById(Long id);
}
