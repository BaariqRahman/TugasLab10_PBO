
package kendaraan;

class Mobil extends Kendaraan{
    
    Mobil(String nama){
        this.nama = nama;
        this.jenis = "Mobil";
    }
    
    @Override
    void InfoKendaraan(){
        System.out.println(nama + "Adalah kendaraan Jenis " + jenis);
    }
}
