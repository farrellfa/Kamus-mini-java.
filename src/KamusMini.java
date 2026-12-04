import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.HashMap;

public class KamusMini extends JFrame {

    private final HashMap<String, String> kamus = new HashMap<>();
    private final JTextField txtKata = new JTextField(18);
    private final JTextField txtTerjemahan = new JTextField(18);
    private final JButton btnTerjemahkan = new JButton("Terjemahkan");

    // Custom exception untuk menandai kata yang tidak ditemukan di kamus
    public static class KataTidakDitemukanException extends Exception {
        public KataTidakDitemukanException(String pesan) {
            super(pesan);
        }
    }

    public KamusMini() {
        inisialisasiKamus();
        inisialisasiGUI();
    }

    private void inisialisasiKamus() {
        // Minimal 100 kosakata terjemahan (Inggris -> Indonesia)
        kamus.put("apple", "apel");
        kamus.put("book", "buku");
        kamus.put("car", "mobil");
        kamus.put("dog", "anjing");
        kamus.put("cat", "kucing");
        kamus.put("house", "rumah");
        kamus.put("water", "air");
        kamus.put("fire", "api");
        kamus.put("earth", "bumi");
        kamus.put("wind", "angin");
        kamus.put("sun", "matahari");
        kamus.put("moon", "bulan");
        kamus.put("star", "bintang");
        kamus.put("sky", "langit");
        kamus.put("tree", "pohon");
        kamus.put("flower", "bunga");
        kamus.put("river", "sungai");
        kamus.put("mountain", "gunung");
        kamus.put("sea", "laut");
        kamus.put("ocean", "samudra");
        kamus.put("rain", "hujan");
        kamus.put("cloud", "awan");
        kamus.put("bird", "burung");
        kamus.put("fish", "ikan");
        kamus.put("horse", "kuda");
        kamus.put("cow", "sapi");
        kamus.put("goat", "kambing");
        kamus.put("chicken", "ayam");
        kamus.put("food", "makanan");
        kamus.put("drink", "minuman");
        kamus.put("rice", "nasi / beras");
        kamus.put("bread", "roti");
        kamus.put("milk", "susu");
        kamus.put("egg", "telur");
        kamus.put("meat", "daging");
        kamus.put("fruit", "buah");
        kamus.put("vegetable", "sayuran");
        kamus.put("sugar", "gula");
        kamus.put("salt", "garam");
        kamus.put("coffee", "kopi");
        kamus.put("tea", "teh");
        kamus.put("school", "sekolah");
        kamus.put("university", "universitas");
        kamus.put("student", "mahasiswa / siswa");
        kamus.put("teacher", "guru / dosen");
        kamus.put("class", "kelas");
        kamus.put("lesson", "pelajaran");
        kamus.put("pen", "pulpen");
        kamus.put("pencil", "pensil");
        kamus.put("paper", "kertas");
        kamus.put("table", "meja");
        kamus.put("chair", "kursi");
        kamus.put("door", "pintu");
        kamus.put("window", "jendela");
        kamus.put("room", "ruangan / kamar");
        kamus.put("floor", "lantai");
        kamus.put("wall", "dinding");
        kamus.put("roof", "atap");
        kamus.put("city", "kota");
        kamus.put("village", "desa");
        kamus.put("country", "negara");
        kamus.put("world", "dunia");
        kamus.put("road", "jalan");
        kamus.put("bridge", "jembatan");
        kamus.put("market", "pasar");
        kamus.put("shop", "toko");
        kamus.put("hospital", "rumah sakit");
        kamus.put("bank", "bank");
        kamus.put("computer", "komputer");
        kamus.put("keyboard", "papan ketik");
        kamus.put("mouse", "tetikus");
        kamus.put("screen", "layar");
        kamus.put("phone", "telepon / ponsel");
        kamus.put("internet", "internet");
        kamus.put("code", "kode");
        kamus.put("program", "program");
        kamus.put("data", "data");
        kamus.put("file", "berkas / file");
        kamus.put("folder", "folder");
        kamus.put("time", "waktu");
        kamus.put("day", "hari");
        kamus.put("night", "malam");
        kamus.put("morning", "pagi");
        kamus.put("afternoon", "siang / sore");
        kamus.put("evening", "petang / malam");
        kamus.put("week", "minggu");
        kamus.put("month", "bulan");
        kamus.put("year", "tahun");
        kamus.put("today", "hari ini");
        kamus.put("tomorrow", "besok");
        kamus.put("yesterday", "kemarin");
        kamus.put("happy", "bahagia / senang");
        kamus.put("sad", "sedih");
        kamus.put("angry", "marah");
        kamus.put("afraid", "takut");
        kamus.put("love", "cinta / suka");
        kamus.put("hate", "benci");
        kamus.put("friend", "teman");
        kamus.put("family", "keluarga");
        kamus.put("mother", "ibu");
        kamus.put("father", "ayah");
        kamus.put("brother", "saudara laki-laki");
        kamus.put("sister", "saudara perempuan");
        kamus.put("child", "anak");
        kamus.put("man", "pria / laki-laki");
        kamus.put("woman", "wanita / perempuan");
        kamus.put("people", "orang-orang / masyarakat");
        kamus.put("work", "bekerja / pekerjaan");
        kamus.put("job", "pekerjaan");
        kamus.put("money", "uang");
        kamus.put("price", "harga");
        kamus.put("buy", "membeli");
        kamus.put("sell", "menjual");
        kamus.put("read", "membaca");
        kamus.put("write", "menulis");
        kamus.put("speak", "berbicara");
        kamus.put("listen", "mendengarkan");
        kamus.put("walk", "berjalan");
        kamus.put("run", "berlari");
        kamus.put("sleep", "tidur");
        kamus.put("wake", "bangun");
        kamus.put("open", "membuka");
        kamus.put("close", "menutup");
        kamus.put("start", "memulai");
        kamus.put("finish", "menyelesaikan");
        kamus.put("big", "besar");
        kamus.put("small", "kecil");
        kamus.put("fast", "cepat");
        kamus.put("slow", "lambat");
        kamus.put("hot", "panas");
        kamus.put("cold", "dingin");
        kamus.put("new", "baru");
        kamus.put("old", "lama / tua");
        kamus.put("good", "bagus / baik");
        kamus.put("bad", "buruk / jelek");
        kamus.put("easy", "mudah");
        kamus.put("hard", "sulit / keras");
    }

