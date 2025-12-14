
package bentuk;

public class main {
    public static void main(String[] args) {
        
        Bentuk pp = new PersegiPanjang(4, 5);
        Bentuk bs = new BujurSangkar(4);
        Bentuk sg = new Segitiga(6, 8);
        Bentuk lk = new Lingkaran(7);
        
        System.out.println("Luas PersegiPanjang : " + pp.HitungLuas());
        System.out.println("Luas BujurSangkar   : " + bs.HitungLuas());
        System.out.println("Luas Segitiga       : " + sg.HitungLuas());
        System.out.println("Luas Lingkaran      : " + lk.HitungLuas());
    }
}
