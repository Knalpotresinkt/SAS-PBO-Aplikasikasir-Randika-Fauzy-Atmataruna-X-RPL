package com.mycompany.aplikasikasir;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;


class Barang {
    private String namaBarang;
    private double hargaBarang;
    private int jumlahBarang;

    public Barang(String namaBarang, double hargaBarang, int jumlahBarang) {
        this.namaBarang = namaBarang;
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public double getHargaBarang() {
        return hargaBarang;
    }

    public int getJumlahBarang() {
        return jumlahBarang;
    }


    public double hitungDiskon() {
        return 0;
    }

    public double totalHarga() {
        return (hargaBarang * jumlahBarang) - hitungDiskon();
    }
}



class Makanan extends Barang {
    public Makanan(String namaBarang, double hargaBarang, int jumlahBarang) {
        super(namaBarang, hargaBarang, jumlahBarang);
    }


    @Override
    public double hitungDiskon() {
        return (getHargaBarang() * getJumlahBarang()) * 0.10; 
    }
}

class Minuman extends Barang {
    public Minuman(String namaBarang, double hargaBarang, int jumlahBarang) {
        super(namaBarang, hargaBarang, jumlahBarang);
    }


    @Override
    public double hitungDiskon() {
        return (getHargaBarang() * getJumlahBarang()) * 0.05; 
    }
}

public class Aplikasikasir extends JFrame {

    JLabel lblNama = new JLabel("Nama Barang");
    JLabel lblHarga = new JLabel("Harga");
    JLabel lblJumlah = new JLabel("Jumlah");
    JLabel lblJenis = new JLabel("Jenis");

    JTextField txtNama = new JTextField();
    JTextField txtHarga = new JTextField();
    JTextField txtJumlah = new JTextField();

    String[] jenis = {"Makanan", "Minuman"};
    JComboBox<String> cmbJenis = new JComboBox<>(jenis);

    JButton btnTambah = new JButton("Tambah");
    JButton btnTotal = new JButton("Hitung Total");

    JTable table;
    DefaultTableModel model;

    JLabel lblTotal = new JLabel("Total Bayar : Rp 0");

    double grandTotal = 0;

    public Aplikasikasir() {
        setTitle("Aplikasi Kasir");
        setSize(700, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        lblNama.setBounds(20, 20, 120, 25);
        txtNama.setBounds(150, 20, 150, 25);

        lblHarga.setBounds(20, 60, 120, 25);
        txtHarga.setBounds(150, 60, 150, 25);

        lblJumlah.setBounds(20, 100, 120, 25);
        txtJumlah.setBounds(150, 100, 150, 25);

        lblJenis.setBounds(20, 140, 120, 25);
        cmbJenis.setBounds(150, 140, 150, 25);

        btnTambah.setBounds(20, 190, 120, 30);
        btnTotal.setBounds(160, 190, 140, 30);

        model = new DefaultTableModel();
        model.addColumn("Nama");
        model.addColumn("Jenis");
        model.addColumn("Harga");
        model.addColumn("Jumlah");
        model.addColumn("Diskon");
        model.addColumn("Total");

        table = new JTable(model);

        JScrollPane pane = new JScrollPane(table);
        pane.setBounds(20, 240, 640, 150);

        lblTotal.setBounds(20, 410, 300, 30);
        lblTotal.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 14));

        add(lblNama); add(txtNama);
        add(lblHarga); add(txtHarga);
        add(lblJumlah); add(txtJumlah);
        add(lblJenis); add(cmbJenis);
        add(btnTambah); add(btnTotal);
        add(pane); add(lblTotal);

        btnTambah.addActionListener(e -> tambahData());

        btnTotal.addActionListener(e -> cetakStruk());

        setVisible(true);
    }

    private void tambahData() {
        try {
            String nama = txtNama.getText();
            double harga = Double.parseDouble(txtHarga.getText());
            int jumlah = Integer.parseInt(txtJumlah.getText());
            String jenisDipilih = cmbJenis.getSelectedItem().toString();

            Barang itemBarang;

            if (jenisDipilih.equals("Makanan")) {
                itemBarang = new Makanan(nama, harga, jumlah);
            } else {
                itemBarang = new Minuman(nama, harga, jumlah);
            }

            double diskon = itemBarang.hitungDiskon();
            double total = itemBarang.totalHarga();

            grandTotal += total;

            model.addRow(new Object[]{
                itemBarang.getNamaBarang(),
                jenisDipilih,
                itemBarang.getHargaBarang(),
                itemBarang.getJumlahBarang(),
                diskon,
                total
            });

            lblTotal.setText("Total Bayar : Rp " + grandTotal);

            txtNama.setText("");
            txtHarga.setText("");
            txtJumlah.setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Harga dan Jumlah harus berupa angka!", "Error Input", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cetakStruk() {
        if (model.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Belum ada barang yang diinput!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        StringBuilder struk = new StringBuilder();
        struk.append("===== STRUK PEMBAYARAN =====\n\n");
        
        for (int i = 0; i < model.getRowCount(); i++) {
            struk.append(model.getValueAt(i, 0)).append(" (").append(model.getValueAt(i, 1)).append(")\n");
            struk.append("Harga: Rp").append(model.getValueAt(i, 2))
                 .append(" x ").append(model.getValueAt(i, 3)).append("\n");
            struk.append("Diskon: Rp").append(model.getValueAt(i, 4)).append("\n");
            struk.append("Subtotal: Rp").append(model.getValueAt(i, 5)).append("\n");
            struk.append("----------------------------\n");
        }
        
        struk.append("TOTAL BAYAR: Rp").append(grandTotal).append("\n");
        struk.append("============================\n");
        struk.append("Terima kasih telah berbelanja!");

        JOptionPane.showMessageDialog(this, struk.toString(), "Struk Pembayaran", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Aplikasikasir();
        });
    }
}