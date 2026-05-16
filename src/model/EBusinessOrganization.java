package model;

import java.util.List;
import java.util.ArrayList;

public class EBusinessOrganization {
    private String organizationName;
    private double annualBudget;
    
    // Association
    private DataCenter dataCenter;
    private List<VendorProposal> vendorProposals = new ArrayList<>();

    public EBusinessOrganization(String name, double budget, DataCenter dc) {
        this.organizationName = name;
        this.annualBudget = budget;
        this.dataCenter = dc;
    }

    public void operate() {
        System.out.println(organizationName + " is operating.");
    }

    public boolean evaluate() {
        for(VendorProposal vp : vendorProposals) {
            vp.isCostJustified();
        }
        return true;
    }

    public void addProposal(VendorProposal vp) {
        vendorProposals.add(vp);
    }
}
