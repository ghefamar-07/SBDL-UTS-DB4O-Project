package nativequery;

import com.db4o.ObjectContainer;
import com.db4o.query.Predicate;
import database.DBConnection;
import model.DataCenter;

import java.util.List;

public class NQ_SelectWhere {

    public static void main(String[] args) {

        ObjectContainer db = DBConnection.openDB();

        try {
            // Select DataCenter with currentAvailability = 99.9
            List<DataCenter> result = db.query(new Predicate<DataCenter>() {
                @Override
                public boolean match(DataCenter dc) {
                    return dc.getCurrentAvailability() == 99.9;
                }
            });

            System.out.println("Native Query Result:");
            for (DataCenter dc : result) {
                System.out.println("DataCenter currentAvailability: " + dc.getCurrentAvailability());
            }

        } finally {
            db.close();
        }
    }
}