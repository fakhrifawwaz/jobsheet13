import java.util.Scanner;

public class Tugas1 {
    
    //fungsi rekursif 
    static int hitungTotalRekursif(int[] angka, int n) {
        if (n == 0) {
            return angka[0];
        } else {
            return angka[n] + hitungTotalRekursif(angka, n - 1);
        }
    }
    
    //fungsi iteratif
    static int hitungTotalIteratif(int[] angka, int n) {
        int total = 0;
        for (int i = 0; i <= n; i++) {
            total += angka[i];
        }
        return total;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah angka yang ingin dihitung (N): ");
        int N = sc.nextInt();
        
        int[] angka = new int[N];
        
        for (int i = N - 1; i >= 0; i--) {
            System.out.print("Masukkan angka ke-" + (i + 1) + ": ");
            angka[i] = sc.nextInt();
        }
        
        int total = hitungTotalRekursif(angka, N - 1);
        
        //hasil
        System.out.print("Total dari 4 angka yang dimasukkan adalah: ");
        for (int i = N - 1; i >= 0; i--) {
            System.out.print(angka[i]);
            if (i > 0) {
                System.out.print(" + ");
            }
        }
        System.out.println(" = " + total);
        
        sc.close();
    }
}
