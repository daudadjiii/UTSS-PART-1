public class Bubble_sort {
    public static void main(String[] args) {

        String[] nama = {"SMA 1","SMA 2","SMA 3","SMA 4","SMK 1","SMK 2","SMK 3","SMK 4","MAN 1","MAN 2"};
        int[] poin = {78,31,22,20,14,54,19,36,13,25};

        // OUTPUT SEBELUM (LITERASI)
        System.out.println("=== DATA SEBELUM DIURUTKAN ===");
        System.out.println("Data berikut merupakan poin sementara dari masing-masing sekolah:");
        for(int i=0;i<poin.length;i++){
            System.out.println(nama[i] + " = " + poin[i]);
        }

        System.out.println("\n==========================================================");

        // PROSES BUBBLE SORT
        for(int i=0;i<poin.length-1;i++){
            for(int j=0;j<poin.length-1-i;j++){
                if(poin[j] > poin[j+1]){
                    int temp = poin[j];
                    poin[j] = poin[j+1];
                    poin[j+1] = temp;

                    String tempNama = nama[j];
                    nama[j] = nama[j+1];
                    nama[j+1] = tempNama;
                }
            }

            System.out.print("Iterasi ke " + (i+1) + " : ");
            tampil(poin);
        }

        // OUTPUT AKHIR
        System.out.println("\n=== DATA SETELAH DIURUTKAN (ASCENDING) ===");
        for(int i=0;i<poin.length;i++){
            System.out.println(nama[i] + " = " + poin[i]);
        }
    }

    static void tampil(int[] data){
        for(int i=0;i<data.length;i++){
            System.out.print(data[i]);
            if(i < data.length-1){
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}