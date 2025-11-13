import java.util.ArrayList;
import java.util.Scanner;

public class Main {
  static Menu[] menuList = {
    new Menu("Mie Ayam", 20000, Kategori.MAKANAN),
    new Menu("Mie Jamur", 25000, Kategori.MAKANAN),
    new Menu("Mie Bakso", 30000, Kategori.MAKANAN),
    new Menu("Mie Kwetiau", 25000, Kategori.MAKANAN),
    new Menu("Es Campur", 10000, Kategori.MINUMAN),
    new Menu("Es Podeng", 15000, Kategori.MINUMAN),
    new Menu("Es Teh", 5000, Kategori.MINUMAN),
    new Menu("Es Pisang ijo", 35000, Kategori.MINUMAN),
  };

  public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        tampilMenu();

        ArrayList<Integer> indexList = new ArrayList<>();
        ArrayList<Integer> qtyList = new ArrayList<>();

        System.out.println("\n===== PEMESANAN =====");
        System.out.println("Masukkan nomor menu dan jumlah. Ketik 'selesai' untuk mengakhiri.");
        
        while (true) {
            System.out.print("Nomor menu (1-8) atau 'selesai': ");
            String input = sc.nextLine();
            
            if (input.equalsIgnoreCase("selesai")) {
                break;
            }
            
            try {
                int nomorMenu = Integer.parseInt(input);
                
                if (nomorMenu < 1 || nomorMenu > menuList.length) {
                    System.out.println("Nomor menu tidak valid! Pilih 1-8.");
                    continue;
                }
                
                System.out.print("Jumlah: ");
                int jumlah = sc.nextInt();
                sc.nextLine(); 
                
                if (jumlah <= 0) {
                    System.out.println("Jumlah harus lebih dari 0!");
                    continue;
                }
                
                indexList.add(nomorMenu - 1);
                qtyList.add(jumlah);
                System.out.println("Ditambahkan: " + menuList[nomorMenu-1].nama + " x" + jumlah);
                
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid! Masukkan nomor menu (1-8) atau 'selesai'.");
            }
        }

        int[] index = new int[indexList.size()];
        int[] qty = new int[qtyList.size()];
        
        for (int i = 0; i < indexList.size(); i++) {
            index[i] = indexList.get(i);
            qty[i] = qtyList.get(i);
        }

        double total = hitungTotal(index, qty);
        cetakStruk(index, qty, total);
        
        sc.close();
    }

    static void tampilMenu() {
        StringBuilder makanan = new StringBuilder("===== MENU MAKANAN =====\n");
        StringBuilder minuman = new StringBuilder("===== MENU MINUMAN =====\n");


        for (int i = 0; i < menuList.length; i++) {
        String item = (i + 1) + ". " + menuList[i].nama + " - Rp" + menuList[i].harga + "\n";

            if(menuList[i].kategori == Kategori.MAKANAN){
              makanan.append(item);
            } else {
              minuman.append(item);
            }
        }

        System.out.println(makanan);
        System.out.println(minuman);
    }

    static double hitungTotal(int[] index, int[] qty) {
        double total = 0;
        for (int i = 0; i < index.length; i++) {
            total += menuList[index[i]].harga * qty[i];
        }
        return total;
    }

    static void cetakStruk(int[] index, int[] qty, double total) {
        System.out.println("\n===== STRUK PEMESANAN =====");
        for (int i = 0; i < index.length; i++) {
            double subTotal = menuList[index[i]].harga * qty[i];
            System.out.println(menuList[index[i]].nama + " x" + qty[i] + " = Rp" + subTotal);
        }

        double pajak = total * 0.1;
        double service = 20000;
        double diskon = 0;
        boolean promoMinuman = false;

        if (total > 100000) diskon = total * 0.1;
        else if (total > 50000) promoMinuman = true;

        double totalAkhir = total + pajak + service - diskon;

        System.out.println("--------------------------");
        System.out.println("Subtotal: Rp" + total);
        System.out.println("Pajak (10%): Rp" + pajak);
        System.out.println("Biaya Pelayanan: Rp" + service);
        if (diskon > 0) System.out.println("Diskon 10%: -Rp" + diskon);
        if (promoMinuman) System.out.println("Promo: Beli 1 gratis 1 minuman");
        System.out.println("TOTAL BAYAR: Rp" + totalAkhir);
    }

}