package logisticspipes.sssp;

/**
 * Optional filter applied while expanding shortest paths.
 */
public interface EdgeFilter {

    boolean accepts(NodeId from, MeshEdge edge);

    EdgeFilter ALLOW_ALL = (from, edge) -> true;
}
