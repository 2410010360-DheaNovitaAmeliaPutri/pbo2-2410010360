package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.awt.Component;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;

public class PenampilPilihan extends DefaultListCellRenderer {

    @Override
    public Component getListCellRendererComponent(JList<?> list, Object nilai, int indeks,
            boolean dipilih, boolean fokus) {
        super.getListCellRendererComponent(list, nilai, indeks, dipilih, fokus);
        if (nilai instanceof Anggota a) {
            setText(a.npm() + "  " + a.nama());
        } else if (nilai instanceof Buku b) {
            setText(b.kode() + "  " + b.judul() + " (stok " + b.stok() + ")");
        }
        return this;
    }
}
