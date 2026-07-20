package logisticspipes.sssp;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * Dijkstra single-source shortest-path solver for {@link TopologyMesh}.
 */
public final class SsspSolver {

    private SsspSolver() {}

    public static SsspResult solve(TopologyMesh mesh, NodeId source) {
        return solve(mesh, source, EdgeFilter.ALLOW_ALL);
    }

    public static SsspResult solve(TopologyMesh mesh, NodeId source, EdgeFilter filter) {
        int n = mesh.nodeCount();
        int src = source.index();
        if (src < 0 || src >= n) {
            throw new IllegalArgumentException("Source node is not part of the mesh");
        }

        double[] distance = new double[n];
        int[] previous = new int[n];
        int[] firstHop = new int[n];
        Arrays.fill(distance, SsspResult.UNREACHABLE);
        Arrays.fill(previous, -1);
        Arrays.fill(firstHop, -1);
        distance[src] = 0;

        PriorityQueue<QueueNode> queue = new PriorityQueue<>(Comparator.comparingDouble(QueueNode::cost));
        queue.add(new QueueNode(src, 0));

        while (!queue.isEmpty()) {
            QueueNode current = queue.poll();
            if (current.cost > distance[current.index]) {
                continue;
            }

            for (MeshEdge edge : mesh.neighbors(current.index)) {
                if (!filter.accepts(new NodeId(current.index), edge)) {
                    continue;
                }
                int next = edge.to().index();
                double nextCost = current.cost + edge.cost();
                if (nextCost < distance[next]) {
                    distance[next] = nextCost;
                    previous[next] = current.index;
                    firstHop[next] = current.index == src ? next : firstHop[current.index];
                    queue.add(new QueueNode(next, nextCost));
                }
            }
        }

        return new SsspResult(source, distance, firstHop, previous);
    }

    private static final class QueueNode {

        private final int index;
        private final double cost;

        private QueueNode(int index, double cost) {
            this.index = index;
            this.cost = cost;
        }

        private double cost() {
            return cost;
        }
    }
}
