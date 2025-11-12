package aplikasiPenghitungNilai;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import aplikasiPenghitungNilai.mahasiswa;
import java.util.ArrayList;
/**
 *
 * @author Dhinara Shaffina
 */
public class inputDataMahasiswa {
    
    ArrayList<mahasiswa>data;
    
    public inputDataMahasiswa(){
        data = new ArrayList();
    }
    
    public void insertData(mahasiswa mhs){
      data.add(mhs);
    }
    
    public ArrayList<mahasiswa>getAll(){
        return data;
    }
    
    public void deleteData(int index){
        data.remove(index);
    }
}
