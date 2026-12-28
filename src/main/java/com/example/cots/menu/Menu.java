package com.example.cots.menu;

public class Menu {

    public String id;
    public String nama;
    public String kategori;
    public int harga;

    public Menu() {
    }

    public Menu(String id, String nama, String kategori, int harga) {
        this.id = id;
        this.nama = nama;
        this.kategori = kategori;
        this.harga = harga;
    }
}
