// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class lav {
    public static final String kTj = "styx.office.aventurine.gr";
    public static final String kTk = "skilltree_beta";
    public static final String kTl = "mbouclas";
    public static final String kTm = "magicj";
    public static final String kTn = "com.mysql.jdbc.Driver";
    private String ehR = null;
    private String gR = null;
    private boolean inP = false;
    private Connection kTo;
    private Statement kTp;

    public boolean cjN() {
        return this.af(kTl, kTm);
    }

    public boolean af(String string, String string2) {
        try {
            if (this.inP) {
                dkh.c(2, "SFDatabaseProxy", "connectMySQL() A connection has already been established.");
                return true;
            }
            Class.forName(kTn);
            Properties properties = new Properties();
            properties.put("user", string);
            properties.put("password", string2);
            String string3 = System.getProperty("dev.jdbc.url", "jdbc:mysql://localhost/game");
            dkh.c(0, "SFDatabaseProxy", "connectMySQL() '" + string3 + "'");
            this.kTo = DriverManager.getConnection(string3, properties);
            this.kTp = this.kTo.createStatement();
            this.inP = true;
            this.ehR = string;
            this.gR = string2;
            dkh.c(2, "SFDatabaseProxy", "connectMySQL() A connection to the database has been established.");
            return true;
        }
        catch (ClassNotFoundException classNotFoundException) {
            dkh.c(5, "SFDatabaseProxy", "connectMySQL() Could not find the database driver.");
            dkh.log("SFDatabaseProxy", classNotFoundException);
            return false;
        }
        catch (SQLException sQLException) {
            dkh.c(5, "SFDatabaseProxy", "connectMySQL() Unable to create a connection to the database.");
            dkh.log("SFDatabaseProxy", sQLException);
            return false;
        }
    }

    public boolean T(int n2, boolean bl2) {
        assert (n2 > 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Update tree_data_link_properties_values set value='");
        stringBuilder.append(bl2);
        stringBuilder.append("' where tree_id='");
        stringBuilder.append(n2);
        stringBuilder.append("' and tree_type='resourcetree' and property_value_id='21'");
        try {
            int n3 = this.kTp.executeUpdate(stringBuilder.toString());
            return n3 == 1;
        }
        catch (SQLException sQLException) {
            dkh.c(5, "SFDatabaseProxy", "changeResourceNodeInfo() The update failed.");
            dkh.log("SFDatabaseProxy", sQLException);
            return false;
        }
    }

    public boolean T(int n2, String string) {
        assert (n2 > 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Update tree_data_link_properties_values set value='");
        stringBuilder.append(string);
        stringBuilder.append("' where tree_id='");
        stringBuilder.append(n2);
        stringBuilder.append("' and tree_type='resourcetree' and property_value_id='19'");
        try {
            int n3 = this.kTp.executeUpdate(stringBuilder.toString());
            return n3 == 1;
        }
        catch (SQLException sQLException) {
            dkh.c(5, "SFDatabaseProxy", "changeResourceNodeInfo() The update failed.");
            dkh.log("SFDatabaseProxy", sQLException);
            return false;
        }
    }

    public boolean rm(String string) {
        assert (string != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("INSERT INTO special_properties_fields VALUES ('','17','");
        stringBuilder.append(string);
        stringBuilder.append("'");
        try {
            int n2 = this.kTp.executeUpdate(stringBuilder.toString());
            return n2 == 1;
        }
        catch (SQLException sQLException) {
            dkh.c(5, "SFDatabaseProxy", "insertSpecialEffectName() The insert failed.");
            dkh.log("SFDatabaseProxy", sQLException);
            return false;
        }
    }

    public boolean rn(String string) {
        assert (string != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SELECT * FROM special_properties_fields WHERE special_property_id='17' and title='");
        stringBuilder.append(string);
        stringBuilder.append("'");
        try {
            ResultSet resultSet = this.kTp.executeQuery(stringBuilder.toString());
            int n2 = 0;
            while (resultSet.next()) {
                ++n2;
            }
            assert (n2 <= 1);
            return n2 == 1;
        }
        catch (SQLException sQLException) {
            dkh.c(5, "SFDatabaseProxy", "findSpecialEffectName() The query failed.");
            dkh.log("SFDatabaseProxy", sQLException);
            return false;
        }
    }

    public List cjO() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SELECT * FROM special_properties_fields WHERE special_property_id='17'");
        try {
            ResultSet resultSet = this.kTp.executeQuery(stringBuilder.toString());
            ArrayList arrayList = kvs.cgy();
            while (resultSet.next()) {
                arrayList.add(resultSet.getString("title"));
            }
            return arrayList;
        }
        catch (SQLException sQLException) {
            dkh.c(5, "SFDatabaseProxy", "selectAllSpecialEffectNames() The query failed.");
            dkh.log("SFDatabaseProxy", sQLException);
            return null;
        }
    }

    public void IK(int n2) {
        assert (n2 > 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Select * from tree_data_link_properties_values where tree_id='");
        stringBuilder.append(n2);
        stringBuilder.append("' and tree_type='resourcetree' and property_value_id='21'");
        try {
            ResultSet resultSet = this.kTp.executeQuery(stringBuilder.toString());
            ResultSetMetaData resultSetMetaData = resultSet.getMetaData();
            int n3 = resultSetMetaData.getColumnCount();
            while (resultSet.next()) {
                for (int i2 = 1; i2 <= n3; ++i2) {
                    dkh.c(0, "SFDatabaseProxy", "selectTest() '" + resultSetMetaData.getColumnName(i2) + "'");
                }
                dkh.c(0, "SFDatabaseProxy", "selectTest() Value='" + resultSet.getString("value") + "'");
            }
        }
        catch (SQLException sQLException) {
            dkh.c(5, "SFDatabaseProxy", "selectTest() The query failed.");
            dkh.log("SFDatabaseProxy", sQLException);
        }
    }
}

