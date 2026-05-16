package soda;

import com.db4o.ObjectContainer;
import com.db4o.ObjectSet;
import com.db4o.query.Query;

import database.DBConnection;
import model.DataCenter;

public class SODA_Select {

    public static void main(String[] args) {

        ObjectContainer db = DBConnection.openDB();

        try {

            Query q = db.query();

            q.constrain(DataCenter.class);

            q.descend("currentAvailability").constrain(99.9);

            ObjectSet<DataCenter> result = q.execute();

            System.out.println("SODA SELECT RESULT:");

            while(result.hasNext()) {

                DataCenter dc = result.next();

                System.out.println(
                    "Current Availability: "
                    + dc.getCurrentAvailability()
                );
            }

        } finally {

            db.close();
        }
    }
}