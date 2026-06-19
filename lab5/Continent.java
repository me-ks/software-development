import java.util.ArrayList;
import java.util.List;

public class Continent {
    private String name;
    private String historyOverview;
    private List<TerritorialDivision> divisions;

    public Continent(String name, String historyOverview) {
        this.name = name;
        this.historyOverview = historyOverview;
        this.divisions = new ArrayList<>();
    }

    public void addDivision(String period, String[] countries, int yearsExisted) {
        divisions.add(new TerritorialDivision(period, countries, yearsExisted));
    }

    public String getName() {
        return name;
    }

    public String getHistoryOverview() {
        return historyOverview;
    }

    public List<TerritorialDivision> getDivisions() {
        return divisions;
    }

    public class TerritorialDivision {
        private String periodName;
        private String[] countries;
        private int yearsExisted;

        public TerritorialDivision(String periodName, String[] countries, int yearsExisted) {
            this.periodName = periodName;
            this.countries = countries;
            this.yearsExisted = yearsExisted;
        }

        public String getPeriodName() {
            return periodName;
        }

        public String[] getCountries() {
            return countries;
        }

        public int getYearsExisted() {
            return yearsExisted;
        }

        public boolean containsCountry(String countryName) {
            for (String country : countries) {
                if (country.equalsIgnoreCase(countryName)) {
                    return true;
                }
            }
            return false;
        }
    }
}