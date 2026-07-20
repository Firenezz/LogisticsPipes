package logisticspipes.sssp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Immutable edge list produced by a topology provider before compilation into a {@link TopologyMesh}.
 */
public final class TopologySnapshot {

    private final long version;
    private final int nodeCount;
    private final List<SnapshotEdge> edges;

    public TopologySnapshot(long version, int nodeCount, List<SnapshotEdge> edges) {
        this.version = version;
        this.nodeCount = nodeCount;
        this.edges = Collections.unmodifiableList(new ArrayList<>(edges));
    }

    public long version() {
        return version;
    }

    public int nodeCount() {
        return nodeCount;
    }

    public List<SnapshotEdge> edges() {
        return edges;
    }

    public TopologyMesh toMesh() {
        MeshBuilder builder = new MeshBuilder().version(version);
        NodeId[] nodes = new NodeId[nodeCount];
        for (int i = 0; i < nodeCount; i++) {
            nodes[i] = builder.addNode();
        }
        for (SnapshotEdge edge : edges) {
            builder.addDirectedEdge(nodes[edge.fromIndex()], nodes[edge.toIndex()], edge.cost(), edge.hops());
        }
        return builder.build();
    }

    public static final class SnapshotEdge {

        private final int fromIndex;
        private final int toIndex;
        private final double cost;
        private final int hops;

        public SnapshotEdge(int fromIndex, int toIndex, double cost) {
            this(fromIndex, toIndex, cost, 1);
        }

        public SnapshotEdge(int fromIndex, int toIndex, double cost, int hops) {
            this.fromIndex = fromIndex;
            this.toIndex = toIndex;
            this.cost = cost;
            this.hops = hops;
        }

        public int fromIndex() {
            return fromIndex;
        }

        public int toIndex() {
            return toIndex;
        }

        public double cost() {
            return cost;
        }

        public int hops() {
            return hops;
        }
    }

    public static Builder builder(long version) {
        return new Builder(version);
    }

    public static final class Builder {

        private final long version;
        private int nodeCount;
        private final List<SnapshotEdge> edges = new ArrayList<>();

        private Builder(long version) {
            this.version = version;
        }

        public Builder nodeCount(int nodeCount) {
            this.nodeCount = nodeCount;
            return this;
        }

        public Builder directedEdge(int from, int to, double cost) {
            edges.add(new SnapshotEdge(from, to, cost));
            return this;
        }

        public Builder undirectedEdge(int a, int b, double cost) {
            edges.add(new SnapshotEdge(a, b, cost));
            edges.add(new SnapshotEdge(b, a, cost));
            return this;
        }

        public TopologySnapshot build() {
            return new TopologySnapshot(version, nodeCount, edges);
        }
    }
}
