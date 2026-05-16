package qbe;

import com.db4o.ObjectContainer;
import database.DBConnection;
import model.*;

import java.util.List;

public class QBE_Select {

    public static void main(String[] args) {

        ObjectContainer db = DBConnection.openDB();

        try {
            // ===== DataCenter Example =====
            DataCenter dcExample = new DataCenter(99.9, 0, null);
            List<DataCenter> dcList = db.queryByExample(dcExample);
            System.out.println("DataCenters Found: " + dcList);

            // ===== VendorProposal Example =====
            VendorProposal vpExample = new VendorProposal(null, 99.99, 0, 0);
            List<VendorProposal> vpList = db.queryByExample(vpExample);
            System.out.println("VendorProposals Found: " + vpList);

            // ===== AvailabilityRecord Example =====
            AvailabilityRecord arExample = new AvailabilityRecord(99.9, 0, 877000);
            List<AvailabilityRecord> arList = db.queryByExample(arExample);
            System.out.println("AvailabilityRecords Found: " + arList);

        } finally {
            db.close();
        }
    }
}