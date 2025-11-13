enum Kategori {
  MAKANAN,
  MINUMAN
}

public class Menu {
  String nama;
  int harga;
  Kategori kategori;

  Menu(String nama, int harga, Kategori kategori){
    this.nama = nama;
    this.harga = harga;
    this.kategori = kategori;
  }
}