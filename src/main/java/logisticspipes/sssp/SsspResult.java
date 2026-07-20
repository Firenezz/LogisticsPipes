package logisticspipes.sssp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Result of single-source shortest-path computation on a {@link TopologyMesh}.
 */
public final class SsspResult {

    public static final double UNREACHABLE = Double.POSITIVE_INFINITY;

    private final NodeId source;
    private final double[] distance;
    private final int[] firstHop;
    private final int[] previous;

    SsspResult(NodeId source, double[] distance, int[] firstHop, int[] previous) {
        this.source = source;
        this.distance = distance;
        this.firstHop = firstHop;
        this.previous = previous;
    }

    public NodeId source() {
        return source;
    }

    public double distanceTo(NodeId destination) {
        return distance[destination.index()];
    }

    public double distanceTo(int destinationIndex) {
        return distance[destinationIndex];
    }

    public boolean isReachable(NodeId destination) {
        return distanceTo(destination) < UNREACHABLE;
    }

    /**
     * Next hop from {@link #source()} toward {@code destination}, or {@code null} if unreachable or same node.
     */
    public NodeId firstHop(NodeId destination) {
        int dest = destination.index();
        if (dest == source.index() || distance[dest] >= UNREACHABLE) {
            return null;
        }
        int hop = firstHop[dest];
        return hop < 0 ? null : new NodeId(hop);
    }

    /**
     * Ordered path from {@link #source()} to {@code destination}, inclusive. Empty if unreachable.
     */
    public List<NodeId> pathTo(NodeId destination) {
        int dest = destination.index();
        if (distance[dest] >= UNREACHABLE) {
            return Collections.emptyList();
        }
        List<NodeId> path = new ArrayList<>();
        int current = dest;
        while (current >= 0) {
            path.add(new NodeId(current));
            if (current == source.index()) {
                break;
            }
            current = previous[current];
        }
        Collections.reverse(path);
        return path;
    }

    /**
     * All nodes reachable from the source, sorted by increasing distance.
     */
    public List<NodeId> reachableByDistance() {
        List<NodeId> nodes = new ArrayList<>();
        for (int i = 0; i < distance.length; i++) {
            if (distance[i] < UNREACHABLE) {
                nodes.add(new NodeId(i));
            }
        }
        nodes.sort((a, b) -> Double.compare(distance[a.index()], distance[b.index()]));
        return nodes;
    }
}
