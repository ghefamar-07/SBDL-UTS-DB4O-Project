package nativequery;

import com.db4o.ObjectContainer;
import com.db4o.query.Predicate;

import database.DBConnection;
import model.AvailabilityRecord;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class NQ_Sorting {

    public static void main(String[] args) {

        ObjectContainer db = DBConnection.openDB();

        try {

            // =================================================
            // SELECT ALL RECORDS
            // =================================================

            List<AvailabilityRecord> result =
                db.query(new Predicate<AvailabilityRecord>() {

                    @Override
                    public boolean match(
                        AvailabilityRecord ar
                    ) {

                        return true;
                    }
                });

            // =================================================
            // COPY TO ARRAYLIST
            // =================================================

            List<AvailabilityRecord> list =
                new ArrayList<>(result);

            // =================================================
            // SORTING
            // =================================================

            list.sort(
                Comparator.comparingDouble(
                    AvailabilityRecord::getDowntimeHours
                )
            );

            // =================================================
            // OUTPUT
            // =================================================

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