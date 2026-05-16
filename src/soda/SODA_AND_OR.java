package soda;

import com.db4o.ObjectContainer;
import com.db4o.ObjectSet;
import com.db4o.query.Constraint;
import com.db4o.query.Query;

import database.DBConnection;
import model.VendorProposal;

public class SODA_AND_OR {

    public static void main(String[] args) {

        ObjectContainer db = DBConnection.openDB();

        try {

            Query q = db.query();

            q.constrain(VendorProposal.class);

            Constraint c1 =
                q.descend("estimatedAvailability")
                 .constrain(99.99);

            Constraint c2 =
                q.descend("proposalCostPerMonth")
                 .constrain(25000);

            c1.and(c2);

            ObjectSet<VendorProposal> result = q.execute();

            System.out.println("SODA AND RESULT:");

            while(result.hasNext()) {

                VendorProposal vp = result.next();

                System.out.println(
                    vp.getEstimatedAvailability()
                    + " | "
                    + vp.calculateCost()
                );
            }

        } finally {

            db.close();
        }
    }
}