package soda;

import com.db4o.ObjectContainer;
import com.db4o.ObjectSet;
import com.db4o.query.Query;

import database.DBConnection;
import model.AvailabilityRecord;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SODA_Sorting {

    public static void main(String[] args) {

        ObjectContainer db = DBConnection.openDB();

        try {

            Query q = db.query();

            q.constrain(AvailabilityRecord.class);

            ObjectSet<AvailabilityRecord> result = q.execute();

            List<AvailabilityRecord> list =
                new ArrayList<>();

            while(result.hasNext()) {

                list.add(result.next());
            }

            list.sort(
                Comparator.comparingDouble(
                    AvailabilityRecord::getDowntimeHours
                )
            );

            System.out.println(
                "SORTED BY DOWNTIME HOURS:"
            );

            for(AvailabilityRecord ar : list) {

                System.out.println(
                    ar.getDowntimeHours()
                    + " hours"
                );
            }

        } finally {

            db.close();
        }
    }
}