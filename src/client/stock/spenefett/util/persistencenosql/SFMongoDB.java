// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util.persistencenosql;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public final class SFMongoDB
extends Enum {
    public static final /* enum */ SFMongoDB CONNECTION = new SFMongoDB("CONNECTION", 0);
    private static String bvqp;
    private static Properties bvqq;
    private String alhu = "localhost";
    private int bvqr = 27017;
    public static final String CLAN = "clan";
    public static final String DF_DB = "darkfall";
    private MongoClient bvqs = null;
    private MongoDatabase bvqt = null;
    private static final /* synthetic */ SFMongoDB[] bvqu;

    public static SFMongoDB[] values() {
        return (SFMongoDB[])bvqu.clone();
    }

    public static SFMongoDB valueOf(String string) {
        return Enum.valueOf(SFMongoDB.class, string);
    }

    private static String[] vtl() {
        return new String[]{System.getProperty("mongo.properties", ""), "mongo.properties", "dfdata/mongo.properties", "/roa/darkfall/bin/mongo.properties", "./Darkfall/Data/Dev/dfdata/mongo.properties"};
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFMongoDB() {
        void var2_-1;
        void var1_-1;
        try {
            this.swx();
            this.bvqs = MongoClients.create((String)("mongodb://" + this.alhu + ":" + this.bvqr));
            this.bvqt = this.bvqs.getDatabase(DF_DB);
        }
        catch (Exception exception) {
            nhv.brk("SFMongoDB ERR: " + exception.getMessage());
        }
    }

    private void swx() {
        if (bvqq == null) {
            bvqq = new Properties();
            String[] stringArray = SFMongoDB.vtl();
            for (int i = 0; i < stringArray.length; ++i) {
                if (stringArray[i] == null || stringArray[i].equals("") || !new File(stringArray[i]).isFile()) continue;
                bvqp = stringArray[i];
                break;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(bvqp);
                nhv.aav(3, "SFMongoDB", "getProperties() reading " + new File(bvqp).getAbsolutePath());
                bvqq.load(fileInputStream);
                if (bvqq.getProperty("URL") != null) {
                    this.alhu = bvqq.getProperty("URL");
                }
                if (bvqq.getProperty("PORT") != null) {
                    this.bvqr = Integer.valueOf(bvqq.getProperty("PORT"));
                }
            }
            catch (Exception exception) {
                nhv.aav(5, "SFMongoDB", "getProperties() Unable to load " + bvqp + " file from classpath." + String.valueOf(exception));
            }
        }
    }

    public ntg getCollectionAsync(String string) {
        return new ntg(this.getCollection(string));
    }

    public MongoDatabase getDFDatabase() {
        if (this.bvqt == null) {
            throw new RuntimeException();
        }
        return this.bvqt;
    }

    public MongoClient getClient() {
        if (this.bvqs == null) {
            throw new RuntimeException();
        }
        return this.bvqs;
    }

    public MongoCollection getCollection(String string) {
        return this.getDFDatabase().getCollection(string);
    }

    private static /* synthetic */ SFMongoDB[] swy() {
        return new SFMongoDB[]{CONNECTION};
    }

    static {
        bvqu = SFMongoDB.swy();
        bvqp = "";
    }
}

