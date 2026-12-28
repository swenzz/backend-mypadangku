package com.example.cots.menu;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.sql.DataSource;
import org.springframework.stereotype.Repository;

@Repository
public class Mysqlmenurepository implements Menurepository {

    private final DataSource dataSource;

    public Mysqlmenurepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    private Connection conn() throws SQLException {
        return dataSource.getConnection();
    }

    @Override
    public List<Menu> findAll() throws SQLException {
        List<Menu> list = new ArrayList<>();
        String sql = "SELECT id_menu, nama_menu, kategori, harga_menu FROM menu ORDER BY id_menu";
        try (Connection c = conn(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Menu(
                        rs.getString("id_menu"),
                        rs.getString("nama_menu"),
                        rs.getString("kategori"),
                        rs.getInt("harga_menu")
                ));
            }
        }
        return list;
    }

    @Override
    public void save(Menu m) throws SQLException {
        String sql = "INSERT INTO menu (id_menu, nama_menu, kategori, harga_menu) VALUES (?, ?, ?, ?)";
        try (Connection c = conn(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, m.id);
            ps.setString(2, m.nama);
            ps.setString(3, m.kategori);
            ps.setInt(4, m.harga);
            ps.executeUpdate();
        }
    }

    @Override
    public void update(Menu m) throws SQLException {
        String sql = "UPDATE menu SET nama_menu=?, kategori=?, harga_menu=? WHERE id_menu=?";
        try (Connection c = conn(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, m.nama);
            ps.setString(2, m.kategori);
            ps.setInt(3, m.harga);
            ps.setString(4, m.id);
            ps.executeUpdate();
        }
    }

    @Override
    public void delete(String id) throws SQLException {
        String sql = "DELETE FROM menu WHERE id_menu=?";
        try (Connection c = conn(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public String nextId() throws SQLException {
        String sql = "SELECT id_menu FROM menu ORDER BY id_menu DESC LIMIT 1";
        try (Connection c = conn(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            int n = rs.next() ? Integer.parseInt(rs.getString(1).substring(2)) + 1 : 1;
            return String.format("MN%03d", n);
        }
    }
}
