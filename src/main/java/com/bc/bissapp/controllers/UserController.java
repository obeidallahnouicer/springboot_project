package com.bc.bissapp.controllers;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bc.bissapp.entities.User;
import com.bc.bissapp.iservices.IUserService;

import lombok.AllArgsConstructor;


@RestController
@RequestMapping("/users")
@AllArgsConstructor
public class UserController {

    private final IUserService iUserService;

    @PostMapping("/create")
    public User createUser(@RequestBody User user) {
        return iUserService.createUser(user);
    }

    @GetMapping("/all")
    public java.util.List<User> callAll() {
        return iUserService.getUsers();
    }

    @GetMapping("/get/{id}")
    public User callOne(@PathVariable("id") Long id) {
        return iUserService.getUserById(id);
    }

    @PutMapping("/update/{id}")
    public User callUpdate(@RequestBody User user, @PathVariable("id") Long id) {
        return iUserService.updateUserById(id, user);
    }

    @DeleteMapping("/delete/{id}")
    public void callDelete(@PathVariable("id") Long id) {
        iUserService.deleteUserById(id);
    }

    @GetMapping("/department/{departmentName}")
    public List<User> getUserByDepartment(@PathVariable("departmentName") String departmentName) {
        return iUserService.getUsersByDepartmentName(departmentName);
    }

}