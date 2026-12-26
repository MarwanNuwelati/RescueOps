import java.util.ArrayList;
import java.util.List;

public class BruteForce {
    static double bestCost = Double.POSITIVE_INFINITY;
    static List<City> bestCenters = new ArrayList<>();

    static City centre(List<City> cluster) {
        double sx = 0, sy = 0;
        for (City p : cluster) {
            sx += p.getX();
            sy += p.getY();
        }
        return new City(sx / cluster.size(), sy / cluster.size());
    }

    static void partition(List<City> points, int idx, int k, List<List<City>> groups) {
        int n = points.size();
        if (idx == n) {
            for (List<City> g : groups) {
                if (g.isEmpty()) return;
            }

            List<City> centers = new ArrayList<>();
            double cost = 0;

            for (List<City> g : groups) {
                City c = centre(g);
                centers.add(c);
                for (City p : g) {
                    cost += p.dist(c);
                }
            }

            if (cost < bestCost) {
                bestCost = cost;
                bestCenters = centers;
            }
            return;
        }

        int emptyGroups = 0;
        for (List<City> g : groups) {
            if (g.isEmpty()) emptyGroups++;
        }
        if (n - idx < emptyGroups) return;

        for (int g = 0; g < k; g++) {
            groups.get(g).add(points.get(idx));
            partition(points, idx + 1, k, groups);
            groups.get(g).remove(groups.get(g).size() - 1);
        }
    }
    public void distribute(List<City> cities, List<ReliefCenter> reliefCenters)
    { int k = reliefCenters.size();
        if (k > cities.size()) {
            System.out.println("Number of centers is more than number of cities");
            return;
        }
        bestCost = Double.POSITIVE_INFINITY;
        List<List<City>> groups = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            groups.add(new ArrayList<>());
        }

        partition(cities, 0, k, groups);

        for (int i = 0; i < bestCenters.size(); i++) {
            City c = bestCenters.get(i);
            reliefCenters.get(i).SetCenter(c.x, c.y);
            System.out.println("Key " + (i + 1) + " -> (" + c.x + "," + c.y + ")");
        }
    }
}
