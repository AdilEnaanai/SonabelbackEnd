package venus.ventes.sonabelbackend.controller;

import org.springframework.web.bind.annotation.*;
import venus.ventes.sonabelbackend.model.User;
import venus.ventes.sonabelbackend.model.UserRequest;
import venus.ventes.sonabelbackend.model.UserResponse;
import venus.ventes.sonabelbackend.repository.UserRepository;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class UserController {
    final UserRepository userRepository;
    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    @PostMapping("users")
    public User addUser(@RequestBody User user){
        return userRepository.save(user);
    }
    @GetMapping("users")
    public List<User> findAll(){
        return userRepository.findAll();
    }
    @DeleteMapping("users/{id}")
    public void deleteUser(@PathVariable Long id){
        userRepository.deleteById(id);
    }
    @PostMapping("users/auth")
    public UserResponse authentication(@RequestBody UserRequest user){
        return userRepository.findByEmailAndPassword(user.getEmail(),user.getPassword()).toDTO();    }
}
