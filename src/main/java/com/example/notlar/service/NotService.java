package com.example.notlar.service;

import com.example.notlar.model.Not;
import com.example.notlar.repository.NotRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

/** Is mantigi katmani. */
@Service
public class NotService {

    private final NotRepository repository;

    public NotService(NotRepository repository) {
        this.repository = repository;
    }

    public List<Not> hepsiniGetir() {
        return repository.findAll();
    }

    public Not getir(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Not bulunamadi: " + id));
    }

    public Not kaydet(Not not) {
        not.setId(null); // yeni kayit olarak eklensin
        return repository.save(not);
    }

    public void sil(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Not bulunamadi: " + id);
        }
        repository.deleteById(id);
    }
}
