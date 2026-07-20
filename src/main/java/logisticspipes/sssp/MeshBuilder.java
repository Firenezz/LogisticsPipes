package logisticspipes.sssp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Builds immutable {@link TopologyMesh} instances. Node indices are dense starting at 0.
 */
public final class MeshBuilder {

    private long version = 1;
    private final List<List<MeshEdge>> adjacency = new ArrayList<>();
    private int nextNodeIndex;

    public MeshBuilder version(long version) {
        this.version = version;
        return this;
    }

    public NodeId addNode() {
        adjacency.add(new ArrayList<>());
        return new NodeId(nextNodeIndex++);
    }

    public MeshBuilder addDirectedEdge(NodeId from, NodeId to, double cost) {
        return addDirectedEdge(from, to, cost, 1);
    }

    public MeshBuilder addDirectedEdge(NodeId from, NodeId to, double cost, int hops) {
        adjacency.get(from.index()).add(new MeshEdge(to, cost, hops));
        return this;
    }

    public MeshBuilder addUndirectedEdge(NodeId a, NodeId b, double cost) {
        addDirectedEdge(a, b, cost);
        addDirectedEdge(b, a, cost);
        return this;
    }

    public MeshBuilder addUndirectedEdge(NodeId a, NodeId b, double cost, int hops) {
        addDirectedEdge(a, b, cost, hops);
        addDirectedEdge(b, a, cost, hops);
        return this;
    }

    public TopologyMesh build() {
        List<List<MeshEdge>> frozen = new ArrayList<>(adjacency.size());
        for (List<MeshEdge> edges : adjacency) {
            frozen.add(Collections.unmodifiableList(new ArrayList<>(edges)));
        }
        return new TopologyMesh(version, frozen);
    }
}
