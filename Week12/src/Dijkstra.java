
public class Dijkstra {

    public static void dijkstra(int[][] graph, int source) {

        int count = graph.length;

        boolean[] visitedVertex = new boolean[count];
        int[] distance = new int[count];
        int[] parent = new int[count];
        for (int i = 0; i < count; i++) {
            visitedVertex[i] = false;
            distance[i] = Integer.MAX_VALUE;
            parent[i] = -1;
        }
        distance[source] = 0;
        for (int i = 0; i < count; i++) {
            int u = findMinDistance(distance, visitedVertex);
            if (u == -1) {
                break;
            }
            visitedVertex[u] = true;
            for (int v = 0; v < count; v++) {
                if (!visitedVertex[v]
                        && graph[u][v] != 0
                        && distance[u] != Integer.MAX_VALUE
                        && distance[u] + graph[u][v] < distance[v]) {

                    distance[v] = distance[u] + graph[u][v];
                    parent[v] = u;
                }
            }
        }
        for (int i = 0; i < count; i++) {
            System.out.println("Distance from " + source
                    + " to " + i + " is:");
            if (distance[i] == Integer.MAX_VALUE) {
                System.out.println("Khong co duong di");
            } else {
                System.out.println("Khoang cach: " + distance[i]);
                System.out.print("Duong di: ");
                printPath(i, parent);
                System.out.println();
            }
            System.out.println();
        }
    }
    private static int findMinDistance(
            int[] distance, boolean[] visitedVertex) {
        int minDistance = Integer.MAX_VALUE;
        int minDistanceVertex = -1;
        for (int i = 0; i < distance.length; i++) {
            if (!visitedVertex[i] && distance[i] < minDistance) {
                minDistance = distance[i];
                minDistanceVertex = i;
            }
        }
        return minDistanceVertex;
    }
    private static void printPath(int vertex, int[] parent) {

        if (vertex == -1) {
            return;
        }
        printPath(parent[vertex], parent);

        System.out.print(vertex + " ");
    }
    public static void main(String[] args) {
        int graph[][] = {
                {0, 0, 1, 2, 0, 0, 0},
                {0, 0, 2, 0, 0, 3, 0},
                {1, 2, 0, 1, 3, 0, 0},
                {2, 0, 1, 0, 0, 0, 1},
                {0, 0, 3, 0, 0, 2, 0},
                {0, 3, 0, 0, 2, 0, 1},
                {0, 0, 0, 1, 0, 1, 0}
        };
        Dijkstra T = new Dijkstra();
        T.dijkstra(graph, 0);
    }
}