
package bentuk;

public class Lingkaran extends Bentuk{
    private double r;
    
    public Lingkaran(double r){
        this.r = r;
    }
    
    @Override
    protected double HitungLuas(){
        Luas = 3.14 * r * r;
        return Luas;
    }
}
