package logisticspipes.sssp;

/**
 * Opaque node identity within a {@link TopologyMesh}. Indices are assigned by {@link MeshBuilder}.
 */
public final class NodeId {

    private final int index;

    NodeId(int index) {
        this.index = index;
    }

    public int index() {
        return index;
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof NodeId other && index == other.index;
    }

    @Override
    public int hashCode() {
        return index;
    }

    @Override
    public String toString() {
        return "NodeId{" + index + '}';
    }
}
