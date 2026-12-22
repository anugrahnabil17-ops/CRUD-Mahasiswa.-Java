
package view;

import dao.MahasiswaDAO;
import model.Mahasiswa;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.List;

public class MahasiswaGUI extends JFrame {

    private JTextField txtNim, txtNama, txtJurusan, txtSemester;
    private JTable table;
    private DefaultTableModel tableModel;
    private JLabel statusLabel;

    private JButton btnSimpan, btnTampilkan, btnUpdate, btnHapus;

    private final MahasiswaDAO dao = new MahasiswaDAO();

    private final Color BIRU = new Color(41, 98, 255);
    private final Color HIJAU = new Color(46, 125, 50);
    private final Color ORANYE = new Color(239, 108, 0);
    private final Color MERAH = new Color(211, 47, 47);
    private final Color BACKGROUND = new Color(245, 247, 250);

    public MahasiswaGUI() {

        setTitle("Manajemen Data Mahasiswa");
        setSize(900, 650);
        setMinimumSize(new Dimension(750, 550));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(BACKGROUND);
        setLayout(new BorderLayout(0, 0));

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BIRU);
        header.setBorder(BorderFactory.createEmptyBorder(
            20, 25, 20, 25
        ));

        JLabel judul = new JLabel("Manajemen Data Mahasiswa");
        judul.setFont(new Font("SansSerif", Font.BOLD, 23));
        judul.setForeground(Color.WHITE);

        JLabel subjudul = new JLabel(
            "Kelola data mahasiswa dengan mudah"
        );
        subjudul.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subjudul.setForeground(new Color(225, 235, 255));

        JPanel teksHeader = new JPanel(new GridLayout(2, 1, 0, 5));
        teksHeader.setOpaque(false);
        teksHeader.add(judul);
        teksHeader.add(subjudul);

        header.add(teksHeader, BorderLayout.WEST);

