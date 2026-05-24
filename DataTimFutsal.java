import java.lang.reflect.Array;
import java.util.*;

class DataPemain {
    String tim;
    int tinggiBadan;
    int beratBadan;

    public DataPemain(String tim, int tinggiBadan, int beratBadan){
        this.tim = tim;
        this.tinggiBadan = tinggiBadan;
        this.beratBadan = beratBadan;
    }

    public String toString(){
        return "Tim " + tim + " | Tinggi Badan: " + tinggiBadan + " cm | Berat Badan: " + beratBadan + " kg";
    }
}

public class DataTimFutsal {
    public static void main(String[] args) {
        //Tim A
        ArrayList<DataPemain> timA = new ArrayList<>();
        timA.add(new DataPemain("A", 168, 50));
        timA.add(new DataPemain("A", 170, 60));
        timA.add(new DataPemain("A", 165, 56));
        timA.add(new DataPemain("A", 168, 55));
        timA.add(new DataPemain("A", 172, 60));
        timA.add(new DataPemain("A", 170, 70));
        timA.add(new DataPemain("A", 169, 66));
        timA.add(new DataPemain("A", 165, 56));
        timA.add(new DataPemain("A", 171, 72));
        timA.add(new DataPemain("A", 166, 56));

        //Tim B
        ArrayList<DataPemain> timB = new ArrayList<>();
        timB.add(new DataPemain("B", 170, 66));
        timB.add(new DataPemain("B", 167, 60));
        timB.add(new DataPemain("B", 165, 59));
        timB.add(new DataPemain("B", 166, 58));
        timB.add(new DataPemain("B", 168, 58));
        timB.add(new DataPemain("B", 175, 71));
        timB.add(new DataPemain("B", 172, 68));
        timB.add(new DataPemain("B", 171, 68));
        timB.add(new DataPemain("B", 168, 65));
        timB.add(new DataPemain("B", 169, 60));

        ArrayList<DataPemain> semuaPemain = new ArrayList<>();
        semuaPemain.addAll(timA);
        semuaPemain.addAll(timB);

        //Nomor 1
        //1a ascending
        Collections.sort(semuaPemain, (a, b) -> a.tinggiBadan - b.tinggiBadan);
        System.out.println("===== 1a. Semua Pemain - Tinggi Badan Ascending =====");
        for (DataPemain p : semuaPemain) System.out.println(p);

        //1a descending
        Collections.sort(semuaPemain, (a, b) -> b.tinggiBadan - a.tinggiBadan);
        System.out.println("\n===== 1a. Semua Pemain - Tinggi Badan Descending =====");
        for (DataPemain p : semuaPemain) System.out.println(p);

        //1b Ascending
        Collections.sort(semuaPemain, (a, b) -> a.beratBadan - b.beratBadan);
        System.out.println("\n===== 1b. Semua Pemain - Berat Badan Ascending =====");
        for (DataPemain p : semuaPemain) System.out.println(p);

        //1b Descending
        Collections.sort(semuaPemain, (a, b) -> b.beratBadan - a.beratBadan);
        System.out.println("\n===== 1b. Semua Pemmain - Berat Badan Descending =====");
        for (DataPemain p : semuaPemain) System.out.println(p);

        //1c max min
        System.out.println("\n===== 1c. Max & Min Tim A =====");
        DataPemain maxTinggiA = Collections.max(timA, (a, b) -> a. tinggiBadan - b. tinggiBadan);
        DataPemain minTinggiA = Collections.min(timA, (a, b) -> a. tinggiBadan - b. tinggiBadan);
        DataPemain maxBeratA = Collections.max(timA, (a, b) -> a. beratBadan - b. beratBadan);
        DataPemain minBeratA = Collections.min(timA, (a, b) -> a. beratBadan - b. beratBadan);
        System.out.println("Max Tinggi: " + maxTinggiA);
        System.out.println("Min Tinggi: " + minTinggiA);
        System.out.println("Max Berat: " + maxBeratA);
        System.out.println("Min Berat: " + minBeratA);

        System.out.println("\n===== 1c. Max & Min Tim B =====");
        DataPemain maxTinggiB = Collections.max(timB, (a, b) -> a. tinggiBadan - b. tinggiBadan);
        DataPemain minTinggiB = Collections.min(timB, (a, b) -> a. tinggiBadan - b. tinggiBadan);
        DataPemain maxBeratB = Collections.max(timB, (a, b) -> a. beratBadan - b. beratBadan);
        DataPemain minBeratB = Collections.min(timB, (a, b) -> a. beratBadan - b. beratBadan);
        System.out.println("Max Tinggi: " + maxTinggiB);
        System.out.println("Min Tinggi: " + minTinggiB);
        System.out.println("Max Berat: " + maxBeratB);
        System.out.println("Min Berat: " + minBeratB);

        //1d. copy tim b ke tim c
        ArrayList<DataPemain> timC = new ArrayList<>(timB.size());
        for (int i = 0; i < timB.size(); i++) timC.add(null);
        Collections.copy(timC, timB);
        for (DataPemain p : timC) p.tim = "C";
        System.out.println("\n===== 1d. Tim C (Salinan dari Tim B) =====");
        for (DataPemain p : timC) System.out.println(p);

        //nomor 2
        //2a implemnetsi ArrayList
        ArrayList<Integer> tinggiBadanA = new ArrayList<>();
        for (DataPemain p : timA) tinggiBadanA.add(p.tinggiBadan);
        Collections.sort(tinggiBadanA);

        ArrayList<Integer> beratBadanA = new ArrayList<>();
        for (DataPemain p : timA) beratBadanA.add(p.beratBadan);
        Collections.sort(beratBadanA);

        ArrayList<Integer> tinggiBadanB = new ArrayList<>();
        for (DataPemain p : timB) tinggiBadanB.add(p.tinggiBadan);
        Collections.sort(tinggiBadanB);

        ArrayList<Integer> beratBadanB = new ArrayList<>();
        for (DataPemain p : timB) beratBadanB.add(p.beratBadan);
        Collections.sort(beratBadanB);

        System.out.println("\n===== 2a. Data ArrayList Tim A dan B =====");
        System.out.println("Tinggi Badan Tim A (Sorted): " + tinggiBadanA);
        System.out.println("Berat Badan Tim A (Sorted): " + beratBadanA);
        System.out.println("Tinggi Tim B (Sorted): " + tinggiBadanB);
        System.out.println("Berat Tim B (Sorted): " + beratBadanB);

        //2b. cari yang tinggi badannya 168 dan 160 di tim b
        System.out.println("\n===== 2b. Frekuensi Tinggi Badan Tim B =====");
        int freq168B = Collections.frequency(tinggiBadanB, 168);
        int freq160B = Collections.frequency(tinggiBadanB, 160);
        System.out.println("Jumlah Pemain Tim B dengan Tinggi Badan 168 cm: " + freq168B);
        System.out.println("Jumlah Pemain Tim B dengan Tinggi 160 cm: " + freq160B);
        int idxTinggi168B = Collections.binarySearch(tinggiBadanB, 168);
        int idxTinggi160B = Collections.binarySearch(tinggiBadanB, 160);
        System.out.println("Binary Search Tinggi Badan 168 cm di Tim b: " + (idxTinggi168B >= 0 ? "Ditemukan di index " + idxTinggi168B : "Tidak Ditemukan"));
        System.out.println("Binary Search Tinggi 160 cm di Tim b: " + (idxTinggi160B >= 0 ? "Ditemukan di index " + idxTinggi160B : "Tidak Ditemukan"));

        //2c. cari yang berat badannya 56 dan 53
        System.out.println("\n===== 2c. Frekuensi Berat Badan Tim A =====");
        int freq56A = Collections.frequency(beratBadanA,56);
        int freq53A = Collections.frequency(beratBadanA, 53);
        System.out.println("Jumlah Pemain Tim A dengan Berat Badan 56 kg: " + freq56A);
        System.out.println("Jumlah Pemain Tim A dengan Berat Badan 53 kg: " + freq53A);
        int idxBerat56A = Collections.binarySearch(beratBadanA, 56);
        int idxBerat53A = Collections.binarySearch(beratBadanA, 53);
        System.out.println("Binary Search Berat 56 di Tim A: " + (idxBerat56A >= 0 ? "Ditemukan di Index " + idxBerat56A : "Tidak Ditemukan"));
        System.out.println("Binary Search Berat 53 di Tim A: " + (idxBerat53A >= 0 ? "Ditemukan di Index " + idxBerat53A : "Tidak Ditemukan"));

        //2d. cek apakah memiliki berat badan yang sama
        System.out.println("\n ===== 2d. Kesamaan Tingg atau Berat Badan diantara Tim A dan Tim B =====");
        boolean disjointTinggi = Collections.disjoint(tinggiBadanA, tinggiBadanB);
        boolean disjointBerat = Collections.disjoint(beratBadanA, beratBadanB);
        System.out.println("Tinggi badan: Tim A dan Tim B " + (disjointTinggi ? "TIDAK ada" : "ADA") + " yang sama");
        System.out.println("Berat badan : Tim A dan Tim B " + (disjointBerat  ? "TIDAK ada" : "ADA") + " yang sama");
    }
}