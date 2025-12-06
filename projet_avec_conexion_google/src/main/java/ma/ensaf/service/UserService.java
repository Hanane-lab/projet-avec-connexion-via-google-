package ma.ensaf.service;

import org.springframework.stereotype.Service;

import ma.ensaf.entity.User;
import ma.ensaf.repository.UserRepository;

@Service
public class UserService {

    private  UserRepository repo;

    public User login(String email, String password){
        User user = repo.findByEmail(email);
        if(user != null && user.getPassword().equals(password)){
            return user;
        }
        return null;
    }
}

