package com.notebook.nb;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

        private final UserRepository userRepository;

        public UserService(UserRepository userRepository) {
            this.userRepository = userRepository;
        }

        @Transactional
        public User createUser(int id, String tgId, String tgName) {
            return userRepository.save(new User(id, tgId, tgName));
        }

        @Transactional(readOnly = true)
        public Optional<User> getUserById(Integer id) {
            return userRepository.findById(id);
        }

       @Transactional(readOnly = true)
       public Optional<User> getUserByTgId(String tgId) {
        return userRepository.findByTgId(tgId);
    }

    @Transactional(readOnly = true)
        public List<User> getAllUsers() {
            return userRepository.findAll();
        }

        @Transactional
        public void deleteUser(Integer id) {
            userRepository.deleteById(id);
        }
    }