# Project-UTS-Sistem-Kalkulator-Estimasi-Lama-Backup-Baterai
Tugas pengganti UTS membuat program penghitung total daya peralatan listrik rumah tangga berdasarkan kapasitas daya
Nama : Evan Adrian
Nim : 2609076010

Latar Belakang

Baterai merupakan salah satu sumber energi listrik yang digunakan untuk menyuplai berbagai perangkat elektronik, terutama ketika sumber listrik utama tidak tersedia. Penggunaan baterai dapat ditemukan pada perangkat seperti lampu darurat, perangkat komunikasi, sistem keamanan, dan berbagai peralatan elektronik lainnya. Dalam penggunaannya, kapasitas baterai menjadi salah satu faktor penting yang menentukan berapa lama perangkat dapat beroperasi.

Permasalahan yang sering dihadapi pengguna adalah kurangnya informasi mengenai perkiraan lama baterai mampu menyuplai energi kepada perangkat elektronik. Durasi penggunaan baterai dipengaruhi oleh beberapa faktor, seperti tegangan, kapasitas baterai, daya perangkat yang digunakan, dan efisiensi sistem. Semakin besar daya yang dikonsumsi perangkat, semakin cepat energi baterai berkurang sehingga waktu operasionalnya menjadi lebih singkat.

Berdasarkan permasalahan tersebut, diperlukan suatu program yang dapat membantu pengguna memperkirakan lama waktu penggunaan baterai berdasarkan parameter kelistrikan yang dimasukkan. Oleh karena itu, dibuatlah Sistem Kalkulator Estimasi Lama Backup Baterai menggunakan bahasa pemrograman Java. Program ini dirancang untuk menghitung perkiraan durasi baterai dalam menyuplai perangkat elektronik dengan mempertimbangkan kapasitas baterai, tegangan, daya beban, dan efisiensi sistem. Dengan adanya program ini, pengguna dapat mengetahui estimasi waktu penggunaan baterai serta memahami hubungan antara kapasitas baterai dan konsumsi daya perangkat secara lebih mudah.

Studi Kasus

Seorang pengguna memiliki baterai dengan tegangan 12 volt dan kapasitas 12 Ah yang akan digunakan sebagai sumber energi cadangan untuk sebuah perangkat elektronik dengan daya 24 watt. Baterai tersebut direncanakan digunakan ketika terjadi pemadaman listrik agar perangkat tetap dapat beroperasi. Pengguna ingin mengetahui perkiraan berapa lama perangkat tersebut dapat menyala menggunakan baterai sebelum energi yang tersedia tidak lagi mencukupi.

Dalam perhitungan, sistem menggunakan efisiensi sebesar 85% untuk memperhitungkan adanya kehilangan energi selama proses pemanfaatan baterai. Berdasarkan data tersebut, program akan menghitung energi total baterai, energi efektif yang dapat digunakan, dan estimasi lama backup baterai dalam satuan jam.
Program dibuat menggunakan bahasa Java dengan menerima input berupa tegangan baterai, kapasitas baterai, daya perangkat, dan efisiensi sistem. Selanjutnya, program melakukan perhitungan secara otomatis dan menampilkan hasil estimasi lama backup baterai kepada pengguna. Program juga dapat digunakan untuk mencoba nilai daya perangkat yang berbeda sehingga pengguna dapat mengetahui pengaruh konsumsi daya terhadap lama penggunaan baterai.

Melalui studi kasus ini, diharapkan pengguna dapat memperkirakan durasi penggunaan baterai secara sederhana, memahami pemanfaatan energi listrik yang tersimpan pada baterai, serta memperoleh gambaran mengenai pemilihan kapasitas baterai yang sesuai dengan kebutuhan perangkat elektronik.

Algoritma 

1. Mulai.
2. Tampilkan menu utama yang berisi 7 pilihan, yaitu menghitung energi total baterai, menghitung energi efektif baterai, menghitung estimasi lama backup,             menghitung durasi backup, menghitung semua secara lengkap, informasi rumus dan keluar.
3. Masukkan pilihan menu.
4. Periksa apakah memilih menu 1. 
   ● Jika ya, lanjut ke langkah 5.
   ● Jika tidak, lanjut ke langkah 10.
5. Masukkan tegangan baterai dalam satuan V.
6. Masukkan kapasitas baterai dalam satuan Ah.
7. Periksa apakah tegangan dan kapasitas lebih dari 0.
   ● Jika ya, lanjut ke langkah 8.
   ● Jika tidak, tampilkan pesan kesalahan dan kembali ke langkah 5.
