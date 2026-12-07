package Tugas9;

import java.util.LinkedList; // Mengganti import dari java.util.ArrayList menjadi java.util.LinkedList

public class linklist {
    public static void main(String[] args) {
        LinkedList<String> students = new LinkedList<>(); // Mengubah tipe list dari ArrayList menjadi LinkedList
        students.addFirst("Arwa"); // Metode khusus LinkedList (tidak ada di ArrayList lama) untuk menyisipkan data di posisi paling awal (indeks 0)
        students.add("Maryam");
        students.add("Yusuf");
        students.add("Joseph");
        students.addLast("Neva"); // Metode khusus LinkedList untuk menambahkan data di posisi paling akhir

        System.out.println(students.getFirst()); // Mengambil data pada urutan pertama, yaitu "Arwa"
        System.out.println(students.getLast()); // Mengambil data pada urutan terakhir, yaitu "Neva"
        System.out.println(students.get(2)); // Secara penulisan sama dengan ArrayList, tetapi cara kerjanya berbeda:
                                             // ArrayList bisa langsung melompat ke indeks tujuan, sedangkan LinkedList harus menelusuri node satu per satu dari awal/akhir hingga ke indeks tersebut
        System.out.println(students.size()); // Menampilkan total data yang tersimpan di dalam LinkedList (berjumlah 5)

        for (String name : students) { // Menampilkan seluruh isi data di dalam LinkedList (cara kerjanya sama)
            System.out.println(name);
        }

        students.remove(3); // Menghapus data pada indeks ke-3 (fungsinya sama seperti pada ArrayList)
                            // Bedanya, pada ArrayList elemen setelahnya harus digeser maju untuk mengisi ruang kosong:
                            // Sebelum: [Arwa] [Maryam] [Yusuf] [Joseph] [Neva]
                            // Indeks :   0       1        2       3        4
                            // Sesudah: [Arwa] [Maryam] [Yusuf] [Neva]
                            // Indeks :   0       1        2       3
                            // Sedangkan pada LinkedList, cukup memutus dan menyambungkan ulang pointer antar-node setelah posisinya ditemukan
        for (String name : students) { // Perulangan for-each di Java
            System.out.println(name);
        }

        students.set(3, "Dalia"); // Mengubah isi data pada indeks ke-3 ("Neva" diganti menjadi "Dalia")
                                  // Pada ArrayList prosesnya instan dalam satu langkah O(1), sedangkan LinkedList butuh waktu O(n) karena harus mencari node-nya terlebih dahulu
        for (String name : students) { 
            System.out.println(name);
        }

        students.clear(); // Menghapus seluruh isi list hingga kosong (fungsinya sama dengan ArrayList)
        System.out.print(students.size());
    }
}

// ArrayList lebih tepat digunakan saat kita sering mengakses data secara langsung menggunakan indeks.
// Sementara itu, LinkedList lebih unggul jika kita sering menambah atau menghapus data di bagian tengah daftar, karena lebih hemat proses—cukup mengubah sambungan pointer tanpa perlu menggeser elemen-elemen lainnya seperti pada ArrayList.