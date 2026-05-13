package com.billing.demo.system.Service;


import com.billing.demo.system.Repository.UserRepository;
import com.billing.demo.system.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public void saveUser(User user) {
        repo.save(user);
    }

    public User getByUsername(String username) {
        return repo.findByUsername(username);
    }

    public boolean validateLogin(String username, String password) {

        User user = repo.findByUsername(username);

        if (user != null && user.getPassword().equals(password)) {
            return true;
        }

        return false;
    }
}