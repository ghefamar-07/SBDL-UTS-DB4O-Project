package nativequery;

import com.db4o.ObjectContainer;
import com.db4o.query.Predicate;
import database.DBConnection;
import model.VendorProposal;

import java.util.List;

public class NQ_Range {

    public static void main(String[] args) {

        ObjectContainer db = DBConnection.openDB();

        try {
            // Select VendorProposal with estimatedAvailability between 99.90 and 99.99
            List<VendorProposal> result = db.query(new Predicate<VendorProposal>() {
                @Override
                public boolean match(VendorProposal vp) {
                    return vp.getEstimatedAvailability() >= 99.90 && vp.getEstimatedAvailability() <= 99.99;
                }
            });

            System.out.println("VendorProposal in range 99.90-99.99:");
            for (VendorProposal vp : result) {
                System.out.println(vp.getEstimatedAvailability() + " : " + vp.calculateCost());
            }

        } finally {
            db.close();
        }
    }
}