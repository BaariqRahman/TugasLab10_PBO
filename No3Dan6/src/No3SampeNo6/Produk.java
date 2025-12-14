
package No3SampeNo6;


abstract class Produk {
    protected String nama;
    protected int harga;
    
    public void setNama(String nama){
        this.nama = nama;
    }
    
    public String getNama(String nama){
        return nama;
    }
    
    public void setHarga(int harga){
        this.harga = harga;
    }
    
    public int getHarga(int harga){
        return harga;
    }
    
    abstract String info();
}
