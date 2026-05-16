package model;

import java.util.List;
import java.util.ArrayList;

public class DataCenter {

    private double currentAvailability;
    private double targetAvailability;

    private Infrastructure infrastructure;
    private List<AvailabilityRecord> records = new ArrayList<>();

    public DataCenter(double current, double target, Infrastructure infra) {

        this.currentAvailability = current;
        this.targetAvailability = target;
        this.infrastructure = infra;
    }

    // =================================================
    // METHODS
    // =================================================

    public double calculateDowntimeCost() {

        double cost = 0;

        for(AvailabilityRecord rec : records) {

            cost += rec.getAnnualCostPerYear();
        }

        return cost;
    }

    public void simulateUpgrade(VendorProposal vp) {

        if(vp.getEstimatedAvailability() > currentAvailability) {

            this.targetAvailability =
                vp.getEstimatedAvailability();

            System.out.println(
                "Simulated upgrade to "
                + targetAvailability
                + "% availability."
            );
        }
    }

    public void addRecord(AvailabilityRecord rec) {

        records.add(rec);
    }

    // =================================================
    // GETTERS
    // =================================================

    public double getCurrentAvailability() {

        return currentAvailability;
    }

    public double getTargetAvailability() {

        return targetAvailability;
    }
}