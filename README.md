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
    ● Jika tidak, lanjut ke langkah 18.
11. Masukkan tegangan baterai dalam satuan V.
12. Masukkan kapasitas baterai dalam satuan Ah.
13. Masukkan efisiensi sistem dalam satuan %.
14. Periksa apakah tegangan dan kapasitas lebih dari 0 serta efisiensi lebih dari 0 dan maksimal 100.
    ● Jika ya, hitung energi total = tegangan × kapasitas dan lanjut ke langkah 15.
    ● Jika tidak, tampilkan pesan kesalahan dan kembali ke langkah 11.
15. Hitung efisiensi desimal = efisiensi / 100.
16. Hitung energi efektif = energi total × efisiensi desimal.
17. Tampilkan energi total dan energi efektif dalam Wh, lalu kembali ke langkah 2.
18. Periksa apakah memilih menu 3. 
    ● Jika ya, lanjut ke langkah 19.
    ● Jika tidak, lanjut ke langkah 28.
19. Masukkan tegangan baterai dalam satuan V.
20. Masukkan kapasitas baterai dalam satuan Ah.
21. Masukkan daya perangkat dalam satuan W.
22. Masukkan efisiensi sistem dalam satuan %.
23. Periksa apakah tegangan, kapasitas, daya, dan efisiensi lebih dari 0 dan maksimal 100.
    ● Jika ya, hitung energi total = tegangan × kapasitas dan lanjut ke langkah 24.
    ● Jika tidak, tampilkan pesan kesalahan dan kembali ke langkah 19.
24. Hitung efisiensi desimal = efisiensi / 100.
25. Hitung energi efektif = energi total × efisiensi desimal.
26. Hitung lama backup = energi efektif / daya perangkat.
27. Tampilkan estimasi lama backup dalam jam, lalu kembali ke langkah 2.
28. Periksa apakah memilih menu 4. 
    ● Jika ya, lanjut ke langkah 29.
    ● Jika tidak, lanjut ke langkah 41.
29. Masukkan tegangan baterai dalam satuan V.
30. Masukkan kapasitas baterai dalam satuan Ah.
31. Masukkan daya perangkat dalam satuan W.
32. Masukkan efisiensi sistem dalam satuan %.
33. Periksa apakah seluruh input valid.
    ● Jika ya, hitung energi total = tegangan × kapasitas dan lanjut ke langkah 34.
    ● Jika tidak, tampilkan pesan kesalahan dan kembali ke langkah 29.
34. Hitung efisiensi desimal = efisiensi / 100.
35. Hitung energi efektif = energi total × efisiensi desimal.
36. Hitung lama backup = energi efektif / daya perangkat.
37. Ambil bilangan bulat jam dari hasil lama backup.
38. Hitung menit dari sisa desimal jam × 60, kemudian bulatkan.
39. Periksa apakah menitnya sebesar 60 menit.
    ● Jika ya, tambahkan jam sebanyak 1 dan ubah menit menjadi 0 lalu lanjut ke langkah 40.
    ● Jika tidak, lanjut ke langkah 40.
40. Tampilkan durasi backup dalam jam dan menit, lalu kembali ke langkah 2.
41. Periksa apakah memilih menu 5. 
    ● Jika ya, lanjut ke langkah 42.
    ● Jika tidak, lanjut ke langkah 53.
42. Masukkan tegangan baterai dengan satuan V.
43. Masukkan kapasitas baterai dengan satuan Ah.
44. Masukkan daya perangkat dengan satuan W.
45. Masukkan efisiensi sistem dengan satuan %.
46. Periksa apakah seluruh input valid.
    ● Jika ya, hitung energi total = tegangan × kapasitas dan lanjut ke langkah 47.
    ● Jika tidak, tampilkan pesan kesalahan dan kembali ke langkah 42.
47. Hitung efisiensi desimal = efisiensi / 100.
48. Hitung energi efektif = energi total × efisiensi desimal.
49. Hitung lama backup = energi efektif / daya perangkat.
50. Konversikan lama backup menjadi jam dan menit.
51. Periksa apakah menitnya sebesar 60.
    ● Jika ya, tambahkan jam sebanyak 1 dan ubah menit menjadi 0 lalu lanjut ke langkah 52.
    ● Jika tidak, lanjut ke langkah 52.
52. Tampilkan seluruh data input dan hasil perhitungan, meliputi energi total, energi efektif, estimasi backup, serta durasi jam dan menit, lalu kembali ke langkah 2.
53. Periksa apakah memilih menu 6. 
    ● Jika ya, lanjut ke langkah 54.
    ● Jika tidak, lanjut ke langkah 59.
54. Tampilkan rumus energi total baterai.
55. Tampilkan rumus efisiensi desimal.
56. Tampilkan rumus energi efektif baterai.
57. Tampilkan rumus estimasi lama backup.
58. Tampilkan rumus konversi jam dan menit beserta penjelasannya, lalu kembali ke langkah 2.
59. Periksa apakah memilih menu 7. 
    ● Jika ya, lanjut ke langkah 61.
    ● Jika tidak, lanjut ke langkah 60.
60. Tampilkan pesan pilihan tidak valid, lalu kembali ke langkah 2.
61. Tampilkan pesan terima kasih.
62. Selesai.

<img width="940" height="1329" alt="image" src="https://github.com/user-attachments/assets/d4c3916b-2a82-4d66-be13-fd85be24a29c" />



