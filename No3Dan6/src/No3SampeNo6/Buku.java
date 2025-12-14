
package No3SampeNo6;

public class Buku extends Produk{
    
    public Buku(String nama, int harga){
        this.nama = nama;
        this.harga = harga;
    }
    
    @Override
    String info(){
        return "Produk : Nama" + 
                " Buku  : " + nama +
                " harga : " + harga;
       
    }
}
