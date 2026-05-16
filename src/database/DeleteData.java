package database;

import com.db4o.ObjectContainer;
import model.*;

import java.util.List;

public class DeleteData {

    public static void main(String[] args) {

        ObjectContainer db = DBConnection.openDB();

        try {
            // ===== Hapus VendorProposal dengan nama "Availability Upgrade" =====
            VendorProposal vpExample = new VendorProposal("Availability Upgrade", 0, 0, 0);
            List<VendorProposal> vpList = db.queryByExample(vpExample);

            if (!vpList.isEmpty()) {
                VendorProposal vp = vpList.get(0);
                db.delete(vp);
                System.out.println("VendorProposal deleted from database!");
            }

        } finally {
            db.close();
        }
    }
}