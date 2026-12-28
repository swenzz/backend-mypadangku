package com.example.cots.menu;

import java.sql.SQLException;
import java.util.List;

public interface Menurepository {

    List<Menu> findAll() throws SQLException;

    void save(Menu m) throws SQLException;

    void update(Menu m) throws SQLException;

    void delete(String id) throws SQLException;

    String nextId() throws SQLException;
}
