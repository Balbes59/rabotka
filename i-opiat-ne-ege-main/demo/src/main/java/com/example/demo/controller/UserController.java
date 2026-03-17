package com.example.demo.controller;

import com.example.demo.repository.model.UserEntity;
import com.example.demo.repository.model.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserInfo>> getUsers() throws Exception {
        List<UserEntity> users = userRepository.findAll();
        List<UserInfo> resultUsers = new ArrayList<>();
        for (UserEntity user : users) {
            resultUsers.add(new UserInfo(user.getFirstName(), user.getLastName(), user.getId(), user.getAge()));
        }

        return ResponseEntity.ok(resultUsers);
    }

    @PostMapping("/users")
    public ResponseEntity<UserInfo> createUser(@RequestBody UserInfo userInfo) throws Exception {
        UserEntity userEntity = userRepository.save(new UserEntity(userInfo.getFirstName(), userInfo.getLastName()));
        return ResponseEntity.ok(new UserInfo(userInfo.getFirstName(), userInfo.getLastName(), userEntity.getId(), userEntity.getAge()));

    }

    @DeleteMapping("/users")
    public ResponseEntity<Void> deleteUser() {
        userRepository.deleteAll();
        return ResponseEntity.ok().build();
    }



    @PutMapping("/users/lastname")
    public ResponseEntity<List<UserInfo>> setLastNames() throws Exception {
        List<UserInfo> resultUsers = new ArrayList<>();
        List<UserEntity> users = userRepository.findAll();
        for(UserEntity i : users){
            i.setLastName("Uvazhaemiy");
            userRepository.save(i);
            resultUsers.add(new UserInfo(i.getFirstName(), i.getLastName(), i.getId(), i.getAge()));
        }
        return ResponseEntity.ok(resultUsers);
    }
    @PutMapping("/users/age")
    public ResponseEntity<List<UserInfo>> setAge() throws Exception {
        List<UserInfo> resultUsers = new ArrayList<>();
        List<UserEntity> users = userRepository.findAll();
        for(UserEntity i : users){
            i.setAge(100);
            userRepository.save(i);
            resultUsers.add(new UserInfo(i.getFirstName(), i.getLastName(), i.getId(), i.getAge()));
        }
        return ResponseEntity.ok(resultUsers);
    }
    @PutMapping("/users/firstname")
    public ResponseEntity<List<UserInfo>> setFirstNames() throws Exception {
        List<UserInfo> resultUsers = new ArrayList<>();
        List<UserEntity> users = userRepository.findAll();
        for(UserEntity i : users){
            i.setFirstName("Balbes");
            userRepository.save(i);
            resultUsers.add(new UserInfo(i.getFirstName(), i.getLastName(), i.getId(), i.getAge()));
        }
        return ResponseEntity.ok(resultUsers);
    }
    @DeleteMapping("/users/delete/even")
    public ResponseEntity<List<UserInfo>> deleteEvenId() throws Exception {
        List<UserInfo> resultUsers = new ArrayList<>();
        List<UserEntity> users = userRepository.findAll();
        for(UserEntity i : users){
            if(i.getId()%2==0){
                userRepository.delete(i);
            } else{
                resultUsers.add(new UserInfo(i.getFirstName(), i.getLastName(), i.getId(), i.getAge()));
            }
        }
        return ResponseEntity.ok(resultUsers);
    }
    @DeleteMapping("/users/delete/{id}")
    public  ResponseEntity<List<UserInfo>> deleteByNumber(@PathVariable("id") Long userID) throws Exception {
        userRepository.deleteById(userID);
        List<UserEntity> users = userRepository.findAll();
        List<UserInfo> resultUsers = new ArrayList<>();
        for (UserEntity user : users) {
            resultUsers.add(new UserInfo(user.getFirstName(), user.getLastName(), user.getId(), user.getAge()));
        }

        return ResponseEntity.ok(resultUsers);
    }
    @PutMapping("/users/{id}")
    public ResponseEntity<Void> updteUserById(@PathVariable("id") Long userID, @RequestBody UserInfo userInfo){
        List<UserEntity> users = userRepository.findAll();
        for (UserEntity user : users){
            if(user.getId().equals(userID)){
                user.setFirstName(userInfo.getFirstName());
                user.setLastName(userInfo.getLastName());
            }
            userRepository.save(user);
        }
        return ResponseEntity.ok().build();
    }
}
