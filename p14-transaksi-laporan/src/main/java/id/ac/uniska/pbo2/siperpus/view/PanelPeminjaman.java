package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.time.LocalDate;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;

public class PanelPeminjaman extends javax.swing.JPanel {

    // Dibuat sebelum initComponents() karena dipakai sebagai model JTable
    private final BarisLaporanTableModel model = new BarisLaporanTableModel();

    /** Membuat panel baru. */
    public PanelPeminjaman() {
        initComponents();

        // Kode tambahan yang tidak tersedia di jendela Properties
        peminjamanBaruLabel.putClientProperty("FlatLaf.styleClass", "h4");
        belumKembaliLabel.putClientProperty("FlatLaf.styleClass", "h4");
        anggotaCombo.setRenderer(new PenampilPilihan());
        bukuCombo.setRenderer(new PenampilPilihan());
        tanggalPinjamField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        tanggalKembaliField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");

        peminjamanTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        peminjamanTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        peminjamanTable.getColumnModel().getColumn(0).setPreferredWidth(40);
        peminjamanTable.getColumnModel().getColumn(4).setPreferredWidth(220);

        // Tombol Kembalikan hanya aktif jika ada baris yang dipilih
        peminjamanTable.getSelectionModel().addListSelectionListener(
                e -> kembalikanButton.setEnabled(peminjamanTable.getSelectedRow() >= 0));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gbc;
        atasPanel = new javax.swing.JPanel();
        peminjamanBaruLabel = new javax.swing.JLabel();
        peminjamanBaruLabel.setText("Peminjaman baru");
        formPanel = new javax.swing.JPanel();
        anggotaLabel = new javax.swing.JLabel();
        anggotaLabel.setText("Anggota");
        anggotaCombo = new javax.swing.JComboBox<>();
        anggotaCombo.setModel(new javax.swing.DefaultComboBoxModel<>());
        tanggalPinjamLabel = new javax.swing.JLabel();
        tanggalPinjamLabel.setText("Tanggal pinjam");
        tanggalPinjamField = new javax.swing.JTextField();
        tanggalPinjamField.setColumns(10);
        bukuLabel = new javax.swing.JLabel();
        bukuLabel.setText("Buku");
        bukuCombo = new javax.swing.JComboBox<>();
        bukuCombo.setModel(new javax.swing.DefaultComboBoxModel<>());
        pinjamButton = new javax.swing.JButton();
        pinjamButton.setText("Pinjam");
        formPanel.setLayout(new java.awt.GridBagLayout());
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.fill = 0;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 0.0;
        gbc.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(anggotaLabel, gbc);
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.fill = 2;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 1.0;
        gbc.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(anggotaCombo, gbc);
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.fill = 0;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 0.0;
        gbc.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(tanggalPinjamLabel, gbc);
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 3;
        gbc.gridy = 0;
        gbc.fill = 0;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 0.0;
        gbc.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(tanggalPinjamField, gbc);
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = 0;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 0.0;
        gbc.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(bukuLabel, gbc);
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.fill = 2;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 0.0;
        gbc.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(bukuCombo, gbc);
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 3;
        gbc.gridy = 1;
        gbc.fill = 2;
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 0.0;
        gbc.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(pinjamButton, gbc);
        atasPanel.setLayout(new java.awt.BorderLayout(0, 6));
        atasPanel.add(peminjamanBaruLabel, java.awt.BorderLayout.NORTH);
        atasPanel.add(formPanel, java.awt.BorderLayout.CENTER);
        tengahPanel = new javax.swing.JPanel();
        belumKembaliLabel = new javax.swing.JLabel();
        belumKembaliLabel.setText("Buku yang belum dikembalikan");
        tabelScroll = new javax.swing.JScrollPane();
        peminjamanTable = new javax.swing.JTable();
        peminjamanTable.setModel(model);
        tabelScroll.setViewportView(peminjamanTable);
        bawahPanel = new javax.swing.JPanel();
        kembaliPanel = new javax.swing.JPanel();
        tanggalKembaliLabel = new javax.swing.JLabel();
        tanggalKembaliLabel.setText("Tanggal kembali");
        tanggalKembaliField = new javax.swing.JTextField();
        tanggalKembaliField.setColumns(10);
        kembalikanButton = new javax.swing.JButton();
        kembalikanButton.setText("Kembalikan");
        kembalikanButton.setEnabled(false);
        kembaliPanel.setLayout(new java.awt.FlowLayout(0));
        kembaliPanel.add(tanggalKembaliLabel);
        kembaliPanel.add(tanggalKembaliField);
        kembaliPanel.add(kembalikanButton);
        statusLabel = new javax.swing.JLabel();
        statusLabel.setText(" ");
        bawahPanel.setLayout(new java.awt.BorderLayout(0, 8));
        bawahPanel.add(kembaliPanel, java.awt.BorderLayout.NORTH);
        bawahPanel.add(statusLabel, java.awt.BorderLayout.SOUTH);
        tengahPanel.setLayout(new java.awt.BorderLayout(0, 6));
        tengahPanel.add(belumKembaliLabel, java.awt.BorderLayout.NORTH);
        tengahPanel.add(tabelScroll, java.awt.BorderLayout.CENTER);
        tengahPanel.add(bawahPanel, java.awt.BorderLayout.SOUTH);
        setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        setLayout(new java.awt.BorderLayout(0, 16));
        add(atasPanel, java.awt.BorderLayout.NORTH);
        add(tengahPanel, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    public void setTanggal(String tanggal) {
        tanggalPinjamField.setText(tanggal);
        tanggalKembaliField.setText(tanggal);
    }

    public JButton getPinjamButton() {
        return pinjamButton;
    }

    public JButton getKembalikanButton() {
        return kembalikanButton;
    }

    public String getTanggalPinjam() {
        return tanggalPinjamField.getText();
    }

    public String getTanggalKembali() {
        return tanggalKembaliField.getText();
    }

    public Anggota getAnggotaTerpilih() {
        return (Anggota) anggotaCombo.getSelectedItem();
    }

    public Buku getBukuTerpilih() {
        return (Buku) bukuCombo.getSelectedItem();
    }

    public BarisLaporan getPeminjamanTerpilih() {
        int baris = peminjamanTable.getSelectedRow();
        return baris < 0 ? null : model.get(peminjamanTable.convertRowIndexToModel(baris));
    }

    public void tampilkanPilihan(List<Anggota> daftarAnggota, List<Buku> daftarBuku) {
        Anggota anggotaLama = getAnggotaTerpilih();
        Buku bukuLama = getBukuTerpilih();
        anggotaCombo.removeAllItems();
        for (Anggota a : daftarAnggota) {
            anggotaCombo.addItem(a);
            if (anggotaLama != null && a.id() == anggotaLama.id()) {
                anggotaCombo.setSelectedItem(a);
            }
        }
        bukuCombo.removeAllItems();
        for (Buku b : daftarBuku) {
            bukuCombo.addItem(b);
            if (bukuLama != null && b.id() == bukuLama.id()) {
                bukuCombo.setSelectedItem(b);
            }
        }
    }

    public void tampilkanPeminjamanAktif(List<BarisLaporan> data, LocalDate acuan) {
        model.setData(data, acuan);
    }

    public void tampilkanInfo(String pesan) {
        statusLabel.setText(pesan);
    }

    public void tampilkanPeringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }

    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Kesalahan", JOptionPane.ERROR_MESSAGE);
    }

    public boolean konfirmasi(String pertanyaan) {
        return JOptionPane.showConfirmDialog(this, pertanyaan, "Konfirmasi",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel atasPanel;
    private javax.swing.JLabel peminjamanBaruLabel;
    private javax.swing.JPanel formPanel;
    private javax.swing.JLabel anggotaLabel;
    private javax.swing.JComboBox<Anggota> anggotaCombo;
    private javax.swing.JLabel tanggalPinjamLabel;
    private javax.swing.JTextField tanggalPinjamField;
    private javax.swing.JLabel bukuLabel;
    private javax.swing.JComboBox<Buku> bukuCombo;
    private javax.swing.JButton pinjamButton;
    private javax.swing.JPanel tengahPanel;
    private javax.swing.JLabel belumKembaliLabel;
    private javax.swing.JScrollPane tabelScroll;
    private javax.swing.JTable peminjamanTable;
    private javax.swing.JPanel bawahPanel;
    private javax.swing.JPanel kembaliPanel;
    private javax.swing.JLabel tanggalKembaliLabel;
    private javax.swing.JTextField tanggalKembaliField;
    private javax.swing.JButton kembalikanButton;
    private javax.swing.JLabel statusLabel;
    // End of variables declaration//GEN-END:variables
}
