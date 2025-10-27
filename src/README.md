# 🚕 Java To-Do List App — Modul 2 Refactoring (TaxiTicket Version)

## 📌 Deskripsi
Program ini merupakan hasil refactoring dari tugas Modul 2 dengan tema **Aplikasi To-Do List (Catatan Harian)**.  
Untuk Tugas 2 ini, konsep OOP diterapkan melalui abstraksi, interface, dan JavaDoc documentation.

## 🧠 Konsep yang Diterapkan
1. **Extract Superclass** – Membuat kelas abstrak `Ticket`.
2. **Extract Interface** – Menambahkan interface `Operational`.
3. **Introduce Parameter Object** – Menggunakan kelas `TicketInfo`.
4. **Extract Method** – Memisahkan perhitungan harga ke `calculateFinalPrice()`.
5. **Move Method** – Memindahkan logika ke kelas utama `MainApp`.

## 📄 Struktur Kelas
- `Ticket` → Superclass abstrak yang menyimpan informasi dasar tiket.
- `Operational` → Interface yang mendefinisikan operasi seperti `checkStatus`, `displayRoute`.
- `TicketInfo` → Kelas untuk menyimpan data tiket (parameter object).
- `TaxiTicket` → Kelas konkret yang memperluas `Ticket` dan mengimplementasikan `Operational`.
- `MainApp` → Kelas utama untuk menjalankan program.

## 📚 Dokumentasi JavaDoc
Untuk menghasilkan dokumentasi JavaDoc:
```bash
javadoc -d doc *.java
