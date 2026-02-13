package dev.java10x.PersonaAPI.service;

import dev.java10x.PersonaAPI.model.User;
import dev.java10x.PersonaAPI.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    //listar
    public List<User> getAll() {
        return userRepository.findAll();
    }
    //CRIAR
    public User save(User user) {return userRepository.save(user);}
    //Deletar
    public void delete(Long id){userRepository.deleteById(id);};

}
