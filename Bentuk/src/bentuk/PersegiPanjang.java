
package bentuk;

public class PersegiPanjang extends Bentuk {
    private double Panjang;
    private double lebar;
    
    public PersegiPanjang(double Panjang, double lebar){
        this.Panjang = Panjang;
        this.lebar = lebar;
    }
    
    @Override
    protected double HitungLuas(){
        Luas = lebar * Panjang;
        return Luas;
    }
}
