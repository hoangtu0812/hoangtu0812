public class Bai117 {

    static final int MAX = 100;
    static int n = 13;

    // So mau hien tai
    static int m = 0;

    static int[][] DT = new int[MAX][MAX];
    static int[] bac = new int[MAX];
    static int[] Mau = new int[MAX];

    // Them canh giua hai khu vuc
    static void themCanh(int u, int v) {
        DT[u][v] = 1;
        DT[v][u] = 1;
    }

    // Khoi tao do thi
    static void taoDoThi() {
        /*
         * Cac canh duoc khai bao
         * dua tren quan he tiep giap
         * cua cac khu vuc tren ban do.
         */
        themCanh(0, 1);
        themCanh(0, 5);

        themCanh(1, 2);
        themCanh(1, 4);
        themCanh(1, 5);

        themCanh(2, 3);
        themCanh(2, 4);

        themCanh(3, 4);
        themCanh(3, 10);

        themCanh(4, 5);
        themCanh(4, 8);

        themCanh(5, 6);
        themCanh(5, 8);

        themCanh(6, 7);
        themCanh(6, 8);

        themCanh(7, 8);
        themCanh(7, 9);
        themCanh(7, 11);
        themCanh(7, 12);

        themCanh(8, 9);

        themCanh(9, 10);
        themCanh(9, 11);

        themCanh(10, 11);

        themCanh(11, 12);
    }

    // Tinh bac ban dau
    static void tinhBac() {
        for (int i = 0; i < n; i++) {
            Mau[i] = -1;
            bac[i] = 0;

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
        int max = -1;

        for (int i = 0; i < n; i++) {
            if (Mau[i] == -1 && bac[i] > max) {
                max = bac[i];
                S = i;
            }
        }

        return S;
    }

    // Chon mau cho dinh S
    static int chonMau(int S) {

        // Uu tien mau da co
        for (int color = 0; color < m; color++) {

            boolean OK = true;

            for (int j = 0; j < n; j++) {
                if (DT[S][j] != 0 && Mau[j] == color) {
                    OK = false;
                    break;
                }
            }

            if (OK) {
                return color;
            }
        }

        // Khong co mau nao phu hop
        // tao mau moi
        return m++;
    }

    // Giam bac cac dinh ke chua to
    static void xuLy(int S) {

        for (int j = 0; j < n; j++) {
            if (DT[S][j] != 0 && Mau[j] == -1) {
                bac[j]--;
            }
        }

        bac[S] = -1;
    }

    // In bang bac hien tai
    static void inBac() {

        System.out.print("Bac: ");

        for (int i = 0; i < n; i++) {
            System.out.print(bac[i] + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        taoDoThi();
        tinhBac();

        System.out.println("===== BAI 1.17 =====");
        System.out.println("Bac ban dau:");
        inBac();

        System.out.println();

        for (int k = 0; k < n; k++) {

            // Chon dinh co bac lon nhat
            int S = chonDinh();

            // Chon mau
            int color = chonMau(S);
            Mau[S] = color;

            System.out.println(
                "Lan " + (k + 1)
                + ": Chon khu vuc " + S
                + " -> Mau " + (color + 1)
            );

            // Xu ly cac dinh ke
            xuLy(S);

            inBac();
            System.out.println();
        }

        System.out.println("===== KET QUA =====");

        for (int i = 0; i < n; i++) {
            System.out.println(
                "Khu vuc " + i
                + " -> Mau " + (Mau[i] + 1)
            );
        }

        System.out.println();
        System.out.println("So mau su dung: " + m);
    }
}