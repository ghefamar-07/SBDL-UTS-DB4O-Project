package model;

public class AvailabilityRecord {

    private double availabilityPercentage;
    private double downtimeMinutes;
    private double downtimeHours;
    private double annualCostPerYear;

    public AvailabilityRecord(
        double availPct,
        double hours,
        double cost
    ) {

        this.availabilityPercentage = availPct;
        this.downtimeHours = hours;
        this.downtimeMinutes = hours * 60;
        this.annualCostPerYear = cost;
    }

    // =================================================
    // METHODS
    // =================================================

    public double calculateAnnualCost() {

        return annualCostPerYear;
    }

    // =================================================
    // GETTERS
    // =================================================

    public double getDowntimeHours() {

        return downtimeHours;
    }

    public double getAnnualCostPerYear() {

        return annualCostPerYear;
    }
}