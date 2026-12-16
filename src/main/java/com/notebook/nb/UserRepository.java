package com.notebook.nb;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {
        Optional<User> findById(Integer id);
        Optional<User> findByTgId(String tgId);
        void deleteById(Integer id);

}

