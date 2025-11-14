# Liskov Substitution Principle Practice (LSP)
Nama : Adrian Valentino  
NIM : 2481042

Proyek ini dibuat untuk memahami perbedaan antara **class design yang melanggar LSP (BAD)** dan **class design yang mengikuti LSP (GOOD)** melalui contoh Notification Sender di Java.


- Memahami apa itu **Liskov Substitution Principle (LSP)**.
- Melihat dampak nyata ketika suatu subclass **tidak bisa menggantikan parent class**.
- Memperbaiki desain dengan membuat subclass yang benar-benar **sesuai kontrak parent class**.


Pada folder `bad/`, terdapat kasus pelanggaran LSP:


- `NotificationSender` punya kontrak: **setiap subclass harus bisa melakukan send()**.
- `ReadOnlySender` *menolak* melakukan send dan malah throw exception.
- Akibatnya:
    - Polymorphism **gagal**.
    - Program **crash**.
    - Subclass **tidak dapat menggantikan** parent class.

