// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.UpdateOptions;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.bson.Document;
import org.bson.conversions.Bson;
import spenefett.util.persistencenosql.SFMongoDB;

public final class rho {
    private static final String cmwe = "SFFactionSiegeStore";

    private rho() {
    }

    public static boolean aaa(String string, rhm rhm2) {
        String string2 = rhm.cjp(string);
        if (string2 == null || rhm2 == null) {
            return false;
        }
        try {
            Document document = new Document("$set", (Object)rhm2.aag(string.trim(), System.currentTimeMillis()));
            SFMongoDB.CONNECTION.getCollectionAsync("faction_sieges").aaa(Filters.eq((String)"_id", (Object)string2), (Bson)document, new UpdateOptions().upsert(true), new rhp(string2));
            return true;
        }
        catch (Throwable throwable) {
            nhv.aav(5, cmwe, "save(" + string2 + ") could not reach Mongo: " + String.valueOf(throwable));
            return false;
        }
    }

    public static void aaa(String string, ConcurrentLinkedQueue concurrentLinkedQueue, rhs rhs2) {
        if (concurrentLinkedQueue == null || rhs2 == null) {
            return;
        }
        String string2 = rhm.cjp(string);
        if (string2 == null) {
            concurrentLinkedQueue.add(rho.aaa(rhs2, new rhm(), false));
            return;
        }
        try {
            SFMongoDB.CONNECTION.getCollectionAsync("faction_sieges").aab(Filters.eq((String)"_id", (Object)string2), new rhq(string2, concurrentLinkedQueue, rhs2));
        }
        catch (Throwable throwable) {
            nhv.aav(5, cmwe, "load(" + string2 + ") could not reach Mongo: " + String.valueOf(throwable));
            concurrentLinkedQueue.add(rho.aaa(rhs2, new rhm(), false));
        }
    }

    static Runnable aaa(rhs rhs2, rhm rhm2, boolean bl) {
        return new rhr(rhs2, rhm2, bl);
    }
}