        // FORM INPUT
        JPanel form = new JPanel(new GridLayout(4, 2, 15, 12));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createEmptyBorder(
            20, 20, 20, 20
        ));

        txtNim = new JTextField();
        txtNama = new JTextField();
        txtJurusan = new JTextField();
        txtSemester = new JTextField();

        tambahField(form, "NIM", txtNim);
        tambahField(form, "Nama Mahasiswa", txtNama);
        tambahField(form, "Jurusan", txtJurusan);
        tambahField(form, "Semester (Angka)", txtSemester);

        // TOMBOL CRUD
        btnSimpan = buatTombol("Simpan", HIJAU);
        btnTampilkan = buatTombol("Tampilkan", BIRU);
        btnUpdate = buatTombol("Update", ORANYE);
        btnHapus = buatTombol("Hapus", MERAH);

        JPanel buttons = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 10, 10)
        );
        buttons.setBackground(Color.WHITE);

        buttons.add(btnSimpan);
        buttons.add(btnTampilkan);
        buttons.add(btnUpdate);
        buttons.add(btnHapus);

        JPanel panelAtas = new JPanel(new BorderLayout(0, 10));
        panelAtas.setBackground(BACKGROUND);
        panelAtas.add(form, BorderLayout.CENTER);
        panelAtas.add(buttons, BorderLayout.SOUTH);

        // TABEL DATA
        tableModel = new DefaultTableModel(
            new String[]{"ID", "NIM", "Nama", "Jurusan", "Semester"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.setRowHeight(32);
        table.setSelectionBackground(new Color(220, 232, 255));
        table.setSelectionForeground(Color.BLACK);
        table.setShowVerticalLines(false);
        table.setGridColor(new Color(235, 238, 242));

        table.getTableHeader().setFont(
            new Font("SansSerif", Font.BOLD, 13)
        );
        table.getTableHeader().setBackground(
            new Color(230, 237, 250)
        );
        table.getTableHeader().setForeground(
            new Color(40, 55, 80)
        );
        table.getTableHeader().setPreferredSize(
            new Dimension(0, 38)
        );

        DefaultTableCellRenderer renderer =
            new DefaultTableCellRenderer() {

                @Override
                public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean selected,
                    boolean focused, int row, int column
                ) {

                    Component c = super.getTableCellRendererComponent(
                        table, value, selected, focused, row, column
                    );

                    if (!selected) {
                        c.setBackground(
                            row % 2 == 0 ? Color.WHITE :
                            new Color(248, 250, 253)
                        );
                    }

                    setBorder(BorderFactory.createEmptyBorder(
                        0, 10, 0, 10
                    ));

                    return c;
                }
            };

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel()
                 .getColumn(i)
                 .setCellRenderer(renderer);
        }

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());

        JPanel panelTabel = new JPanel(new BorderLayout());
        panelTabel.setBackground(Color.WHITE);
        panelTabel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(225, 230, 238)
                ),
                BorderFactory.createEmptyBorder(
                    15, 15, 15, 15
                )
            )
        );

        JLabel judulTabel = new JLabel("Daftar Mahasiswa");
        judulTabel.setFont(
            new Font("SansSerif", Font.BOLD, 16)
        );
        judulTabel.setBorder(
            BorderFactory.createEmptyBorder(0, 0, 12, 0)
        );

        panelTabel.add(judulTabel, BorderLayout.NORTH);
        panelTabel.add(scroll, BorderLayout.CENTER);

        // STATUS
        statusLabel = new JLabel(
            "Siap. Silakan kelola data mahasiswa."
        );
        statusLabel.setFont(
            new Font("SansSerif", Font.PLAIN, 12)
        );
        statusLabel.setForeground(new Color(90, 100, 115));
        statusLabel.setBorder(
            BorderFactory.createEmptyBorder(12, 20, 12, 20)
        );
        statusLabel.setOpaque(true);
        statusLabel.setBackground(Color.WHITE);

        // LAYOUT UTAMA
        JPanel content = new JPanel(new BorderLayout(0, 15));
        content.setBackground(BACKGROUND);
        content.setBorder(BorderFactory.createEmptyBorder(
            15, 20, 15, 20
        ));

        content.add(panelAtas, BorderLayout.NORTH);
        content.add(panelTabel, BorderLayout.CENTER);

        add(header, BorderLayout.NORTH);
        add(content, BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);

        // EVENT TOMBOL
        btnSimpan.addActionListener(e -> simpanData());
        btnTampilkan.addActionListener(e -> tampilkanData());
        btnUpdate.addActionListener(e -> updateData());
        btnHapus.addActionListener(e -> hapusData());

        // PILIH DATA DARI TABEL
        table.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && table.getSelectedRow() >= 0) {

                int row = table.getSelectedRow();

                txtNim.setText(
                    tableModel.getValueAt(row, 1).toString()
                );

                txtNama.setText(
                    tableModel.getValueAt(row, 2).toString()
                );

                txtJurusan.setText(
                    tableModel.getValueAt(row, 3).toString()
                );

                txtSemester.setText(
                    tableModel.getValueAt(row, 4).toString()
                );
            }
        });
    }

    // MEMBUAT FIELD
    private void tambahField(
        JPanel panel, String nama, JTextField field
    ) {

        JLabel label = new JLabel(nama);
        label.setFont(new Font("SansSerif", Font.BOLD, 13));

        field.setFont(new Font("SansSerif", Font.PLAIN, 13));
        field.setPreferredSize(new Dimension(200, 35));

        field.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(215, 222, 232)
                ),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
            )
        );

        panel.add(label);
        panel.add(field);
    }

    // MEMBUAT TOMBOL
    private JButton buatTombol(String teks, Color warna) {

        JButton button = new JButton(teks);

        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(warna);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(
            10, 20, 10, 20
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);

        return button;
    }

    // MENGAKTIFKAN TOMBOL
    private void aktifkanTombol(boolean aktif) {
        btnSimpan.setEnabled(aktif);
        btnTampilkan.setEnabled(aktif);
        btnUpdate.setEnabled(aktif);
        btnHapus.setEnabled(aktif);
    }

    // PROSES DATABASE DENGAN THREAD
    private void prosesDatabase(
        String pesan, Runnable pekerjaan
    ) {

        aktifkanTombol(false);
        statusLabel.setText(pesan);

        new Thread(() -> {

            try {
                pekerjaan.run();

                SwingUtilities.invokeLater(() -> {
                    statusLabel.setText(
                        "Berhasil. Data telah diperbarui."
                    );
                    aktifkanTombol(true);
                });

            } catch (Exception ex) {

                SwingUtilities.invokeLater(() -> {

                    Throwable penyebab = ex;

                    while (penyebab.getCause() != null) {
                        penyebab = penyebab.getCause();
                    }

                    statusLabel.setText(
                        "Gagal: " + penyebab.getMessage()
                    );

                    aktifkanTombol(true);
                });
            }

        }).start();
    }

    // MENGAMBIL INPUT
    private Mahasiswa ambilInput() {

        return new Mahasiswa(
            0,
            txtNim.getText(),
            txtNama.getText(),
            txtJurusan.getText(),
            Integer.parseInt(txtSemester.getText())
        );
    }

    // CREATE
    private void simpanData() {

        try {
            Mahasiswa m = ambilInput();

            prosesDatabase("Menyimpan data...", () -> {

                try {
                    dao.insert(m);
                    muatUlangData();

                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            });

        } catch (NumberFormatException e) {
            statusLabel.setText(
                "Semester harus diisi dengan angka."
            );
        }
    }

    // READ
    private void tampilkanData() {

        prosesDatabase("Memuat data mahasiswa...", () -> {

            try {
                muatUlangData();

            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
    }

    // UPDATE
    private void updateData() {

        try {
            Mahasiswa m = ambilInput();

            prosesDatabase("Memperbarui data...", () -> {

                try {
                    dao.update(m);
                    muatUlangData();

                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            });

        } catch (NumberFormatException e) {
            statusLabel.setText(
                "Semester harus diisi dengan angka."
            );
        }
    }

    // DELETE
    private void hapusData() {

        String nim = txtNim.getText();

        if (nim.isEmpty()) {
            statusLabel.setText(
                "Masukkan NIM yang akan dihapus."
            );
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
            this,
            "Apakah kamu yakin ingin menghapus data NIM " + nim + "?",
            "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }

        prosesDatabase("Menghapus data...", () -> {

            try {
                dao.delete(nim);
                muatUlangData();

            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
    }

    // MEMUAT ULANG TABEL
    private void muatUlangData() throws Exception {

        List<Mahasiswa> data = dao.getAll();

        SwingUtilities.invokeAndWait(() -> {

            tableModel.setRowCount(0);

            for (Mahasiswa m : data) {

                tableModel.addRow(new Object[]{
                    m.getId(),
                    m.getNim(),
                    m.getNama(),
                    m.getJurusan(),
                    m.getSemester()
                });
            }
        });
    }
}
