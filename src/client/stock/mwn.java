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

public class mwn {
    public static final String bnvk = "styx.office.bigpicturegames.gr";
    public static final String bnvl = "skilltree_beta";
    public static final String bnvm = "mbouclas";
    public static final String bnvn = "magicj";
    public static final String bnvo = "com.mysql.jdbc.Driver";
    private String duf = null;
    private String aon = null;
    private boolean dls = false;
    private Connection beks;
    private Statement bnvp;

    public boolean ruf() {
        return this.acm(bnvm, bnvn);
    }

    public boolean acm(String string, String string2) {
        try {
            if (this.dls) {
                nhv.aav(2, "SFDatabaseProxy", "connectMySQL() A connection has already been established.");
                return true;
            }
            Class.forName(bnvo);
            Properties properties = new Properties();
            properties.put("user", string);
            properties.put("password", string2);
            String string3 = System.getProperty("dev.jdbc.url", "jdbc:mysql://localhost/game");
            nhv.aav(0, "SFDatabaseProxy", "connectMySQL() '" + string3 + "'");
            this.beks = DriverManager.getConnection(string3, properties);
            this.bnvp = this.beks.createStatement();
            this.dls = true;
            this.duf = string;
            this.aon = string2;
            nhv.aav(2, "SFDatabaseProxy", "connectMySQL() A connection to the database has been established.");
            return true;
        }
        catch (ClassNotFoundException classNotFoundException) {
            nhv.aav(5, "SFDatabaseProxy", "connectMySQL() Could not find the database driver.");
            nhv.aad("SFDatabaseProxy", classNotFoundException);
            return false;
        }
        catch (SQLException sQLException) {
            nhv.aav(5, "SFDatabaseProxy", "connectMySQL() Unable to create a connection to the database.");
            nhv.aad("SFDatabaseProxy", sQLException);
            return false;
        }
    }

    public boolean abx(int n, boolean bl) {
        assert (n > 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Update tree_data_link_properties_values set value='");
        stringBuilder.append(bl);
        stringBuilder.append("' where tree_id='");
        stringBuilder.append(n);
        stringBuilder.append("' and tree_type='resourcetree' and property_value_id='21'");
        try {
            int n2 = this.bnvp.executeUpdate(stringBuilder.toString());
            return n2 == 1;
        }
        catch (SQLException sQLException) {
            nhv.aav(5, "SFDatabaseProxy", "changeResourceNodeInfo() The update failed.");
            nhv.aad("SFDatabaseProxy", sQLException);
            return false;
        }
    }

    public boolean abx(int n, String string) {
        assert (n > 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Update tree_data_link_properties_values set value='");
        stringBuilder.append(string);
        stringBuilder.append("' where tree_id='");
        stringBuilder.append(n);
        stringBuilder.append("' and tree_type='resourcetree' and property_value_id='19'");
        try {
            int n2 = this.bnvp.executeUpdate(stringBuilder.toString());
            return n2 == 1;
        }
        catch (SQLException sQLException) {
            nhv.aav(5, "SFDatabaseProxy", "changeResourceNodeInfo() The update failed.");
            nhv.aad("SFDatabaseProxy", sQLException);
            return false;
        }
    }

    public boolean bod(String string) {
        assert (string != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("INSERT INTO special_properties_fields VALUES ('','17','");
        stringBuilder.append(string);
        stringBuilder.append("'");
        try {
            int n = this.bnvp.executeUpdate(stringBuilder.toString());
            return n == 1;
        }
        catch (SQLException sQLException) {
            nhv.aav(5, "SFDatabaseProxy", "insertSpecialEffectName() The insert failed.");
            nhv.aad("SFDatabaseProxy", sQLException);
            return false;
        }
    }

    public boolean boe(String string) {
        assert (string != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SELECT * FROM special_properties_fields WHERE special_property_id='17' and title='");
        stringBuilder.append(string);
        stringBuilder.append("'");
        try {
            ResultSet resultSet = this.bnvp.executeQuery(stringBuilder.toString());
            int n = 0;
            while (resultSet.next()) {
                ++n;
            }
            assert (n <= 1);
            return n == 1;
        }
        catch (SQLException sQLException) {
            nhv.aav(5, "SFDatabaseProxy", "findSpecialEffectName() The query failed.");
            nhv.aad("SFDatabaseProxy", sQLException);
            return false;
        }
    }

    public List rug() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SELECT * FROM special_properties_fields WHERE special_property_id='17'");
        try {
            ResultSet resultSet = this.bnvp.executeQuery(stringBuilder.toString());
            ArrayList arrayList = ner.rzj();
            while (resultSet.next()) {
                arrayList.add(resultSet.getString("title"));
            }
            return arrayList;
        }
        catch (SQLException sQLException) {
            nhv.aav(5, "SFDatabaseProxy", "selectAllSpecialEffectNames() The query failed.");
            nhv.aad("SFDatabaseProxy", sQLException);
            return null;
        }
    }

    public void dvm(int n) {
        assert (n > 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Select * from tree_data_link_properties_values where tree_id='");
        stringBuilder.append(n);
        stringBuilder.append("' and tree_type='resourcetree' and property_value_id='21'");
        try {
            ResultSet resultSet = this.bnvp.executeQuery(stringBuilder.toString());
            ResultSetMetaData resultSetMetaData = resultSet.getMetaData();
            int n2 = resultSetMetaData.getColumnCount();
            while (resultSet.next()) {
                for (int i = 1; i <= n2; ++i) {
                    nhv.aav(0, "SFDatabaseProxy", "selectTest() '" + resultSetMetaData.getColumnName(i) + "'");
                }
                nhv.aav(0, "SFDatabaseProxy", "selectTest() Value='" + resultSet.getString("value") + "'");
            }
        }
        catch (SQLException sQLException) {
            nhv.aav(5, "SFDatabaseProxy", "selectTest() The query failed.");
            nhv.aad("SFDatabaseProxy", sQLException);
        }
    }
}

