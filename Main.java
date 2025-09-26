/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package overriding;

/**
 *
 * @author msi 14
 */
public class Main {
    public static void main(String [] args){
        Lingkaran l = new Lingkaran();
        l.hitungLuas(14);
        l.hitungKeliling(14);
        l.tampilData();
        
        System.out.println("-----------------");
        
        SegitigaSamaKaki sg = new SegitigaSamaKaki();
        sg.hitungLuas(8, 3);
        sg.hitungKeliling(8, 3);
        sg.tampilData();
        
        System.out.println("-----------------");
        
        SegiEmpat se = new SegiEmpat();
        se.hitungLuas(5, 8);
        se.hitungKeliling(5, 8);
        se.hitngDiagonal(5, 8);
        se.tampilData();
    }
}
