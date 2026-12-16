package com.notebook.nb;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class HashService {
    private final HashRepository hashRepository;

    public HashService(HashRepository hashRepository) {
        this.hashRepository = hashRepository;
    }

    @Transactional
    public Hash createHash(int userId, String ht, String alias) {
        return hashRepository.save(new Hash(userId, ht, alias));
    }

    @Transactional(readOnly = true)
    public Optional<Hash> getHashById(Integer id) {
        return hashRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Hash> getHashByUserIdAndHash(Integer userId, String hash) {
        return hashRepository.findByUserIdAndHash(userId, hash);
    }

    @Transactional(readOnly = true)
    public List<Hash> getHashByUserId(Integer userId) {
        return hashRepository.findByUserId(userId);
    }

    @Transactional(readOnly = true)
    public List<Hash> getAllHashs() {
        return hashRepository.findAll();
    }

    @Transactional
    public void deleteHash(Integer id) {
        hashRepository.deleteById(id);
    }

}
