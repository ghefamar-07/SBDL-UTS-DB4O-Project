package database;

import com.db4o.Db4oEmbedded;
import com.db4o.ObjectContainer;

public class DBConnection {

    // =================================================
    // DATABASE LOCATION
    // =================================================

    private static final String DB_NAME =
        "db/ecommerce.yap";

    // =================================================
    // OPEN DATABASE
    // =================================================

    public static ObjectContainer openDB() {

        ObjectContainer db =
            Db4oEmbedded.openFile(DB_NAME);

        return db;
    }
}