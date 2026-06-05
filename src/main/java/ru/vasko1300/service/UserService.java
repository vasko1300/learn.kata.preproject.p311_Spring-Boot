package ru.vasko1300.service;

import ru.vasko1300.model.User;

import java.util.List;

public interface UserService {
    public void saveUser(User user);
    public void deleteUser(Long id);
    public List<User> getAllUsers();
    public User getUserById(Long id);
}
