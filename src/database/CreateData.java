package database;

import com.db4o.ObjectContainer;

import model.*;

public class CreateData {

    public static void main(String[] args) {

        ObjectContainer db = DBConnection.openDB();

        try {

            // =================================================
            // Infrastructure
            // =================================================

            Infrastructure infra1 =
                new Infrastructure(
                    "Clustered Server",
                    "Mirrored Disk"
                );

            // =================================================
            // Data Center
            // =================================================

            DataCenter dc1 =
                new DataCenter(
                    99.9,
                    99.99,
                    infra1
                );

            // =================================================
            // Availability Record
            // =================================================

            AvailabilityRecord ar1 =
                new AvailabilityRecord(
                    99.9,
                    8.77,
                    877000
                );

            dc1.addRecord(ar1);

            // =================================================
            // Downtime Metric
            // =================================================

            DowntimeMetric dm1 =
                new DowntimeMetric(
                    "Catalog Sales Center",
                    90000
                );

            // =================================================
            // Vendor Proposal
            // =================================================

            VendorProposal vp1 =
                new VendorProposal(
                    "Availability Upgrade",
                    99.99,
                    25000,
                    789000
                );

            // =================================================
            // Organization
            // =================================================

            EBusinessOrganization org1 =
                new EBusinessOrganization(
                    "ABC E-Commerce",
                    5000000,
                    dc1
                );

            org1.addProposal(vp1);

            // =================================================
            // STORE OBJECTS
            // =================================================

            db.store(infra1);
            db.store(dc1);
            db.store(ar1);
            db.store(dm1);
            db.store(vp1);
            db.store(org1);

            System.out.println("DATA INSERTED SUCCESSFULLY!");

        } finally {

            db.close();
        }
    }
}