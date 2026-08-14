
import java.util.Arrays;

public class Bai116 {

    static int n = 5;
    static int m = 0;
    // Ma tran ke 
    static int[][] DT = {{0, 1, 0, 0, 0}, {1, 0, 1, 0, 0}, {0, 1, 0, 1, 1}, {0, 0, 1, 0, 1}, {0, 0, 1, 1, 0}};
    static String[] tenDinh = {"Kon Tum", "Gia Lai", "Dak Lak", "Dak Nong", "Lam Dong"};
    // Bac cua cac dinh 
    static int[] bac = new int[5];
    // Mau[i] = mau cua dinh i // -1 nghia la chua to 
    static int[] Mau = new int[5];

    // Tinh bac ban dau 
    static void tinhBac() {
        for (int i = 0; i < n; i++) {
            bac[i] = 0;
            Mau[i] = -1;
            for (int j = 0; j < n; j++) {
                if (DT[i][j] != 0) {
                    bac[i]++;
                }
            }
        }
    }
    // Chon dinh chua to co bac lon nhat 

    static int chonDinh() {
        int S = -1;
        int maxBac = -1;
        for (int i = 0; i < n; i++) {
            if (Mau[i] == -1 && bac[i] > maxBac) {
                maxBac = bac[i];
                S = i;
            }
        }
        return S;
    }

    // Chon mau cho dinh S 
    static int chonMau(int S) {
        // Uu tien cac mau da su dung 
        for (int color = 0; color < m; color++) {
            boolean ok = true;
            for (int j = 0; j < n; j++) {
                if (DT[S][j] != 0 && Mau[j] == color) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                return color;
            }
        }
        // Khong dung duoc mau cu -> tao mau moi 
        return m++;
    }

    // Sau khi to dinh S // giam bac cac dinh chua to ke voi S 
    static void xuLy(int S) {
        for (int j = 0; j < n; j++) {
            if (DT[S][j] != 0 && Mau[j] == -1) {
                bac[j]--;
            }
        }
        // Danh dau dinh S da xu ly 
        bac[S] = -1;
    }

    public static void main(String[] args) {
        tinhBac();
        System.out.println("===== BAI 1.16 =====");
        System.out.println("Bac ban dau: " + Arrays.toString(bac));
        for (int k = 0; k < n; k++) {
            int S = chonDinh();
            int color = chonMau(S);
            Mau[S] = color;
            System.out.println("Chon " + tenDinh[S] + " -> Mau " + (color + 1));
            xuLy(S);
        }
        System.out.println();
        System.out.println("KET QUA:");
        for (int i = 0; i < n; i++) {
            System.out.println(tenDinh[i] + " -> Mau " + (Mau[i] + 1));
        }
        System.out.println("\nSo mau da su dung: " + m);
    }
}
