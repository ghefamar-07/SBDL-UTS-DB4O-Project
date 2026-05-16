package soda;

import com.db4o.ObjectContainer;
import com.db4o.ObjectSet;
import com.db4o.query.Constraint;
import com.db4o.query.Query;

import database.DBConnection;
import model.VendorProposal;

public class SODA_NOT {

    public static void main(String[] args) {

        ObjectContainer db = DBConnection.openDB();

        try {

            Query q = db.query();

            q.constrain(VendorProposal.class);

            Constraint c =
                q.descend("estimatedAvailability")
                 .constrain(99.99);

            c.not();

            ObjectSet<VendorProposal> result = q.execute();

            System.out.println("SODA NOT RESULT:");

            while(result.hasNext()) {

                VendorProposal vp = result.next();

                System.out.println(
                    vp.getEstimatedAvailability()
                );
            }

        } finally {

            db.close();
        }
    }
}