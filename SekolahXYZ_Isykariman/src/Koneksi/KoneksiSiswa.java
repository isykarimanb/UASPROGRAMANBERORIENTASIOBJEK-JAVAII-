/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Koneksi;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author ridwan
 */
public class KoneksiSiswa {
    
        Connection conn = KoneksiDatabase.getConnection();
        
        public boolean simpan(String nis,
        String nama,
        String email,
        String hp,
        String jurusan) {

    try {

        String sql =
        "INSERT INTO siswa VALUES(?,?,?,?,?)";

        PreparedStatement ps =
        conn.prepareStatement(sql);

        ps.setString(1, nis);
        ps.setString(2, nama);
        ps.setString(3, email);
        ps.setString(4, hp);
        ps.setString(5, jurusan);

        return ps.executeUpdate() > 0;

    } catch (Exception e) {

        e.printStackTrace();

    }

    return false;

}
        
        public ResultSet cari(String nis){

    try{

        String sql=
        "SELECT * FROM siswa WHERE nis=?";

        PreparedStatement ps=
        conn.prepareStatement(sql);

        ps.setString(1, nis);

        return ps.executeQuery();

    }catch(Exception e){

        e.printStackTrace();

    }

    return null;

}
        public boolean edit(String nis,
        String nama,
        String email,
        String hp,
        String jurusan){

    try{

        String sql=
        "UPDATE siswa SET nama=?,email=?,no_hp=?,jurusan=? WHERE nis=?";

        PreparedStatement ps=
        conn.prepareStatement(sql);

        ps.setString(1,nama);
        ps.setString(2,email);
        ps.setString(3,hp);
        ps.setString(4,jurusan);
        ps.setString(5,nis);

        return ps.executeUpdate()>0;

    }catch(Exception e){

        e.printStackTrace();

    }

    return false;

}
        public boolean hapus(String nis){

    try{

        String sql=
        "DELETE FROM siswa WHERE nis=?";

        PreparedStatement ps=
        conn.prepareStatement(sql);

        ps.setString(1,nis);

        return ps.executeUpdate()>0;

    }catch(Exception e){

        e.printStackTrace();

    }

    return false;

}
        public ResultSet tampil(){

    try{

        String sql="SELECT * FROM siswa";

        PreparedStatement ps=
        conn.prepareStatement(sql);

        return ps.executeQuery();

    }catch(Exception e){

        e.printStackTrace();

    }

    return null;

}
        public ResultSet cariLike(String keyword) {

    try {

        String sql = "SELECT * FROM siswa "
                   + "WHERE nis LIKE ? "
                   + "OR nama LIKE ? "
                   + "OR email LIKE ? "
                   + "OR no_hp LIKE ? "
                   + "OR jurusan LIKE ?";

        PreparedStatement ps = conn.prepareStatement(sql);

        String cari = "%" + keyword + "%";

        ps.setString(1, cari);
        ps.setString(2, cari);
        ps.setString(3, cari);
        ps.setString(4, cari);
        ps.setString(5, cari);

        return ps.executeQuery();

    } catch (Exception e) {

        e.printStackTrace();

    }

    return null;

}
    
}
