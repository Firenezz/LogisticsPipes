package logisticspipes.sssp;

import java.util.HashMap;
import java.util.Map;

/**
 * Caches {@link SsspResult} per mesh version and source node.
 */
public final class RouteService {

    private long cachedMeshVersion = -1;
    private final Map<Integer, SsspResult> cache = new HashMap<>();

    public SsspResult routesFrom(TopologyMesh mesh, NodeId source) {
        return routesFrom(mesh, source, EdgeFilter.ALLOW_ALL);
    }

    public SsspResult routesFrom(TopologyMesh mesh, NodeId source, EdgeFilter filter) {
        if (filter != EdgeFilter.ALLOW_ALL) {
            return SsspSolver.solve(mesh, source, filter);
        }
        if (mesh.version() != cachedMeshVersion) {
            cache.clear();
            cachedMeshVersion = mesh.version();
        }
        return cache.computeIfAbsent(source.index(), idx -> SsspSolver.solve(mesh, source));
    }

    public double distance(TopologyMesh mesh, NodeId from, NodeId to) {
        return routesFrom(mesh, from).distanceTo(to);
    }

    public NodeId firstHop(TopologyMesh mesh, NodeId from, NodeId to) {
        return routesFrom(mesh, from).firstHop(to);
    }

    public void clearCache() {
        cache.clear();
        cachedMeshVersion = -1;
    }
}
