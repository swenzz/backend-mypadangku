package com.example.cots.menu;

import java.sql.SQLException;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/menus")
public class MenuController {

    private final Menurepository repo;

    public MenuController(Menurepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Menu> findAll() throws SQLException {
        return repo.findAll();
    }

    @GetMapping("/next-id")
    public String nextId() throws SQLException {
        return repo.nextId();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void save(@RequestBody Menu m) throws SQLException {
        if (m.id == null || m.id.isBlank()) {
            m.id = repo.nextId();
        }
        repo.save(m);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable String id, @RequestBody Menu m) throws SQLException {
        m.id = id;
        repo.update(m);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) throws SQLException {
        repo.delete(id);
    }
}
