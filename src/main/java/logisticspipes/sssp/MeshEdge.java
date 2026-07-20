package logisticspipes.sssp;

/**
 * Weighted directed edge in a {@link TopologyMesh}.
 */
public final class MeshEdge {

    private final NodeId to;
    private final double cost;
    private final int hops;

    public MeshEdge(NodeId to, double cost) {
        this(to, cost, 1);
    }

    public MeshEdge(NodeId to, double cost, int hops) {
        if (cost < 0) {
            throw new IllegalArgumentException("Edge cost must be non-negative");
        }
        if (hops < 1) {
            throw new IllegalArgumentException("Edge hop count must be positive");
        }
        this.to = to;
        this.cost = cost;
        this.hops = hops;
    }

    public NodeId to() {
        return to;
    }

    public double cost() {
        return cost;
    }

    public int hops() {
        return hops;
    }
}