    private void inisialisasiGUI() {
        setTitle("Kamus Mini");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(380, 420);
        setLocationRelativeTo(null);
        setResizable(false);

        Color warnaLatar = new Color(184, 196, 212);
        Color warnaTombol = new Color(118, 118, 118);

        JPanel panelUtama = new JPanel(new BorderLayout());
        panelUtama.setBackground(warnaLatar);
        panelUtama.setBorder(new EmptyBorder(24, 24, 16, 24));

        // Judul
        JLabel lblJudul = new JLabel("Kamus Mini", SwingConstants.CENTER);
        lblJudul.setFont(new Font("SansSerif", Font.PLAIN, 22));
        lblJudul.setForeground(Color.BLACK);
        lblJudul.setBorder(new EmptyBorder(0, 0, 28, 0));
        panelUtama.add(lblJudul, BorderLayout.NORTH);

        // Panel Form Input & Output
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBackground(warnaLatar);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 6, 8, 6);
        gbc.anchor = GridBagConstraints.WEST;

        // Baris 1: Kata
        JLabel lblKata = new JLabel("Kata");
        lblKata.setFont(new Font("SansSerif", Font.PLAIN, 15));
        lblKata.setForeground(Color.BLACK);
        gbc.gridx = 0;
        gbc.gridy = 0;
        panelForm.add(lblKata, gbc);

        txtKata.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtKata.setPreferredSize(new Dimension(175, 32));
        txtKata.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
        gbc.gridx = 1;
        gbc.gridy = 0;
        panelForm.add(txtKata, gbc);

        // Baris 2: Terjemahan
        JLabel lblTerjemahan = new JLabel("Terjemahan");
        lblTerjemahan.setFont(new Font("SansSerif", Font.PLAIN, 15));
        lblTerjemahan.setForeground(Color.BLACK);
        gbc.gridx = 0;
        gbc.gridy = 1;
        panelForm.add(lblTerjemahan, gbc);

        txtTerjemahan.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtTerjemahan.setPreferredSize(new Dimension(175, 32));
        txtTerjemahan.setEditable(false);
        txtTerjemahan.setBackground(warnaLatar);
        txtTerjemahan.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
        gbc.gridx = 1;
        gbc.gridy = 1;
        panelForm.add(txtTerjemahan, gbc);

        // Baris 3: Tombol Terjemahkan
        btnTerjemahkan.setFont(new Font("SansSerif", Font.PLAIN, 12));
        btnTerjemahkan.setBackground(warnaTombol);
        btnTerjemahkan.setForeground(Color.BLACK);
        btnTerjemahkan.setFocusPainted(false);
        btnTerjemahkan.setPreferredSize(new Dimension(100, 32));
        btnTerjemahkan.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 1));
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(16, 6, 8, 6);
        panelForm.add(btnTerjemahkan, gbc);

        panelUtama.add(panelForm, BorderLayout.CENTER);

        // Footer
        JLabel lblFooter = new JLabel("Copyright by Kelompok Kamus Mini", SwingConstants.CENTER);
        lblFooter.setFont(new Font("SansSerif", Font.PLAIN, 11));
        lblFooter.setForeground(Color.BLACK);
        lblFooter.setBorder(new EmptyBorder(16, 0, 0, 0));
        panelUtama.add(lblFooter, BorderLayout.SOUTH);

        setContentPane(panelUtama);

        // Event listener tombol dan Enter
        btnTerjemahkan.addActionListener(this::prosesTerjemahan);
        txtKata.addActionListener(this::prosesTerjemahan);
    }

    private String cariTerjemahan(String kataInput) throws KataTidakDitemukanException {
        String key = kataInput == null ? "" : kataInput.trim().toLowerCase();
        String hasil = kamus.get(key);
        if (hasil == null) {
            throw new KataTidakDitemukanException("Kata tidak ada di kamus");
        }
        return hasil;
    }

    private void prosesTerjemahan(ActionEvent e) {
        String input = txtKata.getText();
        if (input == null || input.trim().isEmpty()) {
            txtTerjemahan.setText("");
            JOptionPane.showMessageDialog(
                    this,
                    "Kata tidak ada di kamus",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        try {
            String arti = cariTerjemahan(input);
            txtTerjemahan.setText(arti);
        } catch (KataTidakDitemukanException ex) {
            txtTerjemahan.setText("");
            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KamusMini().setVisible(true));
    }
}