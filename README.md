# 2609076008_Akhmad-Tegar-Al-Asqalany_ProjectUTS_Penjadwalan-Piket-Kelas-Berdasarkan-Beban-Tugas
Penjadwalan Piket Kelas Berdasarkan Beban Tugas

- Latar Belakang

Kebersihan dan kenyamanan ruang kelas merupakan salah satu faktor penting yang dapat mendukung kelancaran proses belajar mengajar. Untuk menjaga kebersihan tersebut, diperlukan adanya kegiatan piket kelas yang dilakukan secara rutin dan bergiliran oleh seluruh mahasiswa. Namun, pembagian jadwal piket secara manual sering kali kurang memperhatikan kesibukan dan beban tugas akademik masing-masing mahasiswa. Hal ini dapat menyebabkan pembagian tanggung jawab yang kurang seimbang sehingga beberapa mahasiswa merasa memiliki beban kegiatan yang lebih banyak dibandingkan mahasiswa lainnya.
Seiring dengan perkembangan teknologi, penggunaan program komputer dapat menjadi salah satu solusi untuk membantu mengatasi permasalahan tersebut. Bahasa pemrograman Java dapat dimanfaatkan untuk membuat sistem penjadwalan piket yang mampu mengolah data mahasiswa dan menentukan pembagian jadwal secara otomatis. Dengan menerapkan konsep algoritma dan pemrograman, proses penyusunan jadwal dapat dilakukan secara lebih terstruktur, sistematis, dan efisien. Oleh karena itu, dibuatlah program penjadwalan piket kelas berdasarkan beban tugas untuk membantu menciptakan pembagian tanggung jawab yang lebih merata.

- Studi Kasus

Studi kasus pada proyek ini adalah proses pembagian jadwal piket kelas yang melibatkan sejumlah mahasiswa dengan tingkat beban tugas akademik yang berbeda-beda. Sebagai contoh, terdapat lima mahasiswa dalam satu kelas, yaitu Andi, Budi, Citra, Dewi, dan Eka. Masing-masing mahasiswa memiliki beban tugas yang berbeda sehingga diperlukan sistem yang dapat menentukan urutan mahasiswa yang mendapatkan jadwal piket berdasarkan tingkat kesibukannya.
Program ini bekerja dengan cara memasukkan nama mahasiswa dan nilai beban tugas masing-masing ke dalam sistem. Selanjutnya, program akan mengolah data tersebut menggunakan rumus prioritas, yaitu nilai beban tugas ditambah sepuluh kali jumlah piket yang telah diperoleh sebelumnya. Mahasiswa dengan nilai prioritas paling rendah akan dipilih terlebih dahulu untuk mendapatkan jadwal piket. Dalam setiap hari, program akan memilih dua mahasiswa untuk bertugas dan memperbarui jumlah piket masing-masing setelah jadwal ditentukan.
Melalui studi kasus ini, program diharapkan mampu menghasilkan jadwal piket secara otomatis dengan mempertimbangkan beban tugas dan jumlah piket yang telah diperoleh setiap mahasiswa sehingga pembagian tugas menjadi lebih teratur dan merata.

- Algoritma Program

Algoritma program penjadwalan piket kelas berdasarkan beban tugas adalah sebagai berikut:
1. Mulai program.
2. Deklarasikan variabel untuk menyimpan nama mahasiswa, beban tugas, jumlah piket, dan jadwal piket.
3. Tampilkan menu utama program yang terdiri dari:
   - Input data mahasiswa.
   - Membuat jadwal piket otomatis.
   - Menampilkan jadwal piket.
   - Keluar dari program.
4. Masukkan pilihan menu yang diinginkan pengguna.
5. Jika pengguna memilih menu input data mahasiswa:
   - Masukkan jumlah mahasiswa.
   - Masukkan nama setiap mahasiswa.
   - Masukkan nilai beban tugas setiap mahasiswa.
   - Simpan seluruh data mahasiswa.
6. Jika pengguna memilih menu membuat jadwal piket:
   - Masukkan jumlah hari penjadwalan.
   - Tentukan dua mahasiswa untuk setiap hari piket.
   - Hitung nilai prioritas berdasarkan beban tugas dan jumlah piket sebelumnya.
   - Pilih dua mahasiswa dengan nilai prioritas paling rendah.
   - Masukkan nama mahasiswa terpilih ke dalam jadwal piket.
   - Tambahkan jumlah piket masing-masing mahasiswa.
   - Ulangi proses hingga seluruh jadwal selesai dibuat.
7. Jika pengguna memilih menu menampilkan jadwal:
   - Tampilkan jadwal piket setiap hari.
   - Tampilkan nama mahasiswa yang bertugas.
   - Tampilkan jumlah piket setiap mahasiswa.
8. Jika pengguna memilih menu keluar, tampilkan pesan bahwa program telah selesai.
9. Jika pilihan menu tidak sesuai, tampilkan pesan kesalahan.
10. Kembali ke menu utama apabila pengguna belum memilih keluar.
11. Selesai.

<img width="940" height="1504" alt="image" src="https://github.com/user-attachments/assets/712d2ac4-ed16-4ef4-9572-80e3380b9e6f" />
