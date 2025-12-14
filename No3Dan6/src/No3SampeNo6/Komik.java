
package No3SampeNo6;

public class Komik extends Produk{
    
    public Komik(String nama, int harga){
        this.nama = nama;
        this.harga = harga;
    }
    
    @Override
    String info(){
        return "produk : Nama" +
                " Komik  : " + nama +
                " harga : " + harga;
    }
}
