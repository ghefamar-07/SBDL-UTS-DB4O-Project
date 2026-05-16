package model;

public class DowntimeMetric {
    private String typeOfBusiness;
    private double estimatedHourlyCost;

    public DowntimeMetric(String type, double hourlyCost) {
        this.typeOfBusiness = type;
        this.estimatedHourlyCost = hourlyCost;
    }

    public double calculateCost(double downtimeHours) {
        return downtimeHours * estimatedHourlyCost;
    }
}
