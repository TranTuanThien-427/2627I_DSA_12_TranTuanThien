import java.util.*;

public class Floyd {
    static final int INF = 999999;
    public static void floyd(int[][] a, int n) {
        int[][] d = new int[n][n];
        int[][] trace = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                d[i][j] = a[i][j];
                if (i != j && a[i][j] != INF) {
                    trace[i][j] = j;
                } else {
                    trace[i][j] = -1;
                }
            }
        }
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {

                    if (d[i][k] != INF && d[k][j] != INF
                            && d[i][k] + d[k][j] < d[i][j]) {
                        d[i][j] = d[i][k] + d[k][j];
                        trace[i][j] = trace[i][k];
                    }
                }
            }
        }
        System.out.println("Ma tran khoang cach:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (d[i][j] == INF)
                    System.out.print("INF ");
                else
                    System.out.print(d[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Duong di tu 0 den 3:");
        printPath(trace, 0, 3);
    }
    public static void printPath(int[][] trace, int u, int v) {

        if (trace[u][v] == -1) {
            System.out.println("Khong co duong di");
            return;
        }
        System.out.print(u);
        while (u != v) {
            u = trace[u][v];
            System.out.print(" -> " + u);
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int n = 4;
        int[][] a = {
                {0, 5, INF, 10},
                {INF, 0, 3, INF},
                {INF, INF, 0, 1},
                {INF, INF, INF, 0}
        };
        floyd(a, n);
    }
}
