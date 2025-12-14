
package No3SampeNo6;

public class main {
    public static void main(String[] args) {
        
        Produk p1 = new Buku("Pemrogramman Java", 50000);
        Produk p2 = new Komik("Naruto", 40000);
        
        System.out.println( p1.info());
        System.out.println(p2.info());
    }
            
}
