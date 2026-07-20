package logisticspipes.sssp;

import java.util.Collections;
import java.util.List;

/**
 * Immutable directed graph used for shortest-path queries. Built via {@link MeshBuilder}.
 */
public final class TopologyMesh {

    private final long version;
    private final List<List<MeshEdge>> adjacency;

    TopologyMesh(long version, List<List<MeshEdge>> adjacency) {
        this.version = version;
        this.adjacency = adjacency;
    }

    public long version() {
        return version;
    }

    public int nodeCount() {
        return adjacency.size();
    }

    public List<MeshEdge> neighbors(NodeId node) {
        int index = node.index();
        if (index < 0 || index >= adjacency.size()) {
            return Collections.emptyList();
        }
        return adjacency.get(index);
    }

    public List<MeshEdge> neighbors(int nodeIndex) {
        if (nodeIndex < 0 || nodeIndex >= adjacency.size()) {
            return Collections.emptyList();
        }
        return adjacency.get(nodeIndex);
    }
}
