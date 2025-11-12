package aplikasiPenghitungNilai;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author Dhinara Shaffina
 */
public class mahasiswa {
    
    private String npm, nama, alamat, mataKuliah;
    private double nilai1, nilai2, nilai3, nilai4, nilai5;
    private double nilaiAkhir;
    
    public mahasiswa(String npm, String nama, String alamat, String mataKuliah, double nilai1, double nilai2, double nilai3, double nilai4, double nilai5){
        this.npm = npm;
        this.nama = nama;
        this.alamat = alamat;
        this.mataKuliah = mataKuliah;
        this.nilai1 = nilai1;
        this.nilai2 = nilai2;
        this.nilai3 = nilai3;
        this.nilai4 = nilai4;
        this.nilai5 = nilai5;
    }
    
    public mahasiswa(){
        
    }
    public double hitungNilaiAkhir(){
        return (nilai1 * 0.10) + (nilai2 * 0.15) + (nilai3 * 0.25) + (nilai4 + 0.15) + (nilai5 * 0.35);
    }
    
    public String getalamat(){
        return alamat;
    }
    
    public String getnpm(){
        return npm;
    }
    
    public String getnama(){
        return nama;
    }
    
    public String getmataKuliah(){
        return mataKuliah;
    }
    
    public double getnilaiAkhir(){
        nilaiAkhir = hitungNilaiAkhir();
        return nilaiAkhir;
    }
}
    

