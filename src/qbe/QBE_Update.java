package qbe;

import com.db4o.ObjectContainer;
import database.DBConnection;
import model.*;

import java.util.List;

public class QBE_Update {

    public static void main(String[] args) {

        ObjectContainer db = DBConnection.openDB();

        try {
            // ===== Ambil DataCenter dengan currentAvailability 99.9 =====
            DataCenter example = new DataCenter(99.9, 0, null);
            List<DataCenter> dcList = db.queryByExample(example);

            if (!dcList.isEmpty()) {
                DataCenter dc = dcList.get(0);
                dc.simulateUpgrade(new VendorProposal("Upgrade Test", 99.995, 25000, 500000));
                db.store(dc);
                System.out.println("DataCenter updated with simulated upgrade!");
            }

        } finally {
            db.close();
        }
    }
}