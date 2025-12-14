
package kendaraan;

public class Pesawat extends Kendaraan{
    
    Pesawat(String nama){
        this.nama = nama;
        this.jenis = "Pesawat";
    }
    
    @Override
    void InfoKendaraan(){
        System.out.println(nama + "Adalah kendaraan jenis " + jenis);
    }
}
