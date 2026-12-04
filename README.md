# Kamus Mini (Inggris → Indonesia)

Aplikasi GUI desktop interaktif berbasis Java Swing yang menggunakan `java.util.HashMap` untuk menerjemahkan kosakata bahasa Inggris ke bahasa Indonesia.

## Anggota Kelompok
- Nama : Muh. Farrell Fawwaz Annaufal  — NIM : (202510370110283)
- Nama : Surya Habib Isa Azali — NIM (202510370110304)

## Penjelasan Fitur
1. **Antarmuka GUI Interaktif (Java Swing)**: Menyediakan jendela aplikasi dengan kolom input **Kata**, kolom hasil **Terjemahan** (bersifat *read-only*/*non-editable*), serta tombol **Terjemahkan** (mendukung klik tombol maupun tekan *Enter* dari kolom input).
2. **Penyimpanan Kosakata dengan `HashMap`**: Menyimpan minimal 100 pasangan kosakata Inggris → Indonesia di dalam `java.util.HashMap<String, String>` sehingga pencarian terjemahan berlangsung cepat.
3. **Normalisasi Input Kata**: Input dari pengguna dibersihkan dari spasi berlebih di awal/akhir dan diubah ke huruf kecil (`trim().toLowerCase()`) agar pencarian tetap akurat meskipun menggunakan variasi huruf kapital.
4. **Penanganan Exception (`Kata tidak ada di kamus`)**: Ketika kata tidak ditemukan di dalam `HashMap` (`get(k)` bernilai `null`) atau input kosong, sistem memicu *exception* dan menampilkan dialog peringatan **`Kata tidak ada di kamus`**.

## Screenshot Program

### 1. Tampilan Utama
![Tampilan Utama](screenshots/tampilan-utama.png)

### 2. Hasil Terjemahan Ditemukan
![Hasil Terjemahan](screenshots/hasil-terjemah.png)

### 3. Penanganan Kata Tidak Ditemukan
![Kata Tidak Ada di Kamus](screenshots/kata-tidak-ada.png)

## Cara Menjalankan
1. Buka proyek di IntelliJ IDEA atau kompilasi file `KamusMini.java`.
2. Jalankan kelas `KamusMini` (`main` method).
3. Masukkan kata bahasa Inggris pada kolom **Kata**, lalu klik **Terjemahkan** atau tekan **Enter**.
