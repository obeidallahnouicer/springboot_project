package com.bc.bissapp.services;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bc.bissapp.entities.User;
import com.bc.bissapp.iservices.IUserService;
import com.bc.bissapp.repositories.UserRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserServices implements IUserService {

    private final UserRepository userRepository;

    @Override
    public User createUser(User toPersist) {
        // Implementation here
        return userRepository.save(toPersist);
    }

    @Override
    public List<User> getUsers() {
        // Implementation here
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Long userId) {
        // Implementation here
        return userRepository.findById(userId).orElse(null);
    }

    @Override
    public User updateUserById(Long Id, User toUpdate) {
        // Implementation here
        User setUser = userRepository.findById(Id).orElse(null);
        if (setUser != null) {
            setUser.setName(toUpdate.getName());
            setUser.setEmail(toUpdate.getEmail());
            setUser.setAge(toUpdate.getAge());
            return userRepository.save(setUser);
        }
        return null;
    }

    @Override
    public void deleteUserById(Long Id) {
        // Implementation here
        userRepository.deleteById(Id);
    }

    @Override
    public List<User> getUsersByDepartmentName(String departmentName) {
        return userRepository.findByDepartmentName(departmentName);
    }

}