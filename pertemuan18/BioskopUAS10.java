public class BioskopUAS10 {

    // F4: banyak hari libur (nilai -1)
     static int hitungLibur(int[] baris) {
        int libur = 0;
        for (int i = 0; i < baris.length; i++) {
            if (baris[i] == -1) {
                libur++;
            }
        }
        return libur;
    }

    // F2: total tiket semua studio pada satu hari
    static int totalHari(int[][] data, int hari) {
        int total = 0;
        for (int i = 0; i < data.length; i++) {
            if (data[i][hari] != -1) {
                total += data[i][hari];
            }
        }
        return total;
    }

    // F1: rata-rata tiket satu studio (hanya hari buka)
    static double rataRataStudio(int[][] data, int studio) {
        int jumlah = 0;
        int hariBuka = 0;
        for (int j = 0; j < data[studio].length; j++) {
            if (data[studio][j] != -1) {
                jumlah += data[studio][j];
                hariBuka++;
            }
        }
        return (double) jumlah / hariBuka;
    }

    // F3: indeks elemen terbesar array 1D (sesuai aturan seri pada narasi)
    static int cariIndeksMaks(int[] a) {
        int idx = 0;
        for (int i = 1; i < a.length; i++) {
            if (a[i] > a[idx]) {
                idx = i;
            }
        }
        return idx;
    }

    // F5: status studio
    static String statusStudio(double rata, int target, int libur) {
        if (rata >= target && libur <= 1) {
            return "LARIS";
        } else if (rata < 0.75 * target || libur > 2) {
            return "PERLU PROMOSI";
        } else {
            return "STABIL";
        }
    }

    public static void main(String[] args) {
        String[] namaStudio = {"Studio-1", "Studio-2", "Studio-3", "Studio-4", "Studio-5"};
        String[] namaHari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
        int[] target = {60, 70, 50, 80, 100};
        int[][] tiket = {
            {-1, 42, 40, 44, 36, 50},
            {-1, 70, 60, 66, 72, -1},
            {54, -1, -1, 52, 48, 50},
            {80, 82, 84, 76, -1, 90},
            {98, 102, 110, 96, 104, 100}
        };
         System.out.println("====== REKAP PER STUDIO ======");

        for (int i = 0; i < namaStudio.length; i++) {
            double rata = rataRataStudio(tiket, i);
            int libur = hitungLibur(tiket[i]);
            System.out.println(namaStudio[i]);
            System.out.println("Rata-rata tiket: " + rata);
            System.out.println("Hari libur: " + libur);
            System.out.println("Status: " + statusStudio(rata, target[i], libur));
            System.out.println();
        }

        System.out.println("====== TOTAL PER HARI ======");

        int[] total = new int[namaHari.length];
        for (int j = 0; j < namaHari.length; j++) {
            total[j] = totalHari(tiket, j);
            System.out.println(namaHari[j] + ": " + total[j]);
        }

        int idx = cariIndeksMaks(total);
         System.out.println("Hari tertinggi: " + namaHari[idx] + " (" + total[idx] + ")");
       
    }
    
}