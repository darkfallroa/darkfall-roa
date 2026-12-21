// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.mongodb.client.ListCollectionNamesIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Aggregates;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.IndexOptions;
import com.mongodb.client.model.Indexes;
import com.mongodb.client.model.Projections;
import com.mongodb.client.model.UpdateOptions;
import com.mongodb.client.model.Updates;
import java.math.BigDecimal;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.bson.BsonArray;
import org.bson.BsonBoolean;
import org.bson.BsonDateTime;
import org.bson.BsonDocument;
import org.bson.BsonDouble;
import org.bson.BsonInt32;
import org.bson.BsonInt64;
import org.bson.BsonNull;
import org.bson.BsonString;
import org.bson.BsonValue;
import org.bson.Document;
import org.bson.conversions.Bson;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.persistencenosql.SFMongoDB;

public class ana
extends cgf {
    private final boolean fie = true;
    private amz fgf = new amz();
    private UpdateOptions fif = new UpdateOptions().upsert(true).bypassDocumentValidation(Boolean.valueOf(true));
    private ntm fig = new ntm();
    private ntl fih = new anb(this);
    private ntl fii = new anc(this);
    private static final long clyy = 14L;
    private static boolean clyz = false;

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 513: {
                mak mak2 = (mak)sFMiddlewareMessage;
                maz maz2 = mak2.qqx()[0];
                switch (maz2.kkn()) {
                    case 1: {
                        this.aaa(mak2);
                        return;
                    }
                    case 2: {
                        this.aab(mak2);
                        return;
                    }
                    case 3: {
                        this.aac(mak2);
                        return;
                    }
                }
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 28673: {
                gbl gbl2 = (gbl)sFMessageBase;
                maz maz2 = gbl2.airq[0];
                switch (maz2.kkn()) {
                    case 4: {
                        this.aab(gbl2);
                        return;
                    }
                    case 5: {
                        this.aaa(gbl2);
                        return;
                    }
                    case 6: {
                        this.aad(gbl2);
                        return;
                    }
                    case 7: {
                        this.aac(gbl2);
                        return;
                    }
                    case 8: {
                        this.aae(gbl2);
                        return;
                    }
                }
                nhv.aav(5, "SFPersistenceMongoConversion", "receiveMessage() operation type " + maz2.kkn() + " not handled - no reply sent.");
                break;
            }
        }
    }

    public ntm bmm() {
        return this.fig;
    }

    private SFGUID aab(Document document) {
        return SFGUID.fromString(document.getString((Object)"_id"));
    }

    public List aam(SFGUID sFGUID, SFGUID sFGUID2) {
        ArrayList<SFGUID> arrayList = new ArrayList<SFGUID>();
        MongoDatabase mongoDatabase = SFMongoDB.CONNECTION.getDFDatabase();
        ListCollectionNamesIterable listCollectionNamesIterable = mongoDatabase.listCollectionNames();
        for (String string : listCollectionNamesIterable) {
            SFGUID[] sFGUIDArray;
            if (string.equals("stored_objects") || string.contains("character_") || string.contains("clan_inventory") || string.contains("glyph_data") || string.equals("instance_hosts")) continue;
            Document document = new Document();
            document.put("distinct", (Object)string);
            document.put("key", (Object)"_id");
            Document document2 = mongoDatabase.runCommand((Bson)document);
            for (SFGUID sFGUID3 : sFGUIDArray = this.fig.adq(document2.get((Object)"values"))) {
                if (sFGUID3 == null || sFGUID3.getGUID() < sFGUID.getGUID() || sFGUID3.getGUID() >= sFGUID2.getGUID()) continue;
                arrayList.add(sFGUID3);
            }
        }
        return arrayList;
    }

    private void aaa(mak mak2) {
        mba[] mbaArray = new mba[mak2.qqx().length];
        int n = 0;
        for (maz maz2 : mak2.qqx()) {
            mbb mbb2 = this.aha(maz2.bsf());
            mba mba2 = new mba();
            mba2.aac(mbb2);
            mba2.chy(maz2.kkn());
            int n2 = mbb2 == null ? 2 : 0;
            mba2.cib(n2);
            mba2.ahm(maz2.bsf());
            mbaArray[n++] = mba2;
        }
        mal mal2 = (mal)this.MessageDelegator.aaq(514, this.GUID, mak2.aej());
        mal2.aaa(mbaArray);
        mal2.dmf(mak2.qqw());
        this.MessageDelegator.aab(mal2);
    }

    private void aab(mak mak2) {
        mba[] mbaArray = new mba[mak2.qqx().length];
        int n = 0;
        for (maz maz2 : mak2.qqx()) {
            mba mba2 = new mba();
            mba2.cib(0);
            mba2.chy(maz2.kkn());
            mba2.ahm(maz2.bsf());
            mbaArray[n++] = mba2;
            try {
                this.aaa(maz2.qrv(), maz2.bsf());
            }
            catch (Exception exception) {
                nhv.aav(5, "SFPersistenceMongoConversion", "handleWriteStorageObject() Exception thrown: " + String.valueOf(exception));
                for (StackTraceElement stackTraceElement : exception.getStackTrace()) {
                    nhv.brk(stackTraceElement.toString());
                }
            }
        }
        mal mal2 = (mal)this.MessageDelegator.aaq(514, this.getGUID(), mak2.aej());
        mal2.aaa(mbaArray);
        mal2.dmf(mak2.qqw());
        this.MessageDelegator.aab(mal2);
    }

    private void aaa(gbl gbl2) {
        maz maz2 = gbl2.airq[0];
        if (maz2.qrw().equals("glyph_data")) {
            Object object;
            nhv.acv("SFPersistenceMongoConversion", "handleReadFromCollection() collecting glyph data");
            mba mba2 = new mba();
            String string = maz2.qrx();
            MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("glyph_data");
            Document document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)string)).first();
            mba2.ahm(maz2.bsf());
            mba2.bll(maz2.qrx());
            mba2.chy(maz2.kkn());
            if (document == null) {
                nhv.acv("SFPersistenceMongoConversion", "handleReadFromCollection() no document found for tileID: " + string);
                mba2.cib(2);
            } else {
                nhv.acv("SFPersistenceMongoConversion", "handleReadFromCollection() doc found, returning results");
                object = new mcb();
                ((mcb)object).ahwf = this.fig.adw(document.get((Object)"attributes"));
                mba2.cib(0);
                mba2.aac((mbb)object);
            }
            object = (gbm)this.MessageDelegator.aap(28674, this.GUID, gbl2.aej());
            ((gbm)object).airr = new mba[]{mba2};
            this.MessageDelegator.abc((SFMessageBase)object);
        } else if (maz2.qrw().equals("instance_hosts")) {
            Object object;
            mba mba3 = new mba();
            mba3.ahm(maz2.bsf());
            mba3.bll(maz2.qrx());
            mba3.chy(maz2.kkn());
            try {
                object = SFMongoDB.CONNECTION.getCollection("instance_hosts");
                ArrayList<qwk> arrayList = new ArrayList<qwk>();
                for (Document document : object.find()) {
                    if (document == null) continue;
                    arrayList.add(this.abn(document));
                }
                Object object2 = new qwl();
                object2.cjal = arrayList.toArray(new qwk[arrayList.size()]);
                mba3.cib(0);
                mba3.aac((mbb)object2);
            }
            catch (Exception exception) {
                nhv.aav(5, "SFPersistenceMongoConversion", "handleReadFromCollection() instance_hosts read failed: " + String.valueOf(exception));
                mba3.cib(10);
            }
            object = (gbm)this.MessageDelegator.aap(28674, this.GUID, gbl2.aej());
            object.airr = new mba[]{mba3};
            this.MessageDelegator.abc((SFMessageBase)object);
        } else if (maz2.qrw().equals("character_leases")) {
            Object object;
            mba mba4 = new mba();
            String string = maz2.qrx();
            mba4.ahm(maz2.bsf());
            mba4.bll(maz2.qrx());
            mba4.chy(maz2.kkn());
            try {
                object = SFMongoDB.CONNECTION.getCollection("character_leases");
                Document document = (Document)object.find(Filters.eq((String)"_id", (Object)string)).first();
                if (document == null) {
                    mba4.cib(2);
                } else {
                    qwj qwj2 = this.aaf(document, string);
                    mba4.cib(0);
                    mba4.aac(qwj2);
                }
            }
            catch (Exception exception) {
                nhv.aav(5, "SFPersistenceMongoConversion", "handleReadFromCollection() lease read failed for " + string + " - treating as no lease: " + String.valueOf(exception));
                mba4.cib(2);
            }
            object = (gbm)this.MessageDelegator.aap(28674, this.GUID, gbl2.aej());
            object.airr = new mba[]{mba4};
            this.MessageDelegator.abc((SFMessageBase)object);
        }
    }

    private qwj aaf(Document document, String string) {
        qwj qwj2 = new qwj();
        qwj2.dfe = this.aaa(document, "characterId", 0);
        if (qwj2.dfe <= 0) {
            try {
                qwj2.dfe = Integer.parseInt(string);
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFPersistenceMongoConversion", "readCharacterLease() lease _id is not a character id: " + string);
            }
        }
        qwj2.cjak = this.aaa(document, "satelliteId", "");
        qwj2.cjlp = this.aaa(document, "satelliteAddress", "");
        qwj2.cjlq = this.aaa(document, "matchId", "");
        qwj2.cjby = this.aaa(document, "slotIndex", -1);
        qwj2.cjlr = (float)this.aaa(document, "returnPositionX", 0.0);
        qwj2.cjls = (float)this.aaa(document, "returnPositionY", 0.0);
        qwj2.cjlt = (float)this.aaa(document, "returnPositionZ", 0.0);
        qwj2.cjlu = this.aaa(document, "returnLevelId", -1);
        qwj2.acio = this.aaa(document, "state", "ORPHANED");
        qwj2.cjlv = this.aaa(document, "heartbeatAt", 0L);
        qwj2.cjlw = this.aaa(document, "createdAt", 0L);
        return qwj2;
    }

    private qwk abn(Document document) {
        qwk qwk2 = new qwk();
        Object object = document.get((Object)"_id");
        qwk2.cjak = object instanceof String ? (String)object : this.aaa(document, "satelliteId", "");
        qwk2.cjlp = this.aaa(document, "satelliteAddress", "");
        qwk2.eyr = this.aaa(document, "tileId", "");
        qwk2.uac = this.aaa(document, "region", "");
        qwk2.cjlv = this.aaa(document, "heartbeatAt", 0L);
        qwk2.cjlx = this.aaa(document, "startedAt", 0L);
        qwk2.ckhm = this.aaa(document, "clockEpochMs", 0L);
        qwk2.cjly = this.aaa(document, "activeMatches", 0);
        qwk2.cjlz = this.aaa(document, "maxMatches", 0);
        Object object2 = document.get((Object)"ready");
        qwk2.ilc = object2 instanceof Boolean ? (Boolean)object2 : false;
        return qwk2;
    }

    private String aaa(Document document, String string, String string2) {
        Object object = document.get((Object)string);
        return object instanceof String ? (String)object : string2;
    }

    private int aaa(Document document, String string, int n) {
        Object object = document.get((Object)string);
        return object instanceof Number ? ((Number)object).intValue() : n;
    }

    private long aaa(Document document, String string, long l) {
        Object object = document.get((Object)string);
        return object instanceof Number ? ((Number)object).longValue() : l;
    }

    private double aaa(Document document, String string, double d) {
        Object object = document.get((Object)string);
        return object instanceof Number ? ((Number)object).doubleValue() : d;
    }

    private void aac(gbl gbl2) {
        Object object;
        maz maz2 = gbl2.airq[0];
        mba mba2 = new mba();
        mba2.ahm(maz2.bsf());
        mba2.chy(maz2.kkn());
        mba2.cib(0);
        if (!"character_leases".equals(maz2.qrw())) {
            nhv.aav(5, "SFPersistenceMongoConversion", "handleSweepStaleLeases() collection not handled: " + maz2.qrw());
            mba2.cib(2);
            this.aaa(gbl2, mba2);
            return;
        }
        long l = System.currentTimeMillis();
        long l2 = 0L;
        long l3 = 0L;
        long l4 = 0L;
        try {
            object = String.valueOf(maz2.qrx()).split(",");
            l2 = Long.parseLong(object[0].trim());
            l3 = Long.parseLong(object[1].trim());
            l4 = ((String[])object).length > 2 ? Long.parseLong(object[2].trim()) : l2;
        }
        catch (Exception exception) {
            nhv.aav(5, "SFPersistenceMongoConversion", "handleSweepStaleLeases() bad cutoffs '" + maz2.qrx() + "': " + String.valueOf(exception));
            mba2.cib(2);
            this.aaa(gbl2, mba2);
            return;
        }
        object = new ArrayList();
        ArrayList<String> arrayList = new ArrayList<String>();
        ArrayList<Long> arrayList2 = new ArrayList<Long>();
        try {
            int n;
            Object object2;
            String string;
            MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("character_leases");
            for (Document document : mongoCollection.find()) {
                long l5;
                long l6;
                string = document.getString((Object)"_id");
                if (string == null) continue;
                object2 = this.aaa(document, "state", "ORPHANED");
                long l7 = this.aaa(document, "heartbeatAt", 0L);
                long l8 = l7 > (l6 = this.aaa(document, "createdAt", 0L)) ? l7 : l6;
                boolean bl = "ENTERING".equals(object2);
                boolean bl2 = bl || "INSIDE".equals(object2);
                long l9 = l5 = bl ? l4 : l2;
                if (bl2 && l8 < l5) {
                    object.add(string);
                    arrayList2.add(new Long(l5));
                    continue;
                }
                if (bl2 || l8 >= l3) continue;
                arrayList.add(string);
            }
            for (n = 0; n < object.size(); ++n) {
                Document document;
                document = new Document();
                string = new Document("state", (Object)"ORPHANED");
                string.append("heartbeatAt", (Object)new Long(l));
                document.append("$set", (Object)string);
                object2 = n < arrayList2.size() ? (Long)arrayList2.get(n) : new Long(l2);
                mongoCollection.updateOne(Filters.and((Bson[])new Bson[]{Filters.eq((String)"_id", (Object)((String)object.get(n))), Filters.lt((String)"heartbeatAt", (Object)object2)}), (Bson)document);
                nhv.aav(3, "SFPersistenceMongoConversion", "handleSweepStaleLeases() character " + (String)object.get(n) + " held a lease with no heartbeat since the cutoff - marked ORPHANED; the character can log in on live again.");
            }
            for (n = 0; n < arrayList.size(); ++n) {
                mongoCollection.deleteOne(Filters.eq((String)"_id", (Object)((String)arrayList.get(n))));
                nhv.aav(3, "SFPersistenceMongoConversion", "handleSweepStaleLeases() removed the long-finished lease for character " + (String)arrayList.get(n) + ".");
            }
        }
        catch (Exception exception) {
            nhv.aav(5, "SFPersistenceMongoConversion", "handleSweepStaleLeases() Exception thrown: " + String.valueOf(exception));
            mba2.cib(2);
        }
        mba2.bll(object.size() + "," + arrayList.size());
        this.aaa(gbl2, mba2);
    }

    private void aae(gbl gbl2) {
        maz maz2 = gbl2.airq[0];
        mba mba2 = new mba();
        mba2.ahm(maz2.bsf());
        mba2.chy(maz2.kkn());
        mba2.cib(0);
        StringBuilder stringBuilder = new StringBuilder();
        try {
            MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("character_leases");
            for (Document document : mongoCollection.find(Filters.in((String)"state", (Object[])new String[]{"ENTERING", "INSIDE"})).projection(Projections.include((String[])new String[]{"characterId"}))) {
                int n = this.aaa(document, "characterId", 0);
                if (n <= 0) {
                    Object object = document.get((Object)"_id");
                    try {
                        n = Integer.parseInt(String.valueOf(object));
                    }
                    catch (NumberFormatException numberFormatException) {
                        continue;
                    }
                }
                if (n <= 0) continue;
                if (stringBuilder.length() > 0) {
                    stringBuilder.append(',');
                }
                stringBuilder.append(n);
            }
        }
        catch (Exception exception) {
            nhv.aav(5, "SFPersistenceMongoConversion", "handleListActiveLeases() failed: " + String.valueOf(exception));
            mba2.cib(2);
        }
        mba2.bll(stringBuilder.toString());
        this.aaa(gbl2, mba2);
    }

    private void aaa(gbl gbl2, mba mba2) {
        gbm gbm2 = (gbm)this.MessageDelegator.aap(28674, this.GUID, gbl2.aej());
        gbm2.airr = new mba[]{mba2};
        this.MessageDelegator.abc(gbm2);
    }

    private void aad(gbl gbl2) {
        maz maz2 = gbl2.airq[0];
        try {
            if (maz2.qrw().equals("character_leases")) {
                MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("character_leases");
                mongoCollection.deleteOne(Filters.eq((String)"_id", (Object)maz2.qrx()));
            } else if (maz2.qrw().equals("instance_hosts")) {
                MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("instance_hosts");
                mongoCollection.deleteOne(Filters.eq((String)"_id", (Object)maz2.qrx()));
            } else {
                nhv.aav(5, "SFPersistenceMongoConversion", "handleDeleteFromCollection() collection not handled: " + maz2.qrw());
            }
        }
        catch (Exception exception) {
            nhv.aav(5, "SFPersistenceMongoConversion", "handleDeleteFromCollection() delete failed for " + maz2.qrx() + " in " + maz2.qrw() + " (janitor will retry): " + String.valueOf(exception));
        }
    }

    private void aab(gbl gbl2) {
        maz maz2 = gbl2.airq[0];
        if (maz2.qrw().equals("character_use_skills")) {
            this.aaa((mck)maz2.qrv(), maz2.bsf());
        } else if (maz2.qrw().equals("character_leases")) {
            boolean bl = this.aaa((qwj)maz2.qrv(), maz2.qrx());
            mba mba2 = new mba();
            mba2.chy(4);
            mba2.ahm(maz2.bsf());
            mba2.bll(maz2.qrx());
            mba2.cib(bl ? 0 : 2);
            this.aaa(gbl2, mba2);
        } else if (maz2.qrw().equals("instance_hosts")) {
            this.aaa((qwk)maz2.qrv(), maz2.qrx());
        } else if (maz2.qrw().equals("glyph_data")) {
            this.aaa((mcb)maz2.qrv(), maz2.qrx());
        }
    }

    private void aac(mak mak2) {
        mba[] mbaArray = new mba[mak2.qqx().length];
        int n = 0;
        for (maz maz2 : mak2.qqx()) {
            mba mba2 = this.fgf.agy(maz2.bsf());
            mba2.ahm(maz2.bsf());
            mba2.chy(maz2.kkn());
            mbaArray[n++] = mba2;
        }
        mal mal2 = (mal)this.MessageDelegator.aaq(514, this.GUID, mak2.aej());
        mal2.aaa(mbaArray);
        mal2.dmf(mak2.qqw());
        this.MessageDelegator.aab(mal2);
    }

    public List agz(SFGUID sFGUID) {
        switch (sFGUID.getNodeID()) {
            case 55: {
                return this.aaa("remote_character_backpack", sFGUID);
            }
            case 56: {
                return this.aaa("remote_character_bank", sFGUID);
            }
            case 71: {
                return this.aaa("remote_character_bank2", sFGUID);
            }
            case 57: {
                return this.aaa("remote_clan_vault", sFGUID);
            }
            case 58: {
                return this.aaa("remote_clan_vault2", sFGUID);
            }
            case 59: {
                return this.aaa("remote_clan_vault3", sFGUID);
            }
            case 69: {
                return this.aaa("remote_local_storage", sFGUID);
            }
        }
        return null;
    }

    public mbb aha(SFGUID sFGUID) {
        switch (sFGUID.getNodeID()) {
            case 72: {
                MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("alliance");
                String string = sFGUID.toString();
                Document document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)string)).first();
                if (document == null) {
                    return null;
                }
                return this.aaa(document, string);
            }
            case 52: {
                MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("clan");
                String string = sFGUID.toString();
                Document document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)string)).first();
                if (document == null) {
                    return null;
                }
                return this.aab(document, string);
            }
            case 51: {
                MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("clan_kos");
                String string = sFGUID.toString();
                Document document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)string)).first();
                if (document != null) {
                    return this.aac(document);
                }
                mongoCollection = SFMongoDB.CONNECTION.getCollection("clan_politics");
                document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)(string = sFGUID.toString()))).first();
                if (document != null) {
                    return this.aad(document);
                }
                mongoCollection = SFMongoDB.CONNECTION.getCollection("clan_player_politics");
                document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)(string = sFGUID.toString()))).first();
                if (document == null) break;
                return this.aae(document);
            }
            case 57: {
                return this.aab("remote_clan_vault", sFGUID);
            }
            case 58: {
                return this.aab("remote_clan_vault2", sFGUID);
            }
            case 59: {
                return this.aab("remote_clan_vault3", sFGUID);
            }
            case 55: {
                return this.aab("remote_character_backpack", sFGUID);
            }
            case 56: {
                return this.aab("remote_character_bank", sFGUID);
            }
            case 71: {
                return this.aab("remote_character_bank2", sFGUID);
            }
            case 69: {
                return this.aab("remote_local_storage", sFGUID);
            }
            case 70: {
                MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("clan_conquest_newest");
                String string = sFGUID.toString();
                Document document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)string)).first();
                if (document == null) {
                    return null;
                }
                return this.aaf(document);
            }
            case 50: {
                MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("pso");
                String string = sFGUID.toString();
                Document document = (Document)mongoCollection.aggregate(Arrays.asList(Aggregates.match((Bson)Filters.eq((String)"_id", (Object)string)), Aggregates.lookup((String)"character_annotations", (String)"object_space", (String)"object_space", (String)"annotations"))).first();
                if (document == null) {
                    return null;
                }
                return this.aac(document, string);
            }
            case 54: {
                MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("character_data");
                String string = sFGUID.toString();
                Document document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)string)).first();
                if (document == null) {
                    return null;
                }
                return this.aad(document, string);
            }
            case 64: {
                MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("pso_titles");
                String string = sFGUID.toString();
                Document document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)string)).first();
                if (document == null) {
                    return null;
                }
                return this.aag(document);
            }
            case 66: {
                MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("village");
                String string = sFGUID.toString();
                Document document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)string)).first();
                if (document == null) {
                    return null;
                }
                return this.aai(document);
            }
            case 67: {
                MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("fortress_system");
                String string = sFGUID.toString();
                Document document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)string)).first();
                if (document == null) {
                    return null;
                }
                return this.aaj(document);
            }
            case 62: {
                MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("spawnable_object_container");
                String string = sFGUID.toString();
                Document document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)string)).first();
                if (document == null) {
                    return null;
                }
                return this.aak(document);
            }
            case 63: {
                MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("reimbursed");
                String string = sFGUID.toString();
                Document document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)string)).first();
                if (document == null) {
                    return null;
                }
                return this.aah(document);
            }
            case 65: {
                MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("skill_extension_container");
                String string = sFGUID.toString();
                Document document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)string)).first();
                if (document == null) {
                    return null;
                }
                return this.aal(document);
            }
            case 68: {
                MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("local_storage");
                String string = sFGUID.toString();
                Document document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)string)).first();
                if (document == null) {
                    return null;
                }
                return this.aam(document);
            }
            case 53: {
                MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("cities");
                String string = sFGUID.toString();
                Document document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)string)).first();
                if (document == null) {
                    return null;
                }
                return this.aan(document);
            }
            case 73: {
                MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("obelisk_data");
                String string = sFGUID.toString();
                Document document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)string)).first();
                if (document == null) {
                    return null;
                }
                return this.fig.abl(document);
            }
            default: {
                nhv.aav(5, "SFPersistenceMongoConversion", "storageObjectFromMongo() StorageObject not listed with NodeID: " + sFGUID.getNodeID() + " FIX ME!");
                return null;
            }
        }
        return null;
    }

    private mbw aac(Document document) {
        mbw mbw2 = new mbw();
        mbw2.bjcm = this.fig.adq(document.get((Object)"player_kos_list"));
        mbw2.agfu = ((Number)document.get((Object)"guard_tower_kos_policy")).intValue();
        mbw2.esz = this.fig.buo(document.getString((Object)"clan_guid"));
        return mbw2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private List aaa(String string, SFGUID sFGUID) {
        MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection(string);
        MongoCursor mongoCursor = mongoCollection.find(Filters.eq((String)"object_space", (Object)sFGUID.getObjectSpaceGUID())).iterator();
        if (mongoCursor == null) {
            return null;
        }
        ArrayList arrayList = ner.rzj();
        try {
            while (mongoCursor.hasNext()) {
                Document document = (Document)mongoCursor.next();
                arrayList.add(this.fig.aaw(document));
            }
        }
        finally {
            mongoCursor.close();
        }
        return arrayList;
    }

    private mcc aab(String string, SFGUID sFGUID) {
        String string2;
        MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection(string);
        Document document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)(string2 = sFGUID.toString()))).first();
        if (document == null) {
            return null;
        }
        return this.fig.aaw(document);
    }

    private mbd aaa(Document document, String string) {
        Document document2;
        mbd mbd2 = new mbd();
        mbd2.akv(SFGUID.fromString(document.getString((Object)"alliance_guid")));
        mbd2.ajo(document.getString((Object)"alliance_name"));
        mbd2.blr(SFGUID.fromString(document.getString((Object)"executor_guid")));
        MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("alliance_inventory_tree_1");
        document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)string)).first();
        if (document != null) {
            if (document.containsKey((Object)"inventory_tree1")) {
                document2 = (Document)document.get((Object)"inventory_tree");
                mbd2.aae(this.fig.aaw(document2));
            } else {
                mbd2.aae(null);
            }
        }
        if ((document = (Document)(mongoCollection = SFMongoDB.CONNECTION.getCollection("alliance_inventory_tree_2")).find(Filters.eq((String)"_id", (Object)string)).first()) != null) {
            if (document.containsKey((Object)"inventory_tree2")) {
                document2 = (Document)document.get((Object)"inventory_tree2");
                mbd2.aae(this.fig.aaw(document2));
            } else {
                mbd2.aae(null);
            }
        }
        if ((document = (Document)(mongoCollection = SFMongoDB.CONNECTION.getCollection("alliance_inventory_tree_3")).find(Filters.eq((String)"_id", (Object)string)).first()) != null) {
            if (document.containsKey((Object)"inventory_tree3")) {
                document2 = (Document)document.get((Object)"inventory_tree3");
                mbd2.aae(this.fig.aaw(document2));
            } else {
                mbd2.aae(null);
            }
        }
        return mbd2;
    }

    private mbq aab(Document document, String string) {
        Document document2;
        MongoCollection mongoCollection;
        mbq mbq2 = new mbq();
        mbq2.esz = SFGUID.fromString(document.getString((Object)"clan_guid"));
        mbq2.fjk = document.getString((Object)"clan_name");
        mbq2.ldn = this.fig.ado(document.get((Object)"calendar_ids"));
        mbq2.ldq = ((Number)document.get((Object)"challenge_id")).longValue();
        mbq2.ldo = this.fig.buo(document.getString((Object)"clan_founder_guid"));
        mbq2.ldm = this.fig.ado(document.get((Object)"forum_ids"));
        mbq2.bjbt = this.fig.adq(document.get((Object)"player_ban_list"));
        if (document.containsKey((Object)"invulnerable_start_time")) {
            mbq2.lat = ((Number)document.get((Object)"invulnerable_start_time")).intValue();
        }
        mbq2.lau = document.containsKey((Object)"active_start_time") ? ((Number)document.get((Object)"active_start_time")).intValue() : (mbq2.lat + 16) % 24;
        if (mbq2.lat == mbq2.lau) {
            mbq2.lau = (mbq2.lat + 16) % 24;
        }
        if (document.containsKey((Object)"last_invulnerable_change")) {
            mbq2.lds = ((Number)document.get((Object)"last_invulnerable_change")).longValue();
        }
        if (document.containsKey((Object)"alliance_guid")) {
            mbq2.ldr = SFGUID.fromString(document.getString((Object)"alliance_guid"));
        }
        if (document.containsKey((Object)"alliance_name")) {
            mbq2.hna = document.getString((Object)"alliance_name");
        }
        if (document.containsKey((Object)"lawless_territories")) {
            mbq2.bjbz = document.getBoolean((Object)"lawless_territories");
        }
        if (document.containsKey((Object)"glyph_usage_cost")) {
            mbq2.maa = document.getInteger((Object)"glyph_usage_cost");
        }
        if (document.containsKey((Object)"holding_policy_city_guids")) {
            mbq2.cglk = this.fig.adq(document.get((Object)"holding_policy_city_guids"));
            mbq2.cgll = this.fig.ado(document.get((Object)"holding_policy_bank_policies"));
            mbq2.cglm = this.fig.ado(document.get((Object)"holding_policy_guard_tower_policies"));
        }
        if (document.containsKey((Object)"rank_default_role_bitmasks")) {
            mbq2.cewd = this.fig.ado(document.get((Object)"rank_default_role_bitmasks"));
        }
        if ((document = (Document)(mongoCollection = SFMongoDB.CONNECTION.getCollection("clan_inventory_tree_1")).find(Filters.eq((String)"_id", (Object)string)).first()) != null) {
            if (document.containsKey((Object)"inventory_tree")) {
                document2 = (Document)document.get((Object)"inventory_tree");
                mbq2.bjbu = this.fig.aaw(document2);
            } else {
                mbq2.bjbu = null;
            }
        }
        if ((document = (Document)(mongoCollection = SFMongoDB.CONNECTION.getCollection("clan_inventory_tree_2")).find(Filters.eq((String)"_id", (Object)string)).first()) != null) {
            if (document.containsKey((Object)"inventory_tree2")) {
                document2 = (Document)document.get((Object)"inventory_tree2");
                mbq2.bjbv = this.fig.aaw(document2);
            } else {
                mbq2.bjbv = null;
            }
        }
        if ((document = (Document)(mongoCollection = SFMongoDB.CONNECTION.getCollection("clan_inventory_tree_3")).find(Filters.eq((String)"_id", (Object)string)).first()) != null) {
            if (document.containsKey((Object)"inventory_tree3")) {
                document2 = (Document)document.get((Object)"inventory_tree3");
                mbq2.bjbw = this.fig.aaw(document2);
            } else {
                mbq2.bjbw = null;
            }
        }
        return mbq2;
    }

    private mby aad(Document document) {
        mby mby2 = new mby();
        mby2.bjcn = this.fig.adq(document.get((Object)"this_clan_politics_guid"));
        mby2.bjco = this.fig.adk(document.get((Object)"this_clan_affiliation"));
        mby2.bjcp = this.fig.adq(document.get((Object)"other_clan_politics_guid"));
        mby2.bjcq = this.fig.adk(document.get((Object)"other_clan_affiliation"));
        mby2.bjcr = this.fig.adq(document.get((Object)"this_clan_treaty_guid"));
        mby2.bjcs = this.fig.adm(document.get((Object)"this_clan_treaty_time"));
        mby2.bjct = this.fig.adq(document.get((Object)"other_clan_treaty_guid"));
        mby2.bjcu = this.fig.adm(document.get((Object)"other_clan_treaty_time"));
        mby2.mbu = ((Number)document.get((Object)"last_war_declaration")).doubleValue();
        mby2.mbv = ((Number)document.get((Object)"last_declaration_time")).doubleValue();
        mby2.esz = this.fig.buo(document.getString((Object)"clan_guid"));
        return mby2;
    }

    private mbx aae(Document document) {
        mbx mbx2 = new mbx();
        mbx2.agqe = this.fig.adq(document.get((Object)"player_bind_allow_list"));
        mbx2.esz = this.fig.buo(document.getString((Object)"clan_guid"));
        return mbx2;
    }

    private mbu aaf(Document document) {
        mbu mbu2 = new mbu();
        mbu2.esz = this.fig.buo(document.getString((Object)"clan_guid"));
        mbu2.bjch = this.fig.adr(document.get((Object)"active_challenges"));
        mbu2.bjci = ((Number)document.get((Object)"attack_challenge_cool_down")).doubleValue();
        mbu2.bjcj = ((Number)document.get((Object)"defense_challenge_cool_down")).doubleValue();
        mbu2.bjck = this.fig.adq(document.get((Object)"city_grace_periods_city_guids"));
        mbu2.bjcl = this.fig.adm(document.get((Object)"city_grace_periods_timers"));
        mbu2.ahdc = ((Number)document.get((Object)"shard_activation_wait_time")).doubleValue();
        return mbu2;
    }

    private mcw aac(Document document, String string) {
        Object object;
        Iterator iterator;
        Object object2;
        Object object3;
        Object object4;
        mcw mcw2 = new mcw();
        if (document.containsKey((Object)"player_first_name")) {
            mcw2.acw(document.getString((Object)"player_first_name"));
        }
        if (document.containsKey((Object)"player_last_name")) {
            mcw2.acx(document.getString((Object)"player_last_name"));
        }
        if (document.containsKey((Object)"alignment")) {
            mcw2.afb(((Number)document.get((Object)"alignment")).intValue());
        }
        if (document.containsKey((Object)"timestamp_last_alignment_loss")) {
            mcw2.aaa(((Number)document.get((Object)"timestamp_last_alignment_loss")).longValue());
        }
        if (document.containsKey((Object)"timestamp_last_alignment_gain")) {
            mcw2.aab(((Number)document.get((Object)"timestamp_last_alignment_gain")).longValue());
        }
        if (document.containsKey((Object)"timestamp_last_kill_count_change")) {
            mcw2.aab(((Number)document.get((Object)"timestamp_last_kill_count_change")).longValue());
        }
        if (document.containsKey((Object)"kill_count")) {
            mcw2.age(((Number)document.get((Object)"kill_count")).intValue());
        }
        if (document.containsKey((Object)"messages_received")) {
            mcw2.agr(((Number)document.get((Object)"messages_received")).intValue());
        }
        if (document.containsKey((Object)"character_resource_type")) {
            mcw2.agj(((Number)document.get((Object)"character_resource_type")).intValue());
        }
        if (document.containsKey((Object)"next_inventory_persistent_id")) {
            mcw2.ago(((Number)document.get((Object)"next_inventory_persistent_id")).intValue());
        }
        if (document.containsKey((Object)"next_bank_persistent_id")) {
            mcw2.agp(((Number)document.get((Object)"next_bank_persistent_id")).intValue());
        }
        if (document.containsKey((Object)"pvp_flag")) {
            mcw2.ave(((Number)document.get((Object)"pvp_flag")).intValue());
        }
        if (document.containsKey((Object)"clan_info") && (object4 = (Document)document.get((Object)"clan_info")).containsKey((Object)"clan_guid")) {
            mcw2.ahp(SFGUID.fromString(object4.getString((Object)"clan_guid")));
            mcw2.acy(object4.getString((Object)"clan_name"));
            mcw2.dml(((Number)object4.get((Object)"clan_access_level_type")).intValue());
            if (!object4.containsKey((Object)"clan_roles")) {
                object3 = SFClanAccessLevelType.getValueByOrdinal(mcw2.ava());
                object2 = SFClanRole.getDefaultAccess((SFClanAccessLevelType)((Object)object3));
                mcw2.avd(SFClanRole.encode((EnumSet)object2));
            } else {
                object3 = (ArrayList)object4.get((Object)"clan_roles");
                int n = 0;
                iterator = ((ArrayList)object3).iterator();
                while (iterator.hasNext()) {
                    object = iterator.next();
                    try {
                        n |= 1 << SFClanRole.valueOf((String)object).ordinal();
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        nhv.acv("SFPersistenceMongoConversion", "readPSO() Unknown persisted clan role '" + String.valueOf(object) + "', skipping");
                    }
                }
                mcw2.avd(n);
            }
            if (object4.containsKey((Object)"clan_created_time")) {
                mcw2.aag(((Number)object4.get((Object)"clan_created_time")).longValue());
            } else {
                mcw2.aag(0L);
            }
        }
        if (document.containsKey((Object)"spawn_info")) {
            object4 = this.fig.abk((Document)document.get((Object)"spawn_info"));
            mcw2.aaa((mcl)object4);
        }
        if (document.containsKey((Object)"chat_ignores")) {
            mcw2.aaa(this.fig.adj(document.get((Object)"chat_ignores")));
        }
        if ((object4 = (ArrayList)document.get((Object)"annotations")) != null && !((ArrayList)object4).isEmpty()) {
            object3 = (Document)((ArrayList)object4).get(0);
            mcw2.aaa(this.fig.adi(object3.get((Object)"annotations")));
        }
        if (document.containsKey((Object)"active_quests")) {
            mcw2.aab(this.fig.adh(document.get((Object)"active_quests")));
        }
        if (document.containsKey((Object)"solved_quests")) {
            mcw2.act(this.fig.ado(document.get((Object)"solved_quests")));
        }
        if (document.containsKey((Object)"canceled_quests")) {
            mcw2.aab(this.fig.adg(document.get((Object)"canceled_quests")));
        }
        if (document.containsKey((Object)"failed_quests")) {
            mcw2.aac(this.fig.adg(document.get((Object)"failed_quests")));
        }
        if (document.containsKey((Object)"last_quest_solved")) {
            mcw2.dmm(((Number)document.get((Object)"last_quest_solved")).intValue());
        }
        if (document.containsKey((Object)"rumour_points")) {
            mcw2.ajq(((Number)document.get((Object)"rumour_points")).intValue());
        }
        if (document.containsKey((Object)"ignore_player_list")) {
            mcw2.aax(this.fig.adq(document.get((Object)"ignore_player_list")));
        }
        if (document.containsKey((Object)"prefix_title")) {
            mcw2.agd(((Number)document.get((Object)"prefix_title")).intValue());
        }
        if (document.containsKey((Object)"suffix_title")) {
            mcw2.agg(((Number)document.get((Object)"suffix_title")).intValue());
        }
        object3 = ner.rzj();
        if (document.containsKey((Object)"available_titles") && (object2 = (List)document.get((Object)"available_titles")) != null && object2.size() > 0) {
            if (object2.get(0) instanceof Boolean) {
                for (int i = 0; i < object2.size(); ++i) {
                    object = (Boolean)object2.get(i);
                    if (!((Boolean)object).booleanValue()) continue;
                    object3.add(i);
                }
            } else {
                iterator = object2.iterator();
                while (iterator.hasNext()) {
                    object = iterator.next();
                    Integer n = (Integer)object;
                    if (object3.contains(n)) continue;
                    object3.add((Integer)object);
                }
            }
        }
        object2 = new int[object3.size()];
        for (int i = 0; i < object3.size(); ++i) {
            object2[i] = (Integer)object3.get(i);
        }
        mcw2.aab((int[])object2);
        return mcw2;
    }

    private mbe aad(Document document, String string) {
        MongoCollection mongoCollection;
        Object object;
        mbe mbe2 = new mbe();
        if (document == null) {
            return mbe2;
        }
        Document document2 = this.cih(string);
        if (document2 != null) {
            this.aaa(document, document2);
        }
        if (document.containsKey((Object)"delete_remote_items")) {
            mbe2.bjbb = document.getBoolean((Object)"delete_remote_items");
        }
        if (document.containsKey((Object)"character_id")) {
            mbe2.dfe = ((Number)document.get((Object)"character_id")).intValue();
        }
        if (document.containsKey((Object)"features")) {
            mbe2.bjbc = this.fig.adv(document.get((Object)"features"));
        }
        if (document.containsKey((Object)"attributes")) {
            mbe2.caq = this.fig.adw(document.get((Object)"attributes"));
        }
        if (document.containsKey((Object)"skills")) {
            mbe2.ajdd = this.fig.aaz((Document)document.get((Object)"skills"));
        }
        mbe2.bjbd = document.containsKey((Object)"skill_research") ? this.fig.adx(document.get((Object)"skill_research")) : new mbh[0];
        if (document.containsKey((Object)"last_save")) {
            mbe2.bjaz = ((Number)document.get((Object)"last_save")).longValue();
        }
        if (document.containsKey((Object)"offline_ticks")) {
            mbe2.bjba = ((Number)document.get((Object)"offline_ticks")).intValue();
        }
        if (document.containsKey((Object)"number_of_starting_weapon_slots")) {
            mbe2.bjbh = ((Number)document.get((Object)"number_of_starting_weapon_slots")).intValue();
        }
        if (document.containsKey((Object)"global_currency")) {
            mbe2.bjbi = document.get((Object)"global_currency").toString();
        }
        if (document.containsKey((Object)"active_skins")) {
            mbe2.bjbj = this.fig.ado(document.get((Object)"active_skins"));
        }
        if (document.containsKey((Object)"unlocked_recipes")) {
            mbe2.bjbk = this.fig.ado(document.get((Object)"unlocked_recipes"));
        }
        if (document.containsKey((Object)"recipe_tier_floor_skills")) {
            mbe2.ckmh = this.fig.ado(document.get((Object)"recipe_tier_floor_skills"));
            mbe2.ckmi = this.fig.ado(document.get((Object)"recipe_tier_floor_tiers"));
            mbe2.tzm = true;
        }
        if (document.containsKey((Object)"weapon_ability_merged")) {
            mbe2.cfwy = ((Number)document.get((Object)"weapon_ability_merged")).intValue();
        }
        if (document.containsKey((Object)"skin_color")) {
            mbe2.gsy = this.fig.bup(document.getString((Object)"skin_color"));
        }
        if (document.containsKey((Object)"hair_color")) {
            mbe2.gsx = this.fig.bup(document.getString((Object)"hair_color"));
        }
        if ((object = document.get((Object)"declared_holding_guid")) instanceof String && ((String)object).length() > 0) {
            mbe2.bbgd = SFGUID.fromString((String)object);
        }
        if ((document = (Document)(mongoCollection = SFMongoDB.CONNECTION.getCollection("character_backpack")).find(Filters.eq((String)"_id", (Object)string)).first()) != null && document.containsKey((Object)"inventory_item_tree")) {
            mbe2.bjbe = this.fig.aaw((Document)document.get((Object)"inventory_item_tree"));
        }
        if ((document = (Document)(mongoCollection = SFMongoDB.CONNECTION.getCollection("character_bank")).find(Filters.eq((String)"_id", (Object)string)).first()) != null && document.containsKey((Object)"bank_item_tree")) {
            mbe2.bjbf = this.fig.aaw((Document)document.get((Object)"bank_item_tree"));
        }
        if ((document = (Document)(mongoCollection = SFMongoDB.CONNECTION.getCollection("character_bank2")).find(Filters.eq((String)"_id", (Object)string)).first()) != null && document.containsKey((Object)"bank_item_tree")) {
            mbe2.bjbg = this.fig.aaw((Document)document.get((Object)"bank_item_tree"));
        }
        if (document2 != null) {
            mbe2.bjbe = this.aag(document2, "inventory_item_tree");
            mbe2.bjbf = this.aag(document2, "bank_item_tree");
            mbe2.bjbg = this.aag(document2, "bank2_item_tree");
            nhv.aav(3, "SFPersistenceMongoConversion", "readCharacterData() " + string + " loaded with this instance's own items and gold (saved " + String.valueOf(document2.get((Object)"saved_at")) + ").");
        }
        if ((document = (Document)(mongoCollection = SFMongoDB.CONNECTION.getCollection("character_unclaimed_rewards")).find(Filters.eq((String)"_id", (Object)string)).first()) != null && document.containsKey((Object)"items")) {
            mbe2.aab(this.fig.aei(document.get((Object)"items")));
        }
        return mbe2;
    }

    private Document cih(String string) {
        if (!rej.abd(nju.cjmg, nju.cyjy)) {
            return null;
        }
        try {
            return (Document)SFMongoDB.CONNECTION.getCollection("character_instance_items").find(Filters.eq((String)"_id", (Object)string)).first();
        }
        catch (Exception exception) {
            nhv.aav(5, "SFPersistenceMongoConversion", "readInstanceItems() could not read the instance items for " + string + " - loading the home cluster's items: " + String.valueOf(exception));
            return null;
        }
    }

    private mcc aag(Document document, String string) {
        Object object = document.get((Object)string);
        if (!(object instanceof Document)) {
            return null;
        }
        return this.fig.aaw((Document)object);
    }

    private void aaa(Document document, Document document2) {
        Object object;
        Object object2 = document2.get((Object)"global_currency");
        if (object2 != null) {
            document.put("global_currency", (Object)object2.toString());
        }
        if ((object = document2.get((Object)"currency_attribute")) == null || !(document.get((Object)"attributes") instanceof List)) {
            return;
        }
        List list = (List)document.get((Object)"attributes");
        for (Object e : list) {
            Object object3;
            if (!(e instanceof Document) || !((object3 = ((Document)e).get((Object)"type")) instanceof Number) || ((Number)object3).intValue() != 4096) continue;
            ((Document)e).put("value", (Object)object.toString());
            return;
        }
        Document document3 = new Document("type", (Object)4096);
        document3.put("value", (Object)object.toString());
        list.add(document3);
    }

    private mcv aag(Document document) {
        mcv mcv2 = new mcv();
        if (document.containsKey((Object)"achievements")) {
            mcv2.aby(this.fig.ado(document.get((Object)"achievements")));
        }
        mcv2.crt(((Number)document.get((Object)"active_achievement")).intValue());
        mcv2.aap(((Number)document.get((Object)"last_time_achievement_change")).longValue());
        mcv2.aah(((Number)document.get((Object)"last_time_player_was_online")).longValue());
        return mcv2;
    }

    private mbb aah(Document document) {
        if (document.containsKey((Object)"inventory_item")) {
            return this.fig.aaw((Document)document.get((Object)"inventory_item"));
        }
        if (document.containsKey((Object)"remote_char_data")) {
            mch mch2 = new mch();
            mch2.fun = this.fig.adu(document.get((Object)"remote_char_data"));
            return mch2;
        }
        return null;
    }

    private mct aai(Document document) {
        if (document == null) {
            return null;
        }
        mct mct2 = new mct();
        mct2.bjds = this.fig.aba((Document)document.get((Object)"village"));
        mct2.fid = SFGUID.fromString(document.getString((Object)"persistence_guid"));
        return mct2;
    }

    private mbz aaj(Document document) {
        mbz mbz2 = new mbz();
        mbz2.fid = SFGUID.fromString(document.getString((Object)"persistence_guid"));
        if (document.containsKey((Object)"fortress_system_persistence")) {
            mbz2.bjcv = this.fig.abh((Document)document.get((Object)"fortress_system_persistence"));
        }
        return mbz2;
    }

    private mco aak(Document document) {
        mco mco2 = new mco();
        mco2.bjdi = this.fig.aec(document.get((Object)"objects"));
        return mco2;
    }

    private mcj aal(Document document) {
        mcj mcj2 = new mcj();
        mcj2.bjde = this.fig.aed(document.get((Object)"skill_extensions"));
        return mcj2;
    }

    private mcd aam(Document document) {
        mcd mcd2 = new mcd();
        mcd2.bjbu = this.fig.aaw((Document)document.get((Object)"inventory_tree"));
        return mcd2;
    }

    private mbl aan(Document document) {
        Object object;
        Object object2;
        Object object3;
        mbk mbk2 = new mbk();
        mbk2.lms = SFGUID.fromString(document.getString((Object)"city_guid"));
        mbk2.ngk = document.containsKey((Object)"clan_owner_guid") ? SFGUID.fromString(document.getString((Object)"clan_owner_guid")) : null;
        mbk2.ngj = document.containsKey((Object)"clan_owner_name") ? document.getString((Object)"clan_owner_name") : null;
        mbk2.aggw = this.fig.aee(document.get((Object)"city_info"));
        mbk2.kzm = document.containsKey((Object)"mayor_guid") ? SFGUID.fromString(document.getString((Object)"mayor_guid")) : null;
        Object object4 = document.get((Object)"owning_race_alliance");
        if (object4 != null) {
            mbk2.afsf = ((Number)object4).intValue();
        }
        if ((object3 = document.get((Object)"total_prosperity")) != null) {
            mbk2.kzu = ((Number)object3).floatValue();
        }
        if ((object2 = document.get((Object)"unspent_prosperity")) != null) {
            mbk2.kzv = ((Number)object2).floatValue();
        }
        if ((object = document.get((Object)"last_ownership_change_time_non_neutral")) != null) {
            mbk2.kzc = ((Number)object).longValue();
        }
        return new mbl(mbk2);
    }

    public final void aaa(mbb mbb2, SFGUID sFGUID) {
        switch (sFGUID.getNodeID()) {
            case 72: {
                this.aaa((mbd)mbb2, sFGUID);
                break;
            }
            case 52: {
                this.aaa((mbq)mbb2, sFGUID);
                break;
            }
            case 57: {
                this.aaa((mcc)mbb2, sFGUID, "remote_clan_vault");
                break;
            }
            case 58: {
                this.aaa((mcc)mbb2, sFGUID, "remote_clan_vault2");
                break;
            }
            case 59: {
                this.aaa((mcc)mbb2, sFGUID, "remote_clan_vault3");
                break;
            }
            case 55: {
                this.aaa((mcc)mbb2, sFGUID, "remote_character_backpack");
                break;
            }
            case 56: {
                this.aaa((mcc)mbb2, sFGUID, "remote_character_bank");
                break;
            }
            case 71: {
                this.aaa((mcc)mbb2, sFGUID, "remote_character_bank2");
                break;
            }
            case 69: {
                this.aaa((mcc)mbb2, sFGUID, "remote_local_storage");
                break;
            }
            case 51: {
                if (mbb2 instanceof mbw) {
                    this.aaa((mbw)mbb2, sFGUID);
                    break;
                }
                if (mbb2 instanceof mby) {
                    this.aaa((mby)mbb2, sFGUID);
                    break;
                }
                if (!(mbb2 instanceof mbx)) break;
                this.aaa((mbx)mbb2, sFGUID);
                break;
            }
            case 70: {
                this.aaa((mbu)mbb2, sFGUID);
                break;
            }
            case 50: {
                this.aaa((mcw)mbb2, sFGUID);
                break;
            }
            case 54: {
                this.aaa((mbe)mbb2, sFGUID);
                break;
            }
            case 64: {
                this.aaa((mcv)mbb2, sFGUID);
                break;
            }
            case 66: {
                this.aaa((mct)mbb2, sFGUID);
                break;
            }
            case 67: {
                this.aaa((mbz)mbb2, sFGUID);
                break;
            }
            case 62: {
                this.aaa((mco)mbb2, sFGUID);
                break;
            }
            case 63: {
                this.aab(mbb2, sFGUID);
                break;
            }
            case 65: {
                this.aaa((mcj)mbb2, sFGUID);
                break;
            }
            case 68: {
                this.aaa((mcd)mbb2, sFGUID);
                break;
            }
            case 53: {
                this.aaa((mbl)mbb2, sFGUID);
                break;
            }
            case 73: {
                this.aaa((mce)mbb2, sFGUID);
                break;
            }
        }
    }

    private void aaa(mbd mbd2, SFGUID sFGUID) {
        Object object;
        Object object2;
        Object object3;
        nhv.brk("~ [Alliance] Writing ");
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("alliance");
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("alliance_guid", (BsonValue)new BsonString(mbd2.eeu().toString()));
        bsonDocument.append("alliance_name", (BsonValue)new BsonString(mbd2.ckl()));
        bsonDocument.append("executor_guid", (BsonValue)new BsonString(mbd2.qry().toString()));
        ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), (Bson)new BsonDocument("$set", (BsonValue)bsonDocument), this.fif, this.fii);
        ntg2.aaa(Indexes.ascending((String[])new String[]{"alliance_name"}), this.fih);
        ntg ntg3 = SFMongoDB.CONNECTION.getCollectionAsync("clan_inventory_tree_1");
        if (mbd2.qrz() != null) {
            object3 = ner.rzk();
            object2 = this.fig.aaa(mbd2.qrz(), (Map)object3);
            ntg3.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), Updates.combine((Bson[])new Bson[]{Updates.set((String)"inventory_tree1", (Object)object2), Updates.set((String)"inventory_item_totals", (Object)new Document((Map)object3)), Updates.set((String)"object_space", (Object)sFGUID.getObjectSpaceGUID())}), this.fif, this.fii);
        } else {
            ntg3.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), Updates.combine((Bson[])new Bson[]{Updates.unset((String)"inventory_tree1"), Updates.unset((String)"inventory_item_totals")}), this.fii);
        }
        ntg3.aaa(Indexes.ascending((String[])new String[]{"object_space"}), this.fih);
        object3 = SFMongoDB.CONNECTION.getCollectionAsync("clan_inventory_tree_2");
        if (mbd2.qrz() != null) {
            object2 = ner.rzk();
            object = this.fig.aaa(mbd2.qrz(), (Map)object2);
            ((ntg)object3).aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), Updates.combine((Bson[])new Bson[]{Updates.set((String)"inventory_tree2", (Object)object), Updates.set((String)"inventory_item_totals", (Object)new Document((Map)object2)), Updates.set((String)"object_space", (Object)sFGUID.getObjectSpaceGUID())}), this.fif, this.fii);
        } else {
            ((ntg)object3).aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), Updates.combine((Bson[])new Bson[]{Updates.unset((String)"inventory_tree2"), Updates.unset((String)"inventory_item_totals")}), this.fii);
        }
        ((ntg)object3).aaa(Indexes.ascending((String[])new String[]{"object_space"}), this.fih);
        object2 = SFMongoDB.CONNECTION.getCollectionAsync("clan_inventory_tree_3");
        if (mbd2.qrz() != null) {
            object = ner.rzk();
            BsonDocument bsonDocument2 = this.fig.aaa(mbd2.qrz(), (Map)object);
            ((ntg)object2).aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), Updates.combine((Bson[])new Bson[]{Updates.set((String)"inventory_tree3", (Object)bsonDocument2), Updates.set((String)"inventory_item_totals", (Object)new Document((Map)object)), Updates.set((String)"object_space", (Object)sFGUID.getObjectSpaceGUID())}), this.fif, this.fii);
        } else {
            ((ntg)object2).aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), Updates.combine((Bson[])new Bson[]{Updates.unset((String)"inventory_tree3"), Updates.unset((String)"inventory_item_totals")}), this.fii);
        }
        ((ntg)object2).aaa(Indexes.ascending((String[])new String[]{"object_space"}), this.fih);
    }

    private void aaa(mbq mbq2, SFGUID sFGUID) {
        BsonDocument bsonDocument;
        Map map2;
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("clan");
        BsonDocument bsonDocument2 = new BsonDocument();
        bsonDocument2.append("clan_guid", (BsonValue)new BsonString(mbq2.esz.toString()));
        bsonDocument2.append("clan_name", (BsonValue)new BsonString(mbq2.fjk));
        if (mbq2.ldr != null) {
            nhv.brk("~ [Alliance] saving  in clan!");
            bsonDocument2.append("alliance_guid", (BsonValue)new BsonString(mbq2.ldr.toString()));
            bsonDocument2.append("alliance_name", (BsonValue)new BsonString(mbq2.hna));
        }
        bsonDocument2.append("calendar_ids", (BsonValue)new BsonArray(this.fig.adh(mbq2.ldn)));
        bsonDocument2.append("challenge_id", (BsonValue)new BsonInt64(mbq2.ldq));
        bsonDocument2.append("clan_founder_guid", (BsonValue)new BsonString(mbq2.ldo.toString()));
        bsonDocument2.append("forum_ids", (BsonValue)new BsonArray(this.fig.adh(mbq2.ldm)));
        bsonDocument2.append("clan_board_id", (BsonValue)new BsonInt32(mbq2.ldl));
        bsonDocument2.append("player_ban_list", (BsonValue)new BsonArray(this.fig.abc(mbq2.bjbt)));
        bsonDocument2.append("lawless_territories", (BsonValue)new BsonBoolean(mbq2.bjbz));
        bsonDocument2.append("object_space", (BsonValue)new BsonInt64((long)sFGUID.getObjectSpaceGUID()));
        bsonDocument2.append("invulnerable_start_time", (BsonValue)new BsonInt32(mbq2.lat));
        bsonDocument2.append("active_start_time", (BsonValue)new BsonInt32(mbq2.lau));
        bsonDocument2.append("last_invulnerable_change", (BsonValue)new BsonInt64(mbq2.lds));
        bsonDocument2.append("glyph_usage_cost", (BsonValue)new BsonInt32(mbq2.maa));
        if (mbq2.cglk != null) {
            bsonDocument2.append("holding_policy_city_guids", (BsonValue)new BsonArray(this.fig.abc(mbq2.cglk)));
            bsonDocument2.append("holding_policy_bank_policies", (BsonValue)new BsonArray(this.fig.adh(mbq2.cgll)));
            bsonDocument2.append("holding_policy_guard_tower_policies", (BsonValue)new BsonArray(this.fig.adh(mbq2.cglm)));
        }
        if (mbq2.cewd != null) {
            bsonDocument2.append("rank_default_role_bitmasks", (BsonValue)new BsonArray(this.fig.adh(mbq2.cewd)));
        }
        ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), (Bson)new BsonDocument("$set", (BsonValue)bsonDocument2), this.fif, this.fii);
        ntg2.aaa(Indexes.ascending((String[])new String[]{"clan_name"}), this.fih);
        ntg ntg3 = SFMongoDB.CONNECTION.getCollectionAsync("clan_inventory_tree_1");
        if (mbq2.bjbu != null) {
            map2 = ner.rzk();
            bsonDocument = this.fig.aaa(mbq2.bjbu, map2);
            ntg3.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), Updates.combine((Bson[])new Bson[]{Updates.set((String)"inventory_tree", (Object)bsonDocument), Updates.set((String)"inventory_item_totals", (Object)new Document(map2)), Updates.set((String)"object_space", (Object)sFGUID.getObjectSpaceGUID())}), this.fif, this.fii);
        } else {
            ntg3.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), Updates.combine((Bson[])new Bson[]{Updates.unset((String)"inventory_tree"), Updates.unset((String)"inventory_item_totals")}), this.fii);
        }
        ntg3.aaa(Indexes.ascending((String[])new String[]{"object_space"}), this.fih);
        ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("clan_inventory_tree_2");
        if (mbq2.bjbv != null) {
            map2 = ner.rzk();
            bsonDocument = this.fig.aaa(mbq2.bjbv, map2);
            ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), Updates.combine((Bson[])new Bson[]{Updates.set((String)"inventory_tree2", (Object)bsonDocument), Updates.set((String)"inventory_item_totals", (Object)new Document(map2)), Updates.set((String)"object_space", (Object)sFGUID.getObjectSpaceGUID())}), this.fif, this.fii);
        } else {
            ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), Updates.combine((Bson[])new Bson[]{Updates.unset((String)"inventory_tree2"), Updates.unset((String)"inventory_item_totals")}), this.fii);
        }
        ntg2.aaa(Indexes.ascending((String[])new String[]{"object_space"}), this.fih);
        ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("clan_inventory_tree_3");
        if (mbq2.bjbw != null) {
            map2 = ner.rzk();
            bsonDocument = this.fig.aaa(mbq2.bjbw, map2);
            ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), Updates.combine((Bson[])new Bson[]{Updates.set((String)"inventory_tree3", (Object)bsonDocument), Updates.set((String)"inventory_item_totals", (Object)new Document(map2)), Updates.set((String)"object_space", (Object)sFGUID.getObjectSpaceGUID())}), this.fif, this.fii);
        } else {
            ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), Updates.combine((Bson[])new Bson[]{Updates.unset((String)"inventory_tree3"), Updates.unset((String)"inventory_item_totals")}), this.fii);
        }
        ntg2.aaa(Indexes.ascending((String[])new String[]{"object_space"}), this.fih);
    }

    private void aaa(mcc mcc2, SFGUID sFGUID, String string) {
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync(string);
        BsonDocument bsonDocument = this.fig.aaa(mcc2, null);
        bsonDocument.append("object_space", (BsonValue)new BsonInt32(sFGUID.getObjectSpaceGUID()));
        ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), (Bson)new BsonDocument("$set", (BsonValue)bsonDocument), this.fif, this.fii);
        ntg2.aaa(Indexes.ascending((String[])new String[]{"object_space"}), this.fih);
    }

    private void aaa(mbw mbw2, SFGUID sFGUID) {
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("clan_kos");
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("player_kos_list", (BsonValue)new BsonArray(this.fig.abc(mbw2.bjcm)));
        bsonDocument.append("guard_tower_kos_policy", (BsonValue)new BsonInt32(mbw2.agfu));
        bsonDocument.append("clan_guid", (BsonValue)new BsonString(mbw2.esz.toString()));
        bsonDocument.append("object_space", (BsonValue)new BsonInt32(sFGUID.getObjectSpaceGUID()));
        ntg2.aaa((Bson)new BsonDocument("_id", (BsonValue)new BsonString(sFGUID.toString())), (Bson)new BsonDocument("$set", (BsonValue)bsonDocument), this.fif, this.fii);
        ntg2.aaa(Indexes.ascending((String[])new String[]{"object_space"}), this.fih);
    }

    private void aaa(mby mby2, SFGUID sFGUID) {
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("clan_politics");
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("this_clan_politics_guid", (BsonValue)new BsonArray(this.fig.abc(mby2.bjcn)));
        bsonDocument.append("this_clan_affiliation", (BsonValue)new BsonArray(this.fig.aaa(mby2.bjco)));
        bsonDocument.append("other_clan_politics_guid", (BsonValue)new BsonArray(this.fig.abc(mby2.bjcp)));
        bsonDocument.append("other_clan_affiliation", (BsonValue)new BsonArray(this.fig.aaa(mby2.bjcq)));
        bsonDocument.append("this_clan_treaty_guid", (BsonValue)new BsonArray(this.fig.abc(mby2.bjcr)));
        bsonDocument.append("this_clan_treaty_time", (BsonValue)new BsonArray(this.fig.aaa(mby2.bjcs)));
        bsonDocument.append("other_clan_treaty_guid", (BsonValue)new BsonArray(this.fig.abc(mby2.bjct)));
        bsonDocument.append("other_clan_treaty_time", (BsonValue)new BsonArray(this.fig.aaa(mby2.bjcu)));
        bsonDocument.append("last_war_declaration", (BsonValue)new BsonDouble(mby2.mbu));
        bsonDocument.append("last_declaration_time", (BsonValue)new BsonDouble(mby2.mbv));
        bsonDocument.append("clan_guid", (BsonValue)new BsonString(mby2.esz.toString()));
        bsonDocument.append("object_space", (BsonValue)new BsonInt32(sFGUID.getObjectSpaceGUID()));
        ntg2.aaa((Bson)new BsonDocument("_id", (BsonValue)new BsonString(sFGUID.toString())), (Bson)new BsonDocument("$set", (BsonValue)bsonDocument), this.fif, this.fii);
        ntg2.aaa(Indexes.ascending((String[])new String[]{"object_space"}), this.fih);
    }

    private void aaa(mbx mbx2, SFGUID sFGUID) {
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("clan_player_politics");
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("player_bind_allow_list", (BsonValue)new BsonArray(this.fig.abc(mbx2.agqe)));
        bsonDocument.append("clan_guid", (BsonValue)new BsonString(mbx2.esz.toString()));
        bsonDocument.append("object_space", (BsonValue)new BsonInt32(sFGUID.getObjectSpaceGUID()));
        ntg2.aaa((Bson)new BsonDocument("_id", (BsonValue)new BsonString(sFGUID.toString())), (Bson)new BsonDocument("$set", (BsonValue)bsonDocument), this.fif, this.fii);
        ntg2.aaa(Indexes.ascending((String[])new String[]{"object_space"}), this.fih);
    }

    private void aaa(mbu mbu2, SFGUID sFGUID) {
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("clan_conquest_newest");
        BsonDocument bsonDocument = new BsonDocument();
        if (mbu2.esz != null) {
            bsonDocument.append("clan_guid", (BsonValue)new BsonString(mbu2.esz.toString()));
        }
        bsonDocument.append("active_challenges", (BsonValue)new BsonArray(this.fig.aaa(mbu2.bjch)));
        bsonDocument.append("attack_challenge_cool_down", (BsonValue)new BsonDouble(mbu2.bjci));
        bsonDocument.append("defense_challenge_cool_down", (BsonValue)new BsonDouble(mbu2.bjcj));
        bsonDocument.append("city_grace_periods_city_guids", (BsonValue)new BsonArray(this.fig.abc(mbu2.bjck)));
        bsonDocument.append("city_grace_periods_timers", (BsonValue)new BsonArray(this.fig.aaa(mbu2.bjcl)));
        bsonDocument.append("shard_activation_wait_time", (BsonValue)new BsonDouble(mbu2.ahdc));
        bsonDocument.append("object_space", (BsonValue)new BsonInt32(sFGUID.getObjectSpaceGUID()));
        ntg2.aaa((Bson)new BsonDocument("_id", (BsonValue)new BsonString(sFGUID.toString())), (Bson)new BsonDocument("$set", (BsonValue)bsonDocument), this.fif, this.fii);
        ntg2.aaa(Indexes.ascending((String[])new String[]{"object_space"}), this.fih);
    }

    private void aaa(mcw mcw2, SFGUID sFGUID) {
        Object object;
        BsonDocument bsonDocument;
        Object object2;
        if (mcw2 == null) {
            return;
        }
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("pso");
        int n = mcw2.ktg();
        if (n == 0) {
            return;
        }
        BsonDocument bsonDocument2 = new BsonDocument();
        if ((n & 1) > 0) {
            bsonDocument2.append("player_first_name", (BsonValue)new BsonString(mcw2.avw()));
        }
        if ((n & 2) > 0) {
            bsonDocument2.append("player_last_name", (BsonValue)new BsonString(mcw2.avy()));
        }
        if ((n & 4) > 0) {
            bsonDocument2.append("alignment", (BsonValue)new BsonInt32(mcw2.aqf()));
            bsonDocument2.append("timestamp_last_alignment_loss", (BsonValue)new BsonInt64(mcw2.awg()));
            bsonDocument2.append("timestamp_last_alignment_gain", (BsonValue)new BsonInt64(mcw2.awh()));
            bsonDocument2.append("timestamp_last_kill_count_change", (BsonValue)new BsonInt64(mcw2.awi()));
            bsonDocument2.append("kill_count", (BsonValue)new BsonInt32(mcw2.awj()));
        }
        if ((n & 0x2000000) > 0) {
            bsonDocument2.append("pvp_flag", (BsonValue)new BsonInt32(mcw2.ayu()));
        }
        if ((n & 4) > 0) {
            bsonDocument2.append("messages_received", (BsonValue)new BsonInt32(mcw2.azd()));
        }
        if ((n & 8) > 0) {
            bsonDocument2.append("character_resource_type", (BsonValue)new BsonInt32(mcw2.axs()));
        }
        if ((n & 0x10) > 0) {
            bsonDocument2.append("next_inventory_persistent_id", (BsonValue)new BsonInt32(mcw2.aym()));
        }
        if ((n & 0x20) > 0) {
            bsonDocument2.append("next_bank_persistent_id", (BsonValue)new BsonInt32(mcw2.ayn()));
        }
        BsonDocument bsonDocument3 = new BsonDocument();
        boolean bl = false;
        if ((n & 0x8000) > 0) {
            if (mcw2.auz() == null) {
                bl = true;
                ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), Updates.unset((String)"clan_info"), this.fii);
            } else {
                bsonDocument3.append("clan_guid", (BsonValue)new BsonString(mcw2.auz().toString()));
            }
        }
        if ((n & 0x10000) > 0 && !bl) {
            bsonDocument3.append("clan_name", (BsonValue)new BsonString(mcw2.awc()));
        }
        if ((n & 0x20000) > 0 && !bl) {
            bsonDocument3.append("clan_access_level_type", (BsonValue)new BsonInt32(mcw2.ava()));
            object2 = SFClanRole.decode(mcw2.krt(), SFClanRole.class);
            bsonDocument = new ArrayList();
            object = ((AbstractCollection)object2).iterator();
            while (object.hasNext()) {
                SFClanRole sFClanRole = (SFClanRole)((Object)object.next());
                bsonDocument.add(new BsonString(sFClanRole.name()));
            }
            bsonDocument3.append("clan_roles", (BsonValue)new BsonArray((List)bsonDocument));
        }
        if ((n & 0x40000) > 0 && !bl) {
            bsonDocument3.append("clan_created_time", (BsonValue)new BsonInt64(mcw2.azs()));
        }
        if (!bsonDocument3.isEmpty()) {
            bsonDocument2.append("clan_info", (BsonValue)bsonDocument3);
        }
        if ((n & 0x40) > 0) {
            bsonDocument2.append("spawn_info", (BsonValue)this.fig.aab(mcw2.qst()));
        }
        if ((n & 0x80) > 0) {
            bsonDocument2.append("chat_ignores", (BsonValue)new BsonArray(this.fig.aab(mcw2.bbk())));
        }
        if ((n & 0x100) > 0) {
            object2 = SFMongoDB.CONNECTION.getCollectionAsync("character_annotations");
            bsonDocument = new BsonDocument();
            bsonDocument.append("annotations", (BsonValue)new BsonArray(this.fig.aad(mcw2.ays())));
            bsonDocument.append("object_space", (BsonValue)new BsonInt32(sFGUID.getObjectSpaceGUID()));
            ((ntg)object2).aaa((Bson)new BsonDocument("_id", (BsonValue)new BsonString(sFGUID.toString())), (Bson)new BsonDocument("$set", (BsonValue)bsonDocument), this.fif, this.fii);
            ((ntg)object2).aaa(Indexes.ascending((String[])new String[]{"object_space"}), this.fih);
        }
        if ((n & 0x200) > 0) {
            bsonDocument2.append("active_quests", (BsonValue)new BsonArray(this.fig.aac(mcw2.qsu())));
        }
        if ((n & 0x400) > 0) {
            bsonDocument2.append("solved_quests", (BsonValue)new BsonArray(this.fig.adh(mcw2.qsv())));
        }
        if ((n & 0x800) > 0) {
            bsonDocument2.append("canceled_quests", (BsonValue)new BsonArray(this.fig.aad(mcw2.qsw())));
        }
        if ((n & 0x1000) > 0) {
            bsonDocument2.append("failed_quests", (BsonValue)new BsonArray(this.fig.aad(mcw2.qsx())));
        }
        if ((n & 0x2000) > 0) {
            bsonDocument2.append("last_quest_solved", (BsonValue)new BsonInt32(mcw2.qsy()));
        }
        if ((n & 0x4000) > 0) {
            bsonDocument2.append("rumour_points", (BsonValue)new BsonInt32(mcw2.buh()));
        }
        if ((n & 0x80000) > 0) {
            bsonDocument2.append("ignore_player_list", (BsonValue)new BsonArray(this.fig.abc(mcw2.qsq())));
        }
        if ((n & 0x100000) > 0) {
            bsonDocument2.append("prefix_title", (BsonValue)new BsonInt32(mcw2.awd()));
        }
        if ((n & 0x200000) > 0) {
            bsonDocument2.append("suffix_title", (BsonValue)new BsonInt32(mcw2.awq()));
        }
        if ((n & 0x400000) > 0) {
            object2 = mcw2.awr();
            int n2 = 0;
            object = mcw2.awr();
            int n3 = ((Object)object).length;
            for (int i = 0; i < n3; ++i) {
                Integer n4 = (int)object[i];
                object2[n2] = n4;
                ++n2;
            }
            object = new BsonArray(this.fig.adh((int[])object2));
            bsonDocument2.append("available_titles", (BsonValue)object);
        }
        bsonDocument2.append("object_space", (BsonValue)new BsonInt32(sFGUID.getObjectSpaceGUID()));
        ntg2.aaa((Bson)new BsonDocument("_id", (BsonValue)new BsonString(sFGUID.toString())), (Bson)new BsonDocument("$set", (BsonValue)bsonDocument2), this.fif, this.fii);
    }

    private void aad(List list, SFGUID sFGUID) {
        try {
            Document document = (Document)SFMongoDB.CONNECTION.getCollection("character_data").find(Filters.eq((String)"_id", (Object)sFGUID.toString())).projection(Projections.include((String[])new String[]{"attributes"})).first();
            if (document == null || !(document.get((Object)"attributes") instanceof List)) {
                return;
            }
            BsonDocument bsonDocument = null;
            for (Object object : (List)document.get((Object)"attributes")) {
                if (!(object instanceof Document)) continue;
                Object object2 = ((Document)object).get((Object)"type");
                Object object3 = ((Document)object).get((Object)"value");
                if (!(object2 instanceof Number) || ((Number)object2).intValue() != 4096 || object3 == null) continue;
                bsonDocument = new BsonDocument();
                bsonDocument.append("type", (BsonValue)new BsonInt32(4096));
                bsonDocument.append("value", (BsonValue)new BsonString(object3.toString()));
                break;
            }
            if (bsonDocument == null) {
                return;
            }
            for (int i = 0; i < list.size(); ++i) {
                Object object;
                object = ((BsonDocument)list.get(i)).get((Object)"type");
                if (object == null || !object.isInt32() || object.asInt32().getValue() != 4096) continue;
                list.set(i, bsonDocument);
                return;
            }
            list.add(bsonDocument);
        }
        catch (Exception exception) {
            nhv.aav(5, "SFPersistenceMongoConversion", "keepStoredCurrencyAttribute() could not read the stored currency for " + String.valueOf(sFGUID) + " - writing the outgoing attributes unchanged: " + String.valueOf(exception));
        }
    }

    private void aaa(mbe mbe2, SFGUID sFGUID) {
        Map map2;
        if (mbe2 == null) {
            nhv.aav(5, "SFPersistenceMongoConversion", "writeCharacterData() StorageObject is null GUID: " + sFGUID.toString());
            return;
        }
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("character_data");
        BsonDocument bsonDocument = new BsonDocument();
        if (mbe2.bjay) {
            bsonDocument.append("last_save", (BsonValue)new BsonInt64(mbe2.bjaz));
            bsonDocument.append("offline_ticks", (BsonValue)new BsonInt32(mbe2.bjba));
            if (mbe2.ajdd != null) {
                bsonDocument.append("skills", (BsonValue)this.fig.aac(mbe2.ajdd));
            }
            bsonDocument.append("skill_research", (BsonValue)new BsonArray(this.fig.aab(mbe2.bjbd)));
            ntg2.aaa(Indexes.ascending((String[])new String[]{"object_space"}), this.fih);
            ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), (Bson)new BsonDocument("$set", (BsonValue)bsonDocument), this.fif, this.fii);
            if (!mbe2.cxgu) {
                ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("character_unclaimed_rewards");
                ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), Updates.set((String)"items", (Object)new BsonArray(this.fig.aac(mbe2.bjbl))), this.fif, this.fii);
            }
            return;
        }
        bsonDocument.append("delete_remote_items", (BsonValue)new BsonBoolean(mbe2.bjbb));
        bsonDocument.append("character_id", (BsonValue)new BsonInt32(mbe2.dfe));
        bsonDocument.append("features", (BsonValue)new BsonArray(this.fig.aac(mbe2.bjbc)));
        List list = this.fig.aal(mbe2.caq);
        String string = null;
        if (mbe2.cxgu) {
            string = this.aih(list);
            this.aad(list, sFGUID);
        }
        bsonDocument.append("attributes", (BsonValue)new BsonArray(list));
        bsonDocument.append("skills", (BsonValue)this.fig.aac(mbe2.ajdd));
        if (!mbe2.cxgu) {
            bsonDocument.append("global_currency", (BsonValue)new BsonString(mbe2.bjbi));
            bsonDocument.append("global_double", (BsonValue)new BsonDouble(new BigDecimal(mbe2.bjbi).doubleValue()));
        }
        bsonDocument.append("active_skins", (BsonValue)new BsonArray(this.fig.adh(mbe2.bjbj)));
        bsonDocument.append("unlocked_recipes", (BsonValue)new BsonArray(this.fig.adh(mbe2.bjbk)));
        if (mbe2.tzm) {
            bsonDocument.append("recipe_tier_floor_skills", (BsonValue)new BsonArray(this.fig.adh(mbe2.ckmh)));
            bsonDocument.append("recipe_tier_floor_tiers", (BsonValue)new BsonArray(this.fig.adh(mbe2.ckmi)));
        }
        if (mbe2.cfwy != 0) {
            bsonDocument.append("weapon_ability_merged", (BsonValue)new BsonInt32(mbe2.cfwy));
        }
        bsonDocument.append("number_of_starting_weapon_slots", (BsonValue)new BsonInt32(mbe2.bjbh));
        bsonDocument.append("hair_color", (BsonValue)new BsonString(this.fig.acp(mbe2.gsx)));
        bsonDocument.append("skin_color", (BsonValue)new BsonString(this.fig.acp(mbe2.gsy)));
        bsonDocument.append("declared_holding_guid", (BsonValue)(mbe2.bbgd != null ? new BsonString(mbe2.bbgd.toString()) : new BsonNull()));
        bsonDocument.append("object_space", (BsonValue)new BsonInt32(sFGUID.getObjectSpaceGUID()));
        ntg2.aaa(Indexes.ascending((String[])new String[]{"object_space"}), this.fih);
        ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), (Bson)new BsonDocument("$set", (BsonValue)bsonDocument), this.fif, this.fii);
        if (mbe2.cxgu) {
            this.aaa(mbe2, sFGUID, string);
            return;
        }
        ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("character_backpack");
        if (mbe2.bjbe != null) {
            map2 = new HashMap();
            bsonDocument = this.fig.aaa(mbe2.bjbe, map2);
            ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), Updates.combine((Bson[])new Bson[]{Updates.set((String)"inventory_item_tree", (Object)bsonDocument), Updates.set((String)"inventory_item_totals", (Object)new Document(map2)), Updates.set((String)"object_space", (Object)sFGUID.getObjectSpaceGUID())}), this.fif, this.fii);
        } else {
            ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), Updates.combine((Bson[])new Bson[]{Updates.unset((String)"inventory_item_tree"), Updates.unset((String)"inventory_item_totals")}), this.fii);
        }
        ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("character_bank");
        if (mbe2.bjbf != null) {
            map2 = ner.rzk();
            bsonDocument = this.fig.aaa(mbe2.bjbf, map2);
            ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), Updates.combine((Bson[])new Bson[]{Updates.set((String)"bank_item_tree", (Object)bsonDocument), Updates.set((String)"inventory_item_totals", (Object)new Document(map2)), Updates.set((String)"object_space", (Object)sFGUID.getObjectSpaceGUID())}), this.fif, this.fii);
        } else {
            ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), Updates.combine((Bson[])new Bson[]{Updates.unset((String)"bank_item_tree"), Updates.unset((String)"inventory_item_totals")}), this.fii);
        }
        ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("character_bank2");
        if (mbe2.bjbg != null) {
            map2 = ner.rzk();
            bsonDocument = this.fig.aaa(mbe2.bjbg, map2);
            ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), Updates.combine((Bson[])new Bson[]{Updates.set((String)"bank_item_tree", (Object)bsonDocument), Updates.set((String)"inventory_item_totals", (Object)new Document(map2)), Updates.set((String)"object_space", (Object)sFGUID.getObjectSpaceGUID())}), this.fif, this.fii);
        } else {
            ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), Updates.combine((Bson[])new Bson[]{Updates.unset((String)"bank_item_tree"), Updates.unset((String)"inventory_item_totals")}), this.fii);
        }
    }

    private void aaa(mbe mbe2, SFGUID sFGUID, String string) {
        this.wlv();
        BsonDocument bsonDocument = new BsonDocument();
        BsonDocument bsonDocument2 = new BsonDocument();
        this.aaa(bsonDocument, bsonDocument2, "inventory_item_tree", mbe2.bjbe);
        this.aaa(bsonDocument, bsonDocument2, "bank_item_tree", mbe2.bjbf);
        this.aaa(bsonDocument, bsonDocument2, "bank2_item_tree", mbe2.bjbg);
        if (mbe2.bjbi != null) {
            bsonDocument.append("global_currency", (BsonValue)new BsonString(mbe2.bjbi));
        }
        if (string != null) {
            bsonDocument.append("currency_attribute", (BsonValue)new BsonString(string));
        }
        bsonDocument.append("saved_at", (BsonValue)new BsonDateTime(System.currentTimeMillis()));
        bsonDocument.append("object_space", (BsonValue)new BsonInt32(sFGUID.getObjectSpaceGUID()));
        BsonDocument bsonDocument3 = new BsonDocument("$set", (BsonValue)bsonDocument);
        if (!bsonDocument2.isEmpty()) {
            bsonDocument3.append("$unset", (BsonValue)bsonDocument2);
        }
        SFMongoDB.CONNECTION.getCollectionAsync("character_instance_items").aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), (Bson)bsonDocument3, this.fif, this.fii);
    }

    private void aaa(BsonDocument bsonDocument, BsonDocument bsonDocument2, String string, mcc mcc2) {
        if (mcc2 == null) {
            bsonDocument2.append(string, (BsonValue)new BsonString(""));
            return;
        }
        HashMap hashMap = new HashMap();
        bsonDocument.append(string, (BsonValue)this.fig.aaa(mcc2, hashMap));
    }

    private String aih(List list) {
        for (int i = 0; i < list.size(); ++i) {
            BsonValue bsonValue = ((BsonDocument)list.get(i)).get((Object)"type");
            if (bsonValue == null || !bsonValue.isInt32() || bsonValue.asInt32().getValue() != 4096) continue;
            BsonValue bsonValue2 = ((BsonDocument)list.get(i)).get((Object)"value");
            if (bsonValue2 == null || bsonValue2.isNull()) {
                return null;
            }
            if (bsonValue2.isString()) {
                return bsonValue2.asString().getValue();
            }
            if (bsonValue2.isNumber()) {
                return String.valueOf(bsonValue2.asNumber().doubleValue());
            }
            return null;
        }
        return null;
    }

    private void wlv() {
        if (clyz) {
            return;
        }
        clyz = true;
        try {
            SFMongoDB.CONNECTION.getCollection("character_instance_items").createIndex(Indexes.ascending((String[])new String[]{"saved_at"}), new IndexOptions().expireAfter(Long.valueOf(14L), TimeUnit.DAYS));
        }
        catch (Exception exception) {
            nhv.aav(5, "SFPersistenceMongoConversion", "ensureInstanceItemsIndex() could not create the TTL index on character_instance_items: " + String.valueOf(exception));
        }
    }

    private void aaa(mcv mcv2, SFGUID sFGUID) {
        if (mcv2 == null) {
            return;
        }
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("pso_titles");
        BsonDocument bsonDocument = new BsonDocument();
        if (mcv2.ljw() != null) {
            bsonDocument.append("achievements", (BsonValue)new BsonArray(this.fig.adh(mcv2.ljw())));
        }
        bsonDocument.append("active_achievement", (BsonValue)new BsonInt32(mcv2.buo()));
        bsonDocument.append("last_time_achievement_change", (BsonValue)new BsonInt64(mcv2.but()));
        bsonDocument.append("last_time_player_was_online", (BsonValue)new BsonInt64(mcv2.bad()));
        bsonDocument.append("object_space", (BsonValue)new BsonInt32(sFGUID.getObjectSpaceGUID()));
        ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), (Bson)new BsonDocument("$set", (BsonValue)bsonDocument), this.fif, this.fii);
        ntg2.aaa(Indexes.ascending((String[])new String[]{"object_space"}), this.fih);
    }

    private void aaa(mct mct2, SFGUID sFGUID) {
        if (mct2 == null) {
            return;
        }
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("village");
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("village", (BsonValue)this.fig.aad(mct2.bjds));
        bsonDocument.append("persistence_guid", (BsonValue)new BsonString(sFGUID.toString()));
        bsonDocument.append("object_space", (BsonValue)new BsonInt32(sFGUID.getObjectSpaceGUID()));
        ntg2.aaa((Bson)new BsonDocument("_id", (BsonValue)new BsonString(sFGUID.toString())), (Bson)new BsonDocument("$set", (BsonValue)bsonDocument), this.fif, this.fii);
        ntg2.aaa(Indexes.ascending((String[])new String[]{"object_space"}), this.fih);
    }

    private void aaa(mbz mbz2, SFGUID sFGUID) {
        if (mbz2 == null) {
            return;
        }
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("fortress_system");
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("persistence_guid", (BsonValue)new BsonString(mbz2.fid.toString()));
        if (mbz2.bjcv != null) {
            bsonDocument.append("fortress_system_persistence", (BsonValue)this.fig.aab(mbz2.bjcv));
        }
        ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), (Bson)new BsonDocument("$set", (BsonValue)bsonDocument), this.fif, this.fii);
    }

    private void aaa(mco mco2, SFGUID sFGUID) {
        if (mco2 == null) {
            return;
        }
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("spawnable_object_container");
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("objects", (BsonValue)new BsonArray(this.fig.aaa(mco2.bjdi)));
        bsonDocument.append("object_space", (BsonValue)new BsonInt32(sFGUID.getObjectSpaceGUID()));
        ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), (Bson)new BsonDocument("$set", (BsonValue)bsonDocument), this.fif, this.fii);
        ntg2.aaa(Indexes.ascending((String[])new String[]{"object_space"}), this.fih);
    }

    private void aaa(mce mce2, SFGUID sFGUID) {
        if (mce2 == null) {
            return;
        }
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("obelisk_data");
        BsonDocument bsonDocument = this.fig.aab(mce2);
        bsonDocument.append("object_space", (BsonValue)new BsonInt32(sFGUID.getObjectSpaceGUID()));
        ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), (Bson)new BsonDocument("$set", (BsonValue)bsonDocument), this.fif, this.fii);
        List list = this.fig.aac(mce2);
        if (list.size() > 0) {
            for (String string : list) {
                ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), Updates.unset((String)string), this.fif, this.fii);
            }
        }
        ntg2.aaa(Indexes.ascending((String[])new String[]{"object_space"}), this.fih);
    }

    private void aab(mbb mbb2, SFGUID sFGUID) {
        if (mbb2 == null) {
            return;
        }
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("reimbursed");
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("object_space", (BsonValue)new BsonInt32(sFGUID.getObjectSpaceGUID()));
        if (mbb2 instanceof mch) {
            bsonDocument.append("remote_char_data", (BsonValue)new BsonArray(this.fig.aab(((mch)mbb2).fun)));
        } else if (mbb2 instanceof mcc) {
            bsonDocument.append("inventory_item", (BsonValue)this.fig.aaa((mcc)mbb2, null));
        }
        ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), (Bson)new BsonDocument("$set", (BsonValue)bsonDocument), this.fif, this.fii);
        ntg2.aaa(Indexes.ascending((String[])new String[]{"object_space"}), this.fih);
    }

    private void aaa(mcj mcj2, SFGUID sFGUID) {
        if (mcj2 == null) {
            return;
        }
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("skill_extension_container");
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("skill_extensions", (BsonValue)new BsonArray(this.fig.aab(mcj2.bjde)));
        bsonDocument.append("object_space", (BsonValue)new BsonInt32(sFGUID.getObjectSpaceGUID()));
        ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), (Bson)new BsonDocument("$set", (BsonValue)bsonDocument), this.fif, this.fii);
        ntg2.aaa(Indexes.ascending((String[])new String[]{"object_space"}), this.fih);
    }

    public void aaa(mcd mcd2, SFGUID sFGUID) {
        if (mcd2 == null) {
            return;
        }
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("local_storage");
        BsonDocument bsonDocument = new BsonDocument();
        if (mcd2.bjbu != null) {
            Map map2 = ner.rzk();
            ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), Updates.combine((Bson[])new Bson[]{Updates.set((String)"inventory_tree", (Object)this.fig.aaa(mcd2.bjbu, map2)), Updates.set((String)"inventory_item_totals", (Object)new Document(map2)), Updates.set((String)"object_space", (Object)new BsonInt32(sFGUID.getObjectSpaceGUID()))}), this.fif, this.fii);
        } else {
            ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), Updates.combine((Bson[])new Bson[]{Updates.unset((String)"inventory_tree"), Updates.unset((String)"inventory_item_totals")}), this.fii);
        }
        ntg2.aaa(Indexes.ascending((String[])new String[]{"object_space"}), this.fih);
    }

    private void aaa(mbl mbl2, SFGUID sFGUID) {
        if (mbl2 == null) {
            nhv.aav(5, "SFPersistenceMongoConversion", "writeCity() StorageObject is null");
            return;
        }
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("cities");
        BsonDocument bsonDocument = new BsonDocument();
        ArrayList<String> arrayList = new ArrayList<String>();
        bsonDocument.append("city_guid", (BsonValue)new BsonString(mbl2.lms.toString()));
        if (mbl2.ngk != null) {
            bsonDocument.append("clan_owner_guid", (BsonValue)new BsonString(mbl2.ngk.toString()));
        } else {
            arrayList.add("clan_owner_guid");
        }
        if (mbl2.ngj != null) {
            bsonDocument.append("clan_owner_name", (BsonValue)new BsonString(mbl2.ngj));
        } else {
            arrayList.add("clan_owner_name");
        }
        bsonDocument.append("owning_race_alliance", (BsonValue)new BsonInt32(mbl2.afsf));
        bsonDocument.append("last_ownership_change_time_non_neutral", (BsonValue)new BsonInt64(mbl2.kzc));
        bsonDocument.append("total_prosperity", (BsonValue)new BsonDouble((double)mbl2.kzu));
        bsonDocument.append("unspent_prosperity", (BsonValue)new BsonDouble((double)mbl2.kzv));
        if (mbl2.kzm != null) {
            bsonDocument.append("mayor_guid", (BsonValue)new BsonString(mbl2.kzm.toString()));
        } else {
            arrayList.add("mayor_guid");
        }
        bsonDocument.append("city_info", (BsonValue)this.fig.aaa(mbl2.bjbp));
        bsonDocument.append("object_space", (BsonValue)new BsonInt32(sFGUID.getObjectSpaceGUID()));
        ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), (Bson)new BsonDocument("$set", (BsonValue)bsonDocument), this.fif, this.fii);
        if (arrayList.size() > 0) {
            for (String string : arrayList) {
                ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID.toString()), Updates.unset((String)string), this.fif, this.fii);
            }
        }
        ntg2.aaa(Indexes.ascending((String[])new String[]{"object_space"}), this.fih);
    }

    public void aat(List list) {
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("stored_objects");
        BsonDocument bsonDocument = new BsonDocument();
        ArrayList arrayList = ner.rzj();
        for (String string : list) {
            arrayList.add(new BsonString(string));
        }
        bsonDocument.append("tile_ids", (BsonValue)new BsonArray((List)arrayList));
        ntg2.aaa(Filters.eq((String)"data", (Object)"lawless_tiles"), (Bson)new BsonDocument("$set", (BsonValue)bsonDocument), this.fif, this.fii);
        ntg2.aaa(Indexes.ascending((String[])new String[]{"data"}), this.fih);
    }

    public void aeb(String string) {
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("stored_objects");
        ntg2.aaa(Filters.eq((String)"data", (Object)"lawless_tiles"), Updates.addToSet((String)"tile_ids", (Object)string.toLowerCase()), this.fif, this.fii);
    }

    public void aec(String string) {
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("stored_objects");
        ntg2.aaa(Filters.eq((String)"data", (Object)"lawless_tiles"), Updates.pull((String)"tile_ids", (Object)string.toLowerCase()), this.fif, this.fii);
    }

    public List bmn() {
        MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("stored_objects");
        Document document = (Document)mongoCollection.find(Filters.eq((String)"data", (Object)"lawless_tiles")).first();
        if (document == null) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        for (Object e : (ArrayList)document.get((Object)"tile_ids")) {
            arrayList.add((String)e);
        }
        return arrayList;
    }

    public void aaa(String string, long l) {
        MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("champion_spawns");
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("timestamp", (BsonValue)new BsonInt64(l));
        mongoCollection.updateOne(Filters.eq((String)"_id", (Object)string), (Bson)new BsonDocument("$set", (BsonValue)bsonDocument), this.fif);
        mongoCollection.createIndex(Indexes.ascending((String[])new String[]{"data"}));
    }

    public long aed(String string) {
        MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("champion_spawns");
        Document document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)string)).first();
        if (document == null) {
            return 0L;
        }
        return ((Number)document.get((Object)"timestamp")).longValue();
    }

    public void aaa(Set set2, Map map2, SFGUID sFGUID) {
        SFGUID sFGUID2 = SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(sFGUID.getObjectSpaceGUID());
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("character_tasks");
        BsonDocument bsonDocument = new BsonDocument();
        for (Map.Entry object2 : map2.entrySet()) {
            int n = (Integer)object2.getKey();
            mcx mcx2 = (mcx)object2.getValue();
            BsonDocument bsonDocument2 = new BsonDocument();
            bsonDocument2.append("TaskID", (BsonValue)new BsonInt32(mcx2.fla()));
            bsonDocument2.append("CurrentStage", (BsonValue)new BsonInt32(mcx2.flb()));
            bsonDocument2.append("Completed", (BsonValue)new BsonBoolean(mcx2.qsz()));
            bsonDocument2.append("TimeCompleted", (BsonValue)new BsonDateTime(mcx2.qta()));
            bsonDocument2.append("TimeActivated", (BsonValue)new BsonDateTime(mcx2.qtb()));
            BsonDocument bsonDocument3 = new BsonDocument();
            if (mcx2.fhs() != null && !mcx2.fhs().isEmpty()) {
                for (Map.Entry entry : mcx2.fhs().entrySet()) {
                    String string = (String)entry.getKey();
                    int n2 = (Integer)entry.getValue();
                    bsonDocument3.append(string, (BsonValue)new BsonInt32(n2));
                }
            }
            bsonDocument2.append("TargetsMap", (BsonValue)bsonDocument3);
            bsonDocument.put("task_" + n, (BsonValue)bsonDocument2);
        }
        ArrayList arrayList = ner.rzj();
        for (Integer n : set2) {
            arrayList.add(new BsonInt32(n.intValue()));
        }
        BsonDocument bsonDocument4 = new BsonDocument().append("tasks", (BsonValue)bsonDocument).append("completed", (BsonValue)new BsonArray((List)arrayList));
        ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID2.toString()), (Bson)new Document("$set", (Object)bsonDocument4), this.fif, this.fii);
    }

    public void aaa(mcx mcx2, SFGUID sFGUID) {
    }

    public Set ahb(SFGUID sFGUID) {
        SFGUID sFGUID2 = SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(sFGUID.getObjectSpaceGUID());
        MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("character_tasks");
        Document document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)sFGUID2.toString())).first();
        Set set2 = ner.rzl();
        if (document != null && document.containsKey((Object)"completed")) {
            set2.addAll((ArrayList)document.get((Object)"completed"));
        }
        return set2;
    }

    public Map ahc(SFGUID sFGUID) {
        SFGUID sFGUID2 = SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(sFGUID.getObjectSpaceGUID());
        MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("character_tasks");
        Document document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)sFGUID2.toString())).first();
        Map map2 = ner.rzk();
        if (document != null && document.containsKey((Object)"tasks")) {
            Map map3 = (Map)document.get((Object)"tasks");
            for (Document document2 : map3.values()) {
                Date date;
                mcx mcx2 = new mcx();
                mcx2.bbh(((Number)document2.get((Object)"TaskID")).intValue());
                mcx2.dmn(((Number)document2.get((Object)"CurrentStage")).intValue());
                mcx2.akk(document2.getBoolean((Object)"Completed"));
                mcx2.abf((Map)document2.get((Object)"TargetsMap"));
                if (mcx2.qsz() && (date = (Date)document2.get((Object)"TimeCompleted")) != null) {
                    mcx2.abx(date.getTime());
                }
                if ((date = (Date)document2.get((Object)"TimeActivated")) != null) {
                    mcx2.aby(date.getTime());
                }
                map2.put(mcx2.fla(), mcx2);
            }
            if (!sFGUID2.toString().equals(sFGUID.toString())) {
                try {
                    mongoCollection.deleteOne(Filters.eq((String)"_id", (Object)sFGUID.toString()));
                }
                catch (Exception exception) {}
            }
        } else {
            document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)sFGUID2.toString())).first();
            if (document != null && document.containsKey((Object)"tasks")) {
                Map map4 = (Map)document.get((Object)"tasks");
                for (Document document3 : map4.values()) {
                    Date date;
                    mcx mcx3 = new mcx();
                    mcx3.bbh(((Number)document3.get((Object)"TaskID")).intValue());
                    mcx3.dmn(((Number)document3.get((Object)"CurrentStage")).intValue());
                    mcx3.akk(document3.getBoolean((Object)"Completed"));
                    mcx3.abf((Map)document3.get((Object)"TargetsMap"));
                    if (mcx3.qsz() && (date = (Date)document3.get((Object)"TimeCompleted")) != null) {
                        mcx3.abx(date.getTime());
                    }
                    if ((date = (Date)document3.get((Object)"TimeActivated")) != null) {
                        mcx3.aby(date.getTime());
                    }
                    map2.put(mcx3.fla(), mcx3);
                }
            }
        }
        return map2;
    }

    public void aak(SFGUID sFGUID, int n) {
        SFGUID sFGUID2 = SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(sFGUID.getObjectSpaceGUID());
        MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("character_tasks");
        Document document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)sFGUID2.toString())).first();
        SFGUID sFGUID3 = new SFGUID(sFGUID2.getNodeID(), n, sFGUID2.getObjectGUID());
        Map map2 = ner.rzk();
        if (document != null && document.containsKey((Object)"tasks")) {
            Map map3 = (Map)document.get((Object)"tasks");
            for (Document document2 : map3.values()) {
                Date date;
                mcx mcx2 = new mcx();
                mcx2.bbh(((Number)document2.get((Object)"TaskID")).intValue());
                mcx2.dmn(((Number)document2.get((Object)"CurrentStage")).intValue());
                mcx2.akk(document2.getBoolean((Object)"Completed"));
                mcx2.abf((Map)document2.get((Object)"TargetsMap"));
                if (mcx2.qsz() && (date = (Date)document2.get((Object)"TimeCompleted")) != null) {
                    mcx2.abx(date.getTime());
                }
                if ((date = (Date)document2.get((Object)"TimeActivated")) != null) {
                    mcx2.abx(date.getTime());
                }
                map2.put(mcx2.fla(), mcx2);
            }
            document.put("_id", (Object)sFGUID3.toString());
            document.put("object_space", (Object)sFGUID3.getObjectSpaceGUID());
            try {
                mongoCollection.insertOne((Object)document);
                mongoCollection.deleteOne(Filters.eq((String)"_id", (Object)sFGUID2.toString()));
            }
            catch (Exception exception) {
                nhv.aav(5, "SFPersistenceMongoConversion", "updateTaskHistoricCharId() insert task id: " + sFGUID3.toString() + " object space id: " + sFGUID2.getObjectSpaceGUID());
                nhv.aav(5, "SFPersistenceMongoConversion", "updateTaskHistoricCharId() delete task id: " + sFGUID2.toString());
                nhv.aav(5, "SFPersistenceMongoConversion", "updateTaskHistoricCharId() " + String.valueOf(exception));
            }
        }
    }

    public void aal(SFGUID sFGUID, int n) {
        SFGUID sFGUID2 = SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(sFGUID.getObjectSpaceGUID());
        MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("character_tasks");
        String string = Integer.toString(n);
        Pattern pattern = Pattern.compile(".*" + Pattern.quote(string), 2);
        Document document = (Document)mongoCollection.find(Filters.regex((String)"_id", (Pattern)pattern)).first();
        Map map2 = ner.rzk();
        String string2 = "";
        if (document != null && document.containsKey((Object)"tasks")) {
            Map map3 = (Map)document.get((Object)"tasks");
            for (Document document2 : map3.values()) {
                Date date;
                mcx mcx2 = new mcx();
                mcx2.bbh(((Number)document2.get((Object)"TaskID")).intValue());
                mcx2.dmn(((Number)document2.get((Object)"CurrentStage")).intValue());
                mcx2.akk(document2.getBoolean((Object)"Completed"));
                mcx2.abf((Map)document2.get((Object)"TargetsMap"));
                if (mcx2.qsz() && (date = (Date)document2.get((Object)"TimeCompleted")) != null) {
                    mcx2.abx(date.getTime());
                }
                if ((date = (Date)document2.get((Object)"TimeActivated")) != null) {
                    mcx2.aby(date.getTime());
                }
                map2.put(mcx2.fla(), mcx2);
            }
            string2 = document.getString((Object)"_id");
            document.put("_id", (Object)sFGUID2.toString());
            document.put("object_space", (Object)sFGUID2.getObjectSpaceGUID());
            try {
                mongoCollection.insertOne((Object)document);
                mongoCollection.deleteOne(Filters.eq((String)"_id", (Object)string2.toString()));
            }
            catch (Exception exception) {
                nhv.aav(5, "SFPersistenceMongoConversion", "updateRestoredTaskHistoricCharId() Exception: insert task storage id: " + sFGUID2.toString() + " object space id: " + sFGUID2.getObjectSpaceGUID());
                nhv.aav(5, "SFPersistenceMongoConversion", "updateRestoredTaskHistoricCharId() Exception:  insert task id: " + string2.toString());
                nhv.aav(5, "SFPersistenceMongoConversion", "updateRestoredTaskHistoricCharId() Exception: " + String.valueOf(exception));
            }
        }
    }

    public void aac(String string, SFGUID sFGUID) {
        SFGUID sFGUID2 = SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(sFGUID.getObjectSpaceGUID());
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("character_kills");
        ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID2.toString()), Updates.inc((String)("kills." + string), (Number)1), this.fif, this.fii);
    }

    public Map ahd(SFGUID sFGUID) {
        SFGUID sFGUID2 = SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(sFGUID.getObjectSpaceGUID());
        MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("character_kills");
        Document document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)sFGUID.toString())).first();
        Map map2 = ner.rzk();
        if (document != null && document.containsKey((Object)"kills")) {
            map2.putAll((Map)document.get((Object)"kills"));
            document.put("_id", (Object)sFGUID2.toString());
            try {
                mongoCollection.insertOne((Object)document);
                mongoCollection.deleteOne(Filters.eq((String)"_id", (Object)sFGUID.toString()));
            }
            catch (Exception exception) {}
        } else {
            document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)sFGUID2.toString())).first();
            if (document != null && document.containsKey((Object)"kills")) {
                map2.putAll((Map)document.get((Object)"kills"));
            }
        }
        return map2;
    }

    public void aab(String string, int n, SFGUID sFGUID) {
        SFGUID sFGUID2 = SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(sFGUID.getObjectSpaceGUID());
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("character_harvested");
        ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID2.toString()), Updates.inc((String)("harvests." + string), (Number)n), this.fif, this.fii);
    }

    public Map ahe(SFGUID sFGUID) {
        SFGUID sFGUID2 = SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(sFGUID.getObjectSpaceGUID());
        MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("character_harvested");
        Document document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)sFGUID.toString())).first();
        Map map2 = ner.rzk();
        if (document != null && document.containsKey((Object)"harvests")) {
            map2.putAll((Map)document.get((Object)"harvests"));
            document.put("_id", (Object)sFGUID2.toString());
            try {
                mongoCollection.insertOne((Object)document);
                mongoCollection.deleteOne(Filters.eq((String)"_id", (Object)sFGUID.toString()));
            }
            catch (Exception exception) {}
        } else {
            document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)sFGUID2.toString())).first();
            if (document != null && document.containsKey((Object)"harvests")) {
                map2.putAll((Map)document.get((Object)"harvests"));
            }
        }
        return map2;
    }

    private void aaa(mcb mcb2, String string) {
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("glyph_data");
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("attributes", (BsonValue)new BsonArray(this.fig.aal(mcb2.ahwf)));
        ntg2.aaa(Filters.eq((String)"_id", (Object)string), (Bson)new BsonDocument("$set", (BsonValue)bsonDocument), this.fif, this.fii);
    }

    private boolean aaa(qwj qwj2, String string) {
        if (qwj2 == null) {
            nhv.aav(5, "SFPersistenceMongoConversion", "setCharacterLease() no lease data for key " + string);
            return false;
        }
        MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("character_leases");
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("characterId", (BsonValue)new BsonInt32(qwj2.dfe));
        bsonDocument.append("satelliteId", (BsonValue)new BsonString(qwj2.cjak != null ? qwj2.cjak : ""));
        bsonDocument.append("satelliteAddress", (BsonValue)new BsonString(qwj2.cjlp != null ? qwj2.cjlp : ""));
        bsonDocument.append("matchId", (BsonValue)new BsonString(qwj2.cjlq != null ? qwj2.cjlq : ""));
        bsonDocument.append("slotIndex", (BsonValue)new BsonInt32(qwj2.cjby));
        bsonDocument.append("returnPositionX", (BsonValue)new BsonDouble((double)qwj2.cjlr));
        bsonDocument.append("returnPositionY", (BsonValue)new BsonDouble((double)qwj2.cjls));
        bsonDocument.append("returnPositionZ", (BsonValue)new BsonDouble((double)qwj2.cjlt));
        bsonDocument.append("returnLevelId", (BsonValue)new BsonInt32(qwj2.cjlu));
        bsonDocument.append("state", (BsonValue)new BsonString(qwj2.acio != null ? qwj2.acio : "ORPHANED"));
        bsonDocument.append("heartbeatAt", (BsonValue)new BsonInt64(qwj2.cjlv));
        bsonDocument.append("createdAt", (BsonValue)new BsonInt64(qwj2.cjlw));
        try {
            mongoCollection.updateOne(Filters.eq((String)"_id", (Object)string), (Bson)new BsonDocument("$set", (BsonValue)bsonDocument), this.fif);
            return true;
        }
        catch (Exception exception) {
            nhv.aav(5, "SFPersistenceMongoConversion", "setCharacterLease() write failed for key " + string + ": " + String.valueOf(exception));
            return false;
        }
    }

    private void aaa(qwk qwk2, String string) {
        if (qwk2 == null) {
            nhv.aav(5, "SFPersistenceMongoConversion", "setInstanceHost() no host data for key " + string);
            return;
        }
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("instance_hosts");
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("satelliteId", (BsonValue)new BsonString(qwk2.cjak != null ? qwk2.cjak : ""));
        bsonDocument.append("satelliteAddress", (BsonValue)new BsonString(qwk2.cjlp != null ? qwk2.cjlp : ""));
        bsonDocument.append("tileId", (BsonValue)new BsonString(qwk2.eyr != null ? qwk2.eyr : ""));
        bsonDocument.append("region", (BsonValue)new BsonString(qwk2.uac != null ? qwk2.uac : ""));
        bsonDocument.append("ready", (BsonValue)new BsonBoolean(qwk2.ilc));
        bsonDocument.append("heartbeatAt", (BsonValue)new BsonInt64(qwk2.cjlv));
        bsonDocument.append("startedAt", (BsonValue)new BsonInt64(qwk2.cjlx));
        bsonDocument.append("clockEpochMs", (BsonValue)new BsonInt64(qwk2.ckhm));
        bsonDocument.append("activeMatches", (BsonValue)new BsonInt32(qwk2.cjly));
        bsonDocument.append("maxMatches", (BsonValue)new BsonInt32(qwk2.cjlz));
        ntg2.aaa(Filters.eq((String)"_id", (Object)string), (Bson)new BsonDocument("$set", (BsonValue)bsonDocument), this.fif, this.fii);
    }

    public void aaa(mck mck2, SFGUID sFGUID) {
        njd[] njdArray = mck2.qso();
        SFGUID sFGUID2 = SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(sFGUID.getObjectSpaceGUID());
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("character_use_skills");
        BsonDocument bsonDocument = new BsonDocument();
        for (njd njd2 : njdArray) {
            assert (njd2.btpr.length == njd2.btpq.length);
            String string = njd2.ResourceName;
            BsonDocument bsonDocument2 = new BsonDocument();
            for (int i = 0; i < njd2.btpq.length; ++i) {
                String string2 = njd2.btpq[i];
                int n = njd2.btpr[i];
                bsonDocument2.append(string2, (BsonValue)new BsonInt32(n));
            }
            bsonDocument.append(string, (BsonValue)bsonDocument2);
        }
        ntg2.aaa(Filters.eq((String)"_id", (Object)sFGUID2.toString()), Updates.set((String)"resource", (Object)bsonDocument), this.fif, this.fii);
        ntg2.aaa(Indexes.ascending((String[])new String[]{"object_space"}), this.fih);
    }

    public void aaa(String string, String string2, int n, SFGUID sFGUID) {
        int n2 = sFGUID.getObjectSpaceGUID();
        ntg ntg2 = SFMongoDB.CONNECTION.getCollectionAsync("character_use_skills");
        ntg2.aaa(Filters.eq((String)"object_space", (Object)n2), Updates.inc((String)("resource." + string2 + "." + string), (Number)n), this.fif, this.fii);
    }

    public void aaa(String string, String string2, SFGUID sFGUID) {
        this.aaa(string, string2, 1, sFGUID);
    }

    public Map ahf(SFGUID sFGUID) {
        SFGUID sFGUID2 = SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(sFGUID.getObjectSpaceGUID());
        MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("character_use_skills");
        Document document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)sFGUID.toString())).first();
        Map map2 = ner.rzk();
        if (document != null && document.containsKey((Object)"resource")) {
            map2.putAll((Map)document.get((Object)"resource"));
            document.put("_id", (Object)sFGUID2.toString());
            try {
                mongoCollection.insertOne((Object)document);
                mongoCollection.deleteOne(Filters.eq((String)"_id", (Object)sFGUID.toString()));
            }
            catch (Exception exception) {}
        } else {
            document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)sFGUID2.toString())).first();
            if (document != null && document.containsKey((Object)"resource")) {
                map2.putAll((Map)document.get((Object)"resource"));
            }
        }
        return map2;
    }

    public void aaa(int[] nArray, SFGUID sFGUID) {
        SFGUID sFGUID2 = SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(sFGUID.getObjectSpaceGUID());
        if (nArray == null) {
            return;
        }
        ArrayList arrayList = ner.rzj();
        for (int n : nArray) {
            arrayList.add(new BsonInt32(n));
        }
        Object object = SFMongoDB.CONNECTION.getCollectionAsync("character_tracked_tasks");
        BsonDocument bsonDocument = new BsonDocument();
        bsonDocument.append("tasks", (BsonValue)new BsonArray((List)arrayList));
        ((ntg)object).aaa(Filters.eq((String)"_id", (Object)sFGUID2.toString()), (Bson)new Document("$set", (Object)bsonDocument), this.fif, this.fii);
    }

    public List ahg(SFGUID sFGUID) {
        SFGUID sFGUID2 = SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(sFGUID.getObjectSpaceGUID());
        MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("character_tracked_tasks");
        Document document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)sFGUID2.toString())).first();
        ArrayList arrayList = ner.rzj();
        if (document != null) {
            ArrayList arrayList2 = (ArrayList)document.get((Object)"tasks");
            for (Object e : arrayList2) {
                arrayList.add((Integer)e);
            }
            document.put("_id", (Object)sFGUID2.toString());
            try {
                mongoCollection.insertOne((Object)document);
                mongoCollection.deleteOne(Filters.eq((String)"_id", (Object)sFGUID.toString()));
            }
            catch (Exception exception) {}
        } else {
            document = (Document)mongoCollection.find(Filters.eq((String)"_id", (Object)sFGUID2.toString())).first();
            if (document != null) {
                ArrayList arrayList3 = (ArrayList)document.get((Object)"tasks");
                for (Object e : arrayList3) {
                    arrayList.add((Integer)e);
                }
            }
        }
        if (document == null) {
            return null;
        }
        return arrayList;
    }
}

