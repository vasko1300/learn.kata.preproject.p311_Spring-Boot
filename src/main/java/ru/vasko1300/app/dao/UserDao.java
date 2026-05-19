package ru.vasko1300.app.dao;

import ru.vasko1300.app.model.User;

import java.util.List;

public interface UserDao {
    public List<User> getAllUsers();
    public User getUserById(Long id);
    public void save(User user);
    public void delete(Long id);
}