8. hitung energi total = tegangan × kapasitas.
9. Tampilkan hasil energi total dalam Wh, lalu kembali ke langkah 2.
10. Periksa apakah memilih menu 2. 
    ● Jika ya, lanjut ke langkah 11.
    ● Jika tidak, lanjut ke langkah 17.
11. Masukkan tegangan baterai dalam satuan V.
12. Masukkan kapasitas baterai dalam satuan Ah.
13. Masukkan efisiensi sistem dalam satuan %.
14. Periksa apakah tegangan dan kapasitas lebih dari 0 serta efisiensi lebih dari 0 dan maksimal 100.
    ● Jika ya, hitung energi total = tegangan × kapasitas dan lanjut ke langkah 15.
    ● Jika tidak, tampilkan pesan kesalahan dan kembali ke langkah 11.
15. Hitung efisiensi desimal = efisiensi / 100.
16. Hitung energi efektif = energi total × efisiensi desimal, tampilkan energi total dan energi efektif dalam Wh, lalu kembali ke langkah 2.
17. Periksa apakah memilih menu 3. 
    ● Jika ya, lanjut ke langkah 18.
    ● Jika tidak, lanjut ke langkah 27.
18. Masukkan tegangan baterai dalam satuan V.
19. Masukkan kapasitas baterai dalam satuan Ah.
20. Masukkan daya perangkat dalam satuan W.
21. Masukkan efisiensi sistem dalam satuan %.
22. Periksa apakah tegangan, kapasitas, dan daya lebih dari 0 serta efisiensi lebih dari 0 dan maksimal 100.
    ● Jika ya, hitung energi total = tegangan × kapasitas dan lanjut ke langkah 23.
    ● Jika tidak, tampilkan pesan kesalahan dan kembali ke langkah 18.
23. Hitung efisiensi desimal = efisiensi / 100.
24. Hitung energi efektif = energi total × efisiensi desimal.
25. Hitung lama backup = energi efektif / daya perangkat.
26. Tampilkan estimasi lama backup dalam jam, lalu kembali ke langkah 2.
27. Periksa apakah memilih menu 4. 
    ● Jika ya, lanjut ke langkah 28.
    ● Jika tidak, lanjut ke langkah .
28. Masukkan tegangan baterai dalam satuan V.
29. Masukkan kapasitas baterai dalam satuan Ah.
30. Masukkan daya perangkat dalam satuan W.
31. Masukkan efisiensi sistem dalam satuan %.
33. Periksa apakah seluruh input valid.
34. Jika input tidak valid, tampilkan pesan kesalahan dan kembali ke langkah 29.
35. Jika input valid, hitung energi total = tegangan × kapasitas.
36. Hitung efisiensi desimal = efisiensi / 100.
37. Hitung energi efektif = energi total × efisiensi desimal.
38. Hitung lama backup = energi efektif / daya perangkat.
39. Ambil bilangan bulat jam dari hasil lama backup.
40. Hitung menit dari sisa desimal jam × 60, kemudian bulatkan.
41. Jika menit sama dengan 60, tambahkan jam sebanyak 1 dan ubah menit menjadi 0.
42. Tampilkan durasi backup dalam jam dan menit, lalu kembali ke langkah 2.

Jika memilih menu 5 (Menghitung Semua Secara Lengkap):

43. Masukkan tegangan baterai (V).
44. Masukkan kapasitas baterai (Ah).
45. Masukkan daya perangkat (W).
46. Masukkan efisiensi sistem (%).
47. Periksa apakah seluruh input valid.
48. Jika input tidak valid, tampilkan pesan kesalahan dan kembali ke langkah 43.
49. Jika input valid, hitung energi total = tegangan × kapasitas.
50. Hitung efisiensi desimal = efisiensi / 100.
51. Hitung energi efektif = energi total × efisiensi desimal.
52. Hitung lama backup = energi efektif / daya perangkat.
53. Konversikan lama backup menjadi jam dan menit.
54. Jika menit sama dengan 60, tambahkan jam sebanyak 1 dan ubah menit menjadi 0.
55. Tampilkan seluruh data input dan hasil perhitungan, meliputi energi total, energi efektif, estimasi backup, serta durasi jam dan menit, lalu kembali ke langkah 2.

Jika memilih menu 6 (Informasi Rumus):

56. Tampilkan rumus energi total baterai.
57. Tampilkan rumus efisiensi desimal.
58. Tampilkan rumus energi efektif baterai.
59. Tampilkan rumus estimasi lama backup.
60. Tampilkan rumus konversi jam dan menit beserta penjelasannya, lalu kembali ke langkah 2.

Jika memilih menu 7 (Keluar):

61. Tampilkan pesan terima kasih.
62. Selesai.

Jika pilihan menu tidak sesuai:

63. Tampilkan pesan pilihan tidak valid, lalu kembali ke langkah 2.
