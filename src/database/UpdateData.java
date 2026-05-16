package database;

import com.db4o.ObjectContainer;
import model.*;

import java.util.List;

public class UpdateData {

    public static void main(String[] args) {

        ObjectContainer db = DBConnection.openDB();

        try {
            // ===== Ambil DataCenter dengan currentAvailability 99.9 =====
            DataCenter example = new DataCenter(99.9, 0, null);
            List<DataCenter> dcList = db.queryByExample(example);

            if (!dcList.isEmpty()) {
                DataCenter dc = dcList.get(0);
                // Simulasi upgrade menggunakan VendorProposal baru
                VendorProposal vp = new VendorProposal("Upgrade Direct", 99.995, 25000, 500000);
                dc.simulateUpgrade(vp);
                db.store(dc);
                System.out.println("DataCenter updated successfully in database!");
            }

        } finally {
            db.close();
        }
    }
}