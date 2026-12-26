import java.util.ArrayList;
import java.util.List;

public class DivideAndConquer {
    private int next = 0;

    public void distribute(List<City> cities, List<ReliefCenter> centers, int k) {
        double minX = cities.get(0).x, maxX = minX;
        double minY = cities.get(0).y, maxY = minY;
        double sumX = 0, sumY = 0;
        for (City c : cities) {
            minX = Math.min(minX, c.x);
            maxX = Math.max(maxX, c.x);
            minY = Math.min(minY, c.y);
            maxY = Math.max(maxY, c.y);
            sumX += c.x;
            sumY += c.y;
        }
        double spreadX = maxX - minX;
        double spreadY = maxY - minY;
        if (k == 1 || (spreadX == 0 && spreadY == 0)) {
            double x = sumX / cities.size();
            double y = sumY / cities.size();
            centers.get(next).SetCenter(x, y);
            next++;
            System.out.println("Key " + next + " -> (" + x + "," + y + ")");
            return;
        }

        boolean splitByX = spreadX >= spreadY;
        double splitLine = splitByX ? (minX + maxX) / 2.0 : (minY + maxY) / 2.0;

        List<City> part1 = new ArrayList<>();
        List<City> part2 = new ArrayList<>();
        for (City c : cities) {
            double val = splitByX ? c.x : c.y;
            if (val <= splitLine) part1.add(c);
            else part2.add(c);
        }

        distribute(part1, centers, k / 2);
        distribute(part2, centers, k - k / 2);
    }
}
