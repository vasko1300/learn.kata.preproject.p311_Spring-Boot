package ru.vasko1300.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.vasko1300.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
