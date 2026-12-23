package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.RekapBuku;
import id.ac.uniska.pbo2.siperpus.model.StatusPeminjaman;
import java.awt.print.PrinterException;
import java.nio.file.Path;
import java.text.MessageFormat;
import java.time.LocalDate;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.TableModel;

public class PanelLaporan extends javax.swing.JPanel {

    // Dibuat sebelum initComponents() karena dipakai sebagai model kedua JTable
    private final BarisLaporanTableModel peminjamanModel = new BarisLaporanTableModel();
    private final RekapBukuTableModel rekapModel = new RekapBukuTableModel();

    /** Membuat panel baru. */
    public PanelLaporan() {
        initComponents();

        // Kode tambahan yang tidak tersedia di jendela Properties
        dariField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        sampaiField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        peminjamanTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        peminjamanTable.getColumnModel().getColumn(0).setPreferredWidth(40);
        peminjamanTable.getColumnModel().getColumn(4).setPreferredWidth(200);
        rekapTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        rekapTable.getColumnModel().getColumn(1).setPreferredWidth(280);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        penyaringPanel = new javax.swing.JPanel();
        dariLabel = new javax.swing.JLabel();
        dariLabel.setText("Tanggal pinjam dari");
        dariField = new javax.swing.JTextField();
        dariField.setColumns(10);
        sampaiLabel = new javax.swing.JLabel();
        sampaiLabel.setText("sampai");
        sampaiField = new javax.swing.JTextField();
        sampaiField.setColumns(10);
        statusFilterLabel = new javax.swing.JLabel();
        statusFilterLabel.setText("Status");
        statusCombo = new javax.swing.JComboBox<>();
        statusCombo.setModel(new javax.swing.DefaultComboBoxModel<>(StatusPeminjaman.values()));
        tampilkanButton = new javax.swing.JButton();
        tampilkanButton.setText("Tampilkan");
        penyaringPanel.setLayout(new java.awt.FlowLayout(0));
        penyaringPanel.add(dariLabel);
        penyaringPanel.add(dariField);
        penyaringPanel.add(sampaiLabel);
        penyaringPanel.add(sampaiField);
        penyaringPanel.add(statusFilterLabel);
        penyaringPanel.add(statusCombo);
        penyaringPanel.add(tampilkanButton);
        jenisLaporanTab = new javax.swing.JTabbedPane();
        peminjamanScroll = new javax.swing.JScrollPane();
        peminjamanTable = new javax.swing.JTable();
        peminjamanTable.setModel(peminjamanModel);
        peminjamanScroll.setViewportView(peminjamanTable);
        rekapScroll = new javax.swing.JScrollPane();
        rekapTable = new javax.swing.JTable();
        rekapTable.setModel(rekapModel);
        rekapScroll.setViewportView(rekapTable);
        jenisLaporanTab.addTab("Daftar Peminjaman", peminjamanScroll);
        jenisLaporanTab.addTab("Rekap per Buku", rekapScroll);
        bawahPanel = new javax.swing.JPanel();
        ringkasanLabel = new javax.swing.JLabel();
        ringkasanLabel.setText(" ");
        tombolPanel = new javax.swing.JPanel();
        eksporButton = new javax.swing.JButton();
        eksporButton.setText("Ekspor CSV");
        cetakButton = new javax.swing.JButton();
        cetakButton.setText("Cetak");
        tombolPanel.setLayout(new java.awt.FlowLayout(2));
        tombolPanel.add(eksporButton);
        tombolPanel.add(cetakButton);
        bawahPanel.setLayout(new java.awt.BorderLayout(0, 0));
        bawahPanel.add(ringkasanLabel, java.awt.BorderLayout.WEST);
        bawahPanel.add(tombolPanel, java.awt.BorderLayout.EAST);
        setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        setLayout(new java.awt.BorderLayout(0, 8));
        add(penyaringPanel, java.awt.BorderLayout.NORTH);
        add(jenisLaporanTab, java.awt.BorderLayout.CENTER);
        add(bawahPanel, java.awt.BorderLayout.SOUTH);
    }// </editor-fold>//GEN-END:initComponents

    public void setRentang(String dari, String sampai) {
        dariField.setText(dari);
        sampaiField.setText(sampai);
    }

    public String getDari() {
        return dariField.getText();
    }

    public String getSampai() {
        return sampaiField.getText();
    }

    public StatusPeminjaman getStatus() {
        return (StatusPeminjaman) statusCombo.getSelectedItem();
    }

    public JButton getTampilkanButton() {
        return tampilkanButton;
    }

    public JButton getEksporButton() {
        return eksporButton;
    }

    public JButton getCetakButton() {
        return cetakButton;
    }

    public void tampilkanLaporan(List<BarisLaporan> peminjaman, List<RekapBuku> rekap, LocalDate acuan) {
        peminjamanModel.setData(peminjaman, acuan);
        rekapModel.setData(rekap);
    }

    public void tampilkanRingkasan(String teks) {
        ringkasanLabel.setText(teks);
    }

    private JTable tabelAktif() {
        return jenisLaporanTab.getSelectedIndex() == 0 ? peminjamanTable : rekapTable;
    }

    public String getJudulLaporanAktif() {
        return jenisLaporanTab.getTitleAt(jenisLaporanTab.getSelectedIndex());
    }

    public TableModel getModelAktif() {
        return tabelAktif().getModel();
    }

    public Path pilihFileCsv(String namaAwal) {
        JFileChooser pemilih = new JFileChooser();
        pemilih.setSelectedFile(new java.io.File(namaAwal));
        return pemilih.showSaveDialog(this) == JFileChooser.APPROVE_OPTION
                ? pemilih.getSelectedFile().toPath() : null;
    }

    public boolean cetakTabelAktif(String judul) throws PrinterException {
        return tabelAktif().print(JTable.PrintMode.FIT_WIDTH,
                new MessageFormat(judul), new MessageFormat("Halaman {0}"));
    }

    public void tampilkanInfo(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    public void tampilkanPeringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }

    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Kesalahan", JOptionPane.ERROR_MESSAGE);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel penyaringPanel;
    private javax.swing.JLabel dariLabel;
    private javax.swing.JTextField dariField;
    private javax.swing.JLabel sampaiLabel;
    private javax.swing.JTextField sampaiField;
    private javax.swing.JLabel statusFilterLabel;
    private javax.swing.JComboBox<StatusPeminjaman> statusCombo;
    private javax.swing.JButton tampilkanButton;
    private javax.swing.JTabbedPane jenisLaporanTab;
    private javax.swing.JScrollPane peminjamanScroll;
    private javax.swing.JTable peminjamanTable;
    private javax.swing.JScrollPane rekapScroll;
    private javax.swing.JTable rekapTable;
    private javax.swing.JPanel bawahPanel;
    private javax.swing.JLabel ringkasanLabel;
    private javax.swing.JPanel tombolPanel;
    private javax.swing.JButton eksporButton;
    private javax.swing.JButton cetakButton;
    // End of variables declaration//GEN-END:variables
}
