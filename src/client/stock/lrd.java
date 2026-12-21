// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintStream;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.swing.JFileChooser;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class lrd {
    private Connection beks;
    private int dfe;
    private String aai;
    private String bekt = lre.qmm();

    public lrd(SFManagerForCharacter sFManagerForCharacter) {
        if (sFManagerForCharacter == null) {
            return;
        }
        this.dfe = sFManagerForCharacter.aumo;
        this.aai = sFManagerForCharacter.obq().replaceAll("[\\s|\\u00A0]+", "");
        if (this.qmh()) {
            // empty if block
        }
    }

    public Connection qmg() {
        return this.beks;
    }

    private boolean qmh() {
        File file;
        if (this.beks != null) {
            return true;
        }
        String string = this.qmj().replace("jdbc:sqlite:", "");
        File file2 = new File(string);
        File file3 = new File(this.qmk());
        boolean bl = false;
        boolean bl2 = false;
        nhv.aav(5, this.getClass().getName(), "openConnection() : Folder String: " + this.qmk());
        if (!file3.exists()) {
            nhv.aav(5, this.getClass().getName(), "openConnection() : Make Folders:  " + this.qmk());
            file3.mkdirs();
        }
        if (!(file = new File(this.qmk() + "\\" + this.aai.toLowerCase() + ".char")).exists()) {
            try {
                FileWriter fileWriter = new FileWriter(file);
            }
            catch (IOException iOException) {
                nhv.aav(5, this.getClass().getName(), "openConnection() : Error making character marker file");
            }
        }
        if (!file2.exists()) {
            kbr.axki.bro(this.getClass().getName() + " File doesn't exist Attempt to create and initialize-> " + string);
            bl = true;
        }
        try {
            Class.forName("org.sqlite.JDBC");
        }
        catch (ClassNotFoundException classNotFoundException) {
            kbr.axki.bro(classNotFoundException.getClass().getName() + ": " + classNotFoundException.getMessage() + ". DB Class Not Found");
            kbr.axki.bro(classNotFoundException.getClass().getName() + ": " + classNotFoundException.getMessage() + ". Exception: " + String.valueOf(classNotFoundException.getException()));
            kbr.axki.bro(classNotFoundException.getClass().getName() + ": " + classNotFoundException.getMessage() + ". Stack Trace: " + classNotFoundException.toString());
            kbr.axki.bro(classNotFoundException.getClass().getName() + ": " + classNotFoundException.getMessage() + ". Cause: " + String.valueOf(classNotFoundException.getCause()));
            bl2 = true;
        }
        try {
            if (System.getProperty("user.dir") != null) {
                System.setProperty("org.sqlite.lib.path", System.getProperty("user.dir").toString());
            }
            kbr.axki.brq("[" + this.getClass().getSimpleName() + "] getConnection()");
            this.beks = DriverManager.getConnection(this.qmj());
            kbr.axki.brq("[" + this.getClass().getSimpleName() + "] getConnection(): SQLite Connection active, Please ensure that you run closeConnection() when finished with this connection.");
        }
        catch (SQLException sQLException) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            sQLException.printStackTrace(new PrintStream(byteArrayOutputStream));
            String string2 = new String(byteArrayOutputStream.toByteArray());
            if (System.getProperty("org.sqlite.lib.path") != null) {
                nhv.aav(5, this.getClass().getName(), "openConnection() : System get property : " + System.getProperty("org.sqlite.lib.path").toString());
            }
            kbr.axki.bro(sQLException.getClass().getName() + ": " + sQLException.getMessage() + ". DB: " + this.qmj());
            kbr.axki.bro(sQLException.getClass().getName() + ": " + sQLException.getMessage() + ". Error Code: " + sQLException.getErrorCode());
            kbr.axki.bro(sQLException.getClass().getName() + ": " + sQLException.getMessage() + ". SQL State: " + sQLException.getSQLState());
            kbr.axki.bro(sQLException.getClass().getName() + ": " + sQLException.getMessage() + ". Stack Trace: " + string2);
            bl2 = true;
        }
        if (bl2) {
            kbr.axki.bro("[" + this.getClass().getName() + "] openConnection(): Loading SQLite DB Failed.");
            return false;
        }
        if (bl) {
            kbr.axki.brq("[" + this.getClass().getSimpleName() + "] openConnection(): Database doesnt exist, creating new one.");
            this.qml();
        }
        return true;
    }

    public boolean acc(String string, String string2) {
        if (string.isEmpty() || string2.isEmpty()) {
            kbr.axki.bro("[" + this.getClass().getName() + "] runQuery(): Either SQL or Table Name is empty");
            return false;
        }
        if (!this.bfp(string2)) {
            kbr.axki.bro("[" + this.getClass().getSimpleName() + "] runQuery(): Check Tables Failed. " + string2);
            return false;
        }
        this.bfp(string2);
        try {
            Statement statement = this.beks.createStatement();
            statement.executeUpdate(string);
            statement.close();
        }
        catch (Exception exception) {
            kbr.axki.bro(exception.getClass().getName() + ": " + exception.getMessage() + ". runQuery() Failed.");
            kbr.axki.bro("SQL String: " + string);
            return false;
        }
        return true;
    }

    public List bfo(String string) {
        return this.acd(string, "");
    }

    public List acd(String string, String string2) {
        if (string.isEmpty()) {
            return null;
        }
        if (!string2.isEmpty() && !this.bfp(string2)) {
            kbr.axki.bro("[" + this.getClass().getSimpleName() + "] queryForResult(): Check Tables Failed. " + string2);
            return null;
        }
        try {
            Statement statement = this.beks.createStatement();
            ResultSet resultSet = statement.executeQuery(string);
            if (resultSet == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            while (resultSet.next()) {
                ResultSetMetaData resultSetMetaData = resultSet.getMetaData();
                HashMap<String, String> hashMap = new HashMap<String, String>();
                for (int i = 1; i <= resultSetMetaData.getColumnCount(); ++i) {
                    hashMap.put(resultSetMetaData.getColumnName(i), resultSet.getString(i));
                }
                arrayList.add(hashMap);
            }
            statement.close();
            resultSet.close();
            return arrayList;
        }
        catch (SQLException sQLException) {
            kbr.axki.bro(sQLException.getClass().getName() + ": " + sQLException.getMessage() + ". queryForResult() Failed.");
            return null;
        }
    }

    public void qmi() {
        try {
            if (!this.beks.isClosed()) {
                this.beks.close();
                this.beks = null;
            }
        }
        catch (Exception exception) {
            kbr.axki.bro("[" + this.getClass().getName() + "] checkTablesExist(): Error closing connection, " + exception.getMessage());
        }
    }

    private boolean bfp(String string) {
        File file = new File(this.qmj().replace("jdbc:sqlite:", ""));
        if (string.isEmpty()) {
            return false;
        }
        if (!file.exists()) {
            try {
                if (this.beks != null && !this.beks.isClosed()) {
                    kbr.axki.brq("[" + this.getClass().getName() + "] checkTablesExist(): Database doesn't exist. Closing active connection and opening a new one to create database file.");
                    this.qmi();
                    this.qmh();
                }
            }
            catch (Exception exception) {
                kbr.axki.bro("[" + exception.getClass().getName() + "] checkTablesExist(): Connection check failed. " + exception.getMessage());
                return false;
            }
        }
        try {
            if (this.beks == null) {
                kbr.axki.bro("[" + this.getClass().getName() + "] checkTablesExist(): SQLite Connection is NULL!");
                return false;
            }
            DatabaseMetaData databaseMetaData = this.beks.getMetaData();
            ResultSet resultSet = databaseMetaData.getTables(null, null, string, null);
            if (!resultSet.next()) {
                this.qml();
            }
            resultSet.close();
        }
        catch (Exception exception) {
            // empty catch block
        }
        return true;
    }

    private String qmj() {
        return "jdbc:sqlite:" + new JFileChooser().getFileSystemView().getDefaultDirectory().toString() + "\\My Games\\RiseOfAgon\\" + this.dfe + "\\" + this.bekt;
    }

    private String qmk() {
        return new JFileChooser().getFileSystemView().getDefaultDirectory().toString() + "\\My Games\\RiseOfAgon\\" + this.dfe;
    }

    private void qml() {
        try {
            Statement statement = this.beks.createStatement();
            kbr.axki.brq("[" + this.getClass().getSimpleName() + "] getConnectionString(): Attempting Table Creations.");
            String string = lre.qmn();
            statement.executeUpdate(string);
            statement.close();
        }
        catch (Exception exception) {
            kbr.axki.bro(exception.getClass().getName() + ": " + exception.getMessage() + ". DB: " + this.qmj());
        }
    }

    public String bfq(String string) {
        return this.aas(string, false);
    }

    public String aas(String string, boolean bl) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("'");
        stringBuilder.append(string);
        stringBuilder.append("'");
        if (bl) {
            stringBuilder.append(", ");
        }
        return stringBuilder.toString();
    }
}

