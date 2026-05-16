package model;

public class VendorProposal {

    private String proposalName;
    private double estimatedAvailability;
    private double proposalCostPerMonth;
    private double expectedSavings;

    public VendorProposal(
        String name,
        double estAvail,
        double cost,
        double savings
    ) {

        this.proposalName = name;
        this.estimatedAvailability = estAvail;
        this.proposalCostPerMonth = cost;
        this.expectedSavings = savings;
    }

    // =================================================
    // METHODS
    // =================================================

    public double calculateCost() {

        return proposalCostPerMonth * 12;
    }

    public double calculateBenefit() {

        return expectedSavings;
    }

    public boolean isCostJustified() {

        return calculateCost() <= expectedSavings;
    }

    // =================================================
    // GETTERS
    // =================================================

    public double getEstimatedAvailability() {

        return estimatedAvailability;
    }

    public double getProposalCostPerMonth() {

        return proposalCostPerMonth;
    }
}