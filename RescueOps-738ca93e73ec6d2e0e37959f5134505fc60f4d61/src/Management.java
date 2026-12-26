import java.util.ArrayList;
import java.util.List;

public class Management {
    private List<City> cities;
    List<ReliefCenter> bestCenters;
    Management()
    {
        cities = new ArrayList<>();
        bestCenters = new ArrayList<>();
    }
    public void AddCities(City city) {
        this.cities.add(city);
    }
    public void AddReliefCenter(ReliefCenter reliefCenter) {
        this.bestCenters.add(reliefCenter);
    }
    public void distribute(int method) {
        if (method == 1)
            new BruteForce().distribute(cities, bestCenters);
        else
            new DivideAndConquer().distribute(cities, bestCenters, bestCenters.size());
    }
    public List<ReliefCenter> getBestCenters() {
        return bestCenters;
    }

    public void setCities(List<City> cities) {
        this.cities = cities;
    }
}
