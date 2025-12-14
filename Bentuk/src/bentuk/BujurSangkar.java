
package bentuk;

public class BujurSangkar extends Bentuk {
    private double sisi;
    
    BujurSangkar(double sisi){
        this.sisi = sisi;
        
    }
    
    @Override
    protected double HitungLuas(){
        Luas = sisi * sisi;
        return Luas;
    }
}
