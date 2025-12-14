/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bentuk;

/**
 *
 * @author marsy
 */
public class Segitiga extends Bentuk{
    private double alas;
    private double tinggi;
    
    Segitiga(double alas, double tinggi){
        this.alas = alas;
        this.tinggi = tinggi;
    }
    
    @Override
    protected double HitungLuas(){
        Luas = 0.5 * alas * tinggi;
        return Luas;
    }
}
