package com.edcarlos.edcorps.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.edcarlos.edcorps.bussiness.UserService;
import com.edcarlos.edcorps.infrastructure.entities.User;




@RestController
@RequestMapping("/user")
public class UserController {
  
  private final UserService userService;

  public UserController(UserService userService) {
      this.userService = userService;
  }

  @PostMapping
  public ResponseEntity<User> saveUser(@RequestBody User user) {
      return ResponseEntity.ok().body(userService.saveUser(user));
  }

  @GetMapping
  public ResponseEntity<List<User>> findAllUser() {
      return ResponseEntity.ok().body(userService.findAllUser());
  }
  
  @PutMapping
  public ResponseEntity<User> updateUser(@RequestBody User user) {
      return ResponseEntity.ok().body(userService.updateUser(user));
  }

  @DeleteMapping
  public ResponseEntity<Void> deleteUser(@RequestParam("id") String id){
    userService.deleteUser(id);
    return ResponseEntity.accepted().build();
  }
}
