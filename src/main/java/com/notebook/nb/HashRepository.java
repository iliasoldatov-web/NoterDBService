package com.notebook.nb;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface HashRepository extends JpaRepository<Hash, Integer> {
    Optional<Hash> findById(Integer id);
    Optional<Hash> findByUserIdAndHash(Integer userId, String hash);
    List<Hash> findByUserId(Integer userId);
    void deleteById(Integer id);
}
