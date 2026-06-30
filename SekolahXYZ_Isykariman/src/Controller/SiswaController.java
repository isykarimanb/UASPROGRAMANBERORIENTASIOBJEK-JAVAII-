/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;


import Koneksi.KoneksiSiswa;
import View.FormSiswa;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author ridwan
 */
public class SiswaController {
    
        FormSiswa form;
    KoneksiSiswa db;

    public SiswaController(FormSiswa form) {

        this.form = form;
        db = new KoneksiSiswa();
    
}
    private boolean validasi() {

    if (form.txtNIS.getText().trim().isEmpty()) {

        JOptionPane.showMessageDialog(null, "NIS masih kosong");
        form.txtNIS.requestFocus();
        return false;

    }

    if (!form.txtNIS.getText().matches("\\d+")) {

        JOptionPane.showMessageDialog(null, "NIS hanya angka");
        form.txtNIS.requestFocus();
        return false;

    }

    if (form.txtNama.getText().trim().isEmpty()) {

        JOptionPane.showMessageDialog(null, "Nama masih kosong");
        form.txtNama.requestFocus();
        return false;

    }

    if (form.txtEmail.getText().trim().isEmpty()) {

        JOptionPane.showMessageDialog(null, "Email masih kosong");
        form.txtEmail.requestFocus();
        return false;

    }

    if (form.txtHP.getText().trim().isEmpty()) {

        JOptionPane.showMessageDialog(null, "No HP masih kosong");
        form.txtHP.requestFocus();
        return false;

    }

    if (form.cmbJurusan.getSelectedIndex() == 0) {

        JOptionPane.showMessageDialog(null, "Pilih jurusan");
        return false;

    }

    return true;

}
    public void simpan() {

    if (!validasi()) {

        return;

    }

    boolean hasil = db.simpan(
            form.txtNIS.getText(),
            form.txtNama.getText(),
            form.txtEmail.getText(),
            form.txtHP.getText(),
            form.cmbJurusan.getSelectedItem().toString()
    );

    if (hasil) {

        JOptionPane.showMessageDialog(null, "Data berhasil disimpan");

        reset();

        tampilData();

    } else {

        JOptionPane.showMessageDialog(null, "Data gagal disimpan");

    }

}

    public void cari() {

    try {

        ResultSet rs = db.cari(form.txtCari.getText());

        if (rs.next()) {

            form.txtNIS.setText(rs.getString("nis"));
            form.txtNama.setText(rs.getString("nama"));
            form.txtEmail.setText(rs.getString("email"));
            form.txtHP.setText(rs.getString("no_hp"));
            form.cmbJurusan.setSelectedItem(rs.getString("jurusan"));

        } else {

            JOptionPane.showMessageDialog(null, "Data tidak ditemukan");

        }

    } catch (Exception e) {

        e.printStackTrace();

    }

}
    public void edit() {

    if (!validasi()) {

        return;

    }

    boolean hasil = db.edit(
            form.txtNIS.getText(),
            form.txtNama.getText(),
            form.txtEmail.getText(),
            form.txtHP.getText(),
            form.cmbJurusan.getSelectedItem().toString()
    );

    if (hasil) {

        JOptionPane.showMessageDialog(null, "Data berhasil diubah");

        tampilData();

        reset();

    }

}
    public void hapus() {

    int jawab = JOptionPane.showConfirmDialog(
            null,
            "Yakin ingin menghapus?",
            "Konfirmasi",
            JOptionPane.YES_NO_OPTION);

    if (jawab == JOptionPane.YES_OPTION) {

        boolean hasil = db.hapus(form.txtNIS.getText());

        if (hasil) {

            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");

            tampilData();

            reset();

        }

    }

}
    public void reset() {

    form.txtNIS.setText("");
    form.txtNama.setText("");
    form.txtEmail.setText("");
    form.txtHP.setText("");
    form.txtCari.setText("");

    form.cmbJurusan.setSelectedIndex(0);

    form.txtNIS.requestFocus();

}
    public void tampilData() {

    DefaultTableModel model = new DefaultTableModel();

    model.addColumn("NIS");
    model.addColumn("Nama");
    model.addColumn("Email");
    model.addColumn("No HP");
    model.addColumn("Jurusan");

    try {

        ResultSet rs = db.tampil();

        while (rs.next()) {

            model.addRow(new Object[]{
                rs.getString("nis"),
                rs.getString("nama"),
                rs.getString("email"),
                rs.getString("no_hp"),
                rs.getString("jurusan")
            });

        }

        form.tblSiswa.setModel(model);

    } catch (Exception e) {

        e.printStackTrace();

    }

}
    public void pilihData() {

    int baris = form.tblSiswa.getSelectedRow();

    form.txtNIS.setText(form.tblSiswa.getValueAt(baris, 0).toString());

    form.txtNama.setText(form.tblSiswa.getValueAt(baris, 1).toString());

    form.txtEmail.setText(form.tblSiswa.getValueAt(baris, 2).toString());

    form.txtHP.setText(form.tblSiswa.getValueAt(baris, 3).toString());

    form.cmbJurusan.setSelectedItem(
            form.tblSiswa.getValueAt(baris, 4).toString());

}
    public void cariData(String keyword) {

    DefaultTableModel model = new DefaultTableModel();

    model.addColumn("NIS");
    model.addColumn("Nama");
    model.addColumn("Email");
    model.addColumn("No HP");
    model.addColumn("Jurusan");

    try {

        ResultSet rs = db.cariLike(keyword);

        while (rs.next()) {

            model.addRow(new Object[]{
                rs.getString("nis"),
                rs.getString("nama"),
                rs.getString("email"),
                rs.getString("no_hp"),
                rs.getString("jurusan")
            });

        }

        form.tblSiswa.setModel(model);

    } catch (Exception e) {

        e.printStackTrace();

    }

}
}