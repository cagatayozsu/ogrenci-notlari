package com.example.notlar.controller;

import com.example.notlar.model.Not;
import com.example.notlar.service.NotService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** HTTP isteklerini karsilayan REST katmani. */
@RestController
@RequestMapping("/api/notlar")
public class NotController {

    private final NotService service;

    public NotController(NotService service) {
        this.service = service;
    }

    @GetMapping
    public List<Not> listele() {
        return service.hepsiniGetir();
    }

    @GetMapping("/{id}")
    public Not getir(@PathVariable Long id) {
        return service.getir(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Not ekle(@Valid @RequestBody Not not) {
        return service.kaydet(not);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void sil(@PathVariable Long id) {
        service.sil(id);
    }
}
