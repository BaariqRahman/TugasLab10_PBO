
package kendaraan;

public class Motor extends Kendaraan{
    
    Motor(String nama){
        this.nama = nama;
        this.jenis = "Motor";
    }
    
    @Override
    void InfoKendaraan(){
        System.out.println(nama + "Adalah Kendaraan jenis " + jenis);
    }
}
