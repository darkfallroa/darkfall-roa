// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.services;

import dfhost.services.NativeServices;
import dfhost.services.Refl;
import dfhost.services.SensorService;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

final class RelationService {
    static final boolean STRICT = Boolean.getBoolean("dfhost.services.relationStrict");
    static final boolean DIAG = Boolean.getBoolean("dfhost.services.relationDiag");
    static final int DIAG_INTERVAL_MS = Integer.getInteger("dfhost.services.relationDiagMs", 60000);
    static final int RELATION_SPACE = 0xFFFFFF2;
    static final int MAX_FOLLOW_DEPTH = 4;
    static final int LOG_FIRST = Integer.getInteger("dfhost.services.logRelations", 40);
    static final int F_DELETE = 1;
    static final int F_MODIFY = 2;
    static final int F_FLAG4 = 4;
    static final int F_FLAG8 = 8;
    static final int F_FLAG16 = 16;
    static final int F_FLAG32 = 32;
    static final int F_FLAG64 = 64;
    static final int F_DELTAPOS = 128;
    static final int F_DELTAROT = 256;
    static final int F_512 = 512;
    private final NativeServices s;
    private final Map<Long, Rel> byGuid = new HashMap<Long, Rel>();
    private final Map<Long, List<Rel>> byParent = new HashMap<Long, List<Rel>>();
    private final Map<Long, List<Rel>> byChild = new HashMap<Long, List<Rel>>();
    private int seq = 0;
    private int logged = 0;
    long created = 0L;
    long deleted = 0L;
    long modified = 0L;
    long notFound = 0L;
    long receipts = 0L;
    long noReceipt = 0L;
    long unknownType = 0L;
    long followed = 0L;
    long strictRejected = 0L;
    long acceptedUnknownParent = 0L;
    long acceptedUnknownChild = 0L;
    private final Set<Integer> lenientLoggedTypes = new HashSet<Integer>();
    private final Map<Integer, Integer> perType = new TreeMap<Integer, Integer>();
    private long lastDiagMs = 0L;
    private boolean inFollow = false;

    RelationService(NativeServices nativeServices) {
        this.s = nativeServices;
    }

    boolean handle(Object object, NativeServices.Stat stat) {
        int n = Refl.getInt(object, "jsf");
        Integer n2 = this.perType.get(n);
        this.perType.put(n, n2 == null ? 1 : n2 + 1);
        if (DIAG) {
            this.maybeDiag();
        }
        int n3 = 0;
        SFGUID sFGUID = null;
        boolean bl = true;
        switch (n) {
            case 782: {
                Rel rel2 = this.create(object, n);
                if (rel2 == null) {
                    n3 = -5;
                    sFGUID = RelationService.fallbackGuid(object);
                    break;
                }
                sFGUID = rel2.guid;
                break;
            }
            case 778: {
                Rel rel;
                Rel rel2 = (SFGUID)Refl.getOr(object, "RelationGUID", null);
                Rel rel3 = rel = rel2 == null ? null : this.byGuid.get(rel2.getGUID());
                if (rel == null) {
                    n3 = -5;
                    ++this.notFound;
                    sFGUID = RelationService.fallbackGuid(object);
                    if (this.logged >= LOG_FIRST) break;
                    ++this.logged;
                    NativeServices.log("relations: 778 clc for unknown relation " + rel2 + " dIO=" + Refl.getInt(object, "dIO") + " from " + Refl.getOr(object, "ada", null));
                    break;
                }
                int n4 = Refl.getInt(object, "dIO");
                sFGUID = rel.guid;
                if ((n4 & 1) != 0) {
                    this.remove(rel);
                    ++this.deleted;
                    if (this.logged >= LOG_FIRST) break;
                    ++this.logged;
                    NativeServices.log("relations: deleted " + rel);
                    break;
                }
                if ((n4 & 2) != 0) {
                    rel.flags = 0;
                    if ((n4 & 4) != 0) {
                        rel.flags = 1;
                    }
                    if ((n4 & 8) != 0) {
                        rel.flags |= 2;
                    }
                    if ((n4 & 0x10) != 0) {
                        rel.flags |= 4;
                        RelationService.readDeltaPos(object, rel);
                    }
                    if ((n4 & 0x20) != 0) {
                        rel.flags |= 8;
                        RelationService.readDeltaRot(object, rel);
                    }
                    if ((n4 & 0x40) != 0) {
                        rel.flags |= 0x10;
                        RelationService.readDeltaPos(object, rel);
                    }
                }
                if ((n4 & 0x80) != 0) {
                    RelationService.readDeltaPos(object, rel);
                }
                if ((n4 & 0x100) != 0) {
                    RelationService.readDeltaRot(object, rel);
                }
                ++this.modified;
                this.follow(rel, 0);
                break;
            }
            case 769: 
            case 771: {
                sFGUID = RelationService.fallbackGuid(object);
                break;
            }
            case 770: {
                ++this.unknownType;
                bl = false;
                this.s.unknown(object, "770 gqd is not handled by the native relation manager either");
                break;
            }
            case 783: {
                bl = false;
                break;
            }
            case 772: 
            case 773: 
            case 774: 
            case 775: 
            case 776: 
            case 777: 
            case 779: 
            case 780: 
            case 781: {
                Rel rel2 = this.create(object, n);
                sFGUID = rel2 != null ? rel2.guid : RelationService.fallbackGuid(object);
                break;
            }
            default: {
                ++this.unknownType;
                bl = false;
                this.s.unknown(object, "relation request type " + n + " has no native handler (Unknown Relation Request)");
            }
        }
        boolean bl2 = Refl.getBool(object, "awP");
        boolean bl3 = Refl.getBool(object, "jse");
        if (bl && (bl2 || bl3 && n3 != 0)) {
            Object object2 = Refl.newInstance("gbx");
            Refl.set(object2, "ada", Refl.getOr(object, "ada", null));
            Refl.set(object2, "pt", Refl.getOr(object, "GUID", null));
            Refl.set(object2, "ckF", sFGUID);
            Refl.set(object2, "cW", n3);
            ++this.receipts;
            ++this.s.requests.receipts;
            if (n3 != 0) {
                ++stat.failed;
            }
            ++stat.answered;
            this.s.sendResponse(object2);
        } else {
            ++this.noReceipt;
            ++stat.ignored;
        }
        return true;
    }

    private Rel create(Object object, int n) {
        int n2;
        Rel rel;
        SFGUID sFGUID;
        boolean bl;
        SFGUID sFGUID2 = (SFGUID)Refl.getOr(object, "amv", null);
        SFGUID sFGUID3 = (SFGUID)Refl.getOr(object, "amw", null);
        SFGUID sFGUID4 = (SFGUID)Refl.getOr(object, "ada", null);
        boolean bl2 = sFGUID2 != null && this.s.sensors.find(sFGUID2) != null;
        boolean bl3 = bl = sFGUID3 != null && this.s.sensors.find(sFGUID3) != null;
        if (sFGUID2 == null || sFGUID3 == null || STRICT && (!bl2 || !bl)) {
            ++this.strictRejected;
            if (this.logged < LOG_FIRST) {
                ++this.logged;
                NativeServices.log("relations: " + n + " create rejected (parent " + sFGUID2 + (bl2 ? "" : " unknown") + ", child " + sFGUID3 + (bl ? "" : " unknown") + ")");
            }
            return null;
        }
        if (!bl2 || !bl) {
            if (!bl2) {
                ++this.acceptedUnknownParent;
            }
            if (!bl) {
                ++this.acceptedUnknownChild;
            }
            if (this.lenientLoggedTypes.add(n)) {
                NativeServices.log("relations: " + n + " create ACCEPTED with an endpoint not in the index (parent " + sFGUID2 + (bl2 ? "" : " unknown") + ", child " + sFGUID3 + (bl ? "" : " unknown") + "; native answered -5, -Ddfhost.services.relationStrict=true does; counted as acceptedUnknownParent / acceptedUnknownChild in the report, logged once per type)");
            }
        }
        if (!RelationService.realGuid(sFGUID = (SFGUID)Refl.getOr(object, "RelationGUID", null))) {
            sFGUID = new SFGUID(NativeServices.OWN_NODE, 0xFFFFFF2, ++this.seq);
        }
        if ((rel = this.byGuid.get(sFGUID.getGUID())) != null) {
            this.remove(rel);
        }
        Rel rel2 = new Rel(sFGUID, n);
        rel2.parent = sFGUID2;
        rel2.child = sFGUID3;
        rel2.requester = sFGUID4;
        rel2.collider = Refl.has(object, "fWp") && Refl.getBool(object, "fWp");
        int n3 = n2 = Refl.has(object, "dIO") ? Refl.getInt(object, "dIO") : 0;
        if ((n2 & 4) != 0) {
            rel2.flags = 1;
        }
        if ((n2 & 8) != 0) {
            rel2.flags |= 2;
        }
        if ((n2 & 0x10) != 0) {
            rel2.flags |= 4;
        }
        if ((n2 & 0x20) != 0) {
            rel2.flags |= 8;
        }
        if ((n2 & 0x40) != 0) {
            rel2.flags |= 0x10;
        }
        RelationService.readDeltaPos(object, rel2);
        RelationService.readDeltaRot(object, rel2);
        this.byGuid.put(sFGUID.getGUID(), rel2);
        RelationService.index(this.byParent, sFGUID2, rel2);
        RelationService.index(this.byChild, sFGUID3, rel2);
        ++this.created;
        if (this.logged < LOG_FIRST) {
            ++this.logged;
            NativeServices.log("relations: created " + rel2 + (bl2 ? "" : " (parent not in the index)") + (bl ? "" : " (child not in the index)"));
        }
        this.follow(rel2, 0);
        return rel2;
    }

    private void remove(Rel rel) {
        this.byGuid.remove(rel.guid.getGUID());
        RelationService.unindex(this.byParent, rel.parent, rel);
        RelationService.unindex(this.byChild, rel.child, rel);
    }

    private static void index(Map<Long, List<Rel>> map2, SFGUID sFGUID, Rel rel) {
        if (sFGUID == null) {
            return;
        }
        List<Rel> list = map2.get(sFGUID.getGUID());
        if (list == null) {
            list = new ArrayList<Rel>(2);
            map2.put(sFGUID.getGUID(), list);
        }
        list.add(rel);
    }

    private static void unindex(Map<Long, List<Rel>> map2, SFGUID sFGUID, Rel rel) {
        if (sFGUID == null) {
            return;
        }
        List<Rel> list = map2.get(sFGUID.getGUID());
        if (list == null) {
            return;
        }
        list.remove(rel);
        if (list.isEmpty()) {
            map2.remove(sFGUID.getGUID());
        }
    }

    private static void readDeltaPos(Object object, Rel rel) {
        Object object2 = Refl.getOr(object, "DeltaPos", null);
        if (!(object2 instanceof SFVector3)) {
            return;
        }
        SFVector3 sFVector3 = (SFVector3)object2;
        if (Math.abs(sFVector3.x) > 32768.0f || Math.abs(sFVector3.y) > 32768.0f || Math.abs(sFVector3.z) > 32768.0f) {
            rel.dz = 0.0f;
            rel.dy = 0.0f;
            rel.dx = 0.0f;
        } else {
            rel.dx = sFVector3.x;
            rel.dy = sFVector3.y;
            rel.dz = sFVector3.z;
        }
        rel.hasDelta = true;
    }

    private static void readDeltaRot(Object object, Rel rel) {
        float f;
        float f2;
        float f3;
        Object object2 = Refl.getOr(object, "DeltaRot", null);
        if (object2 == null) {
            return;
        }
        float f4 = Refl.getFloat(object2, "x");
        float f5 = (float)Math.sqrt(f4 * f4 + (f3 = Refl.getFloat(object2, "y")) * f3 + (f2 = Refl.getFloat(object2, "z")) * f2 + (f = Refl.getFloat(object2, "jxk")) * f);
        if (f5 < 1.0E-6f || Float.isNaN(f5)) {
            rel.qz = 0.0f;
            rel.qy = 0.0f;
            rel.qx = 0.0f;
            rel.qw = 1.0f;
        } else {
            rel.qx = f4 / f5;
            rel.qy = f3 / f5;
            rel.qz = f2 / f5;
            rel.qw = f / f5;
        }
        rel.hasDelta = true;
    }

    private static SFGUID fallbackGuid(Object object) {
        Object object2 = Refl.getOr(object, "RelationGUID", null);
        if (!(object2 instanceof SFGUID)) {
            object2 = Refl.getOr(object, "amv", null);
        }
        return object2 instanceof SFGUID ? (SFGUID)object2 : null;
    }

    static boolean realGuid(SFGUID sFGUID) {
        if (sFGUID == null || sFGUID.getGUID() == 0L || sFGUID.getGUID() == -1L) {
            return false;
        }
        if (sFGUID.equals((Object)SFGUID.DUMMY_GUID)) {
            return false;
        }
        try {
            if (sFGUID.equals((Object)SFGUID.RESERVED_GUID)) {
                return false;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void parentMoved(SFGUID sFGUID) {
        if (sFGUID == null || this.byParent.isEmpty()) {
            return;
        }
        List<Rel> list = this.byParent.get(sFGUID.getGUID());
        if (list == null) {
            return;
        }
        if (this.inFollow) {
            return;
        }
        this.inFollow = true;
        try {
            for (Rel rel : new ArrayList<Rel>(list)) {
                this.follow(rel, 0);
            }
        }
        finally {
            this.inFollow = false;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void follow(Rel rel, int n) {
        if (n > 4 || rel.parent == null || rel.child == null || rel.parent.equals((Object)rel.child)) {
            return;
        }
        SensorService.Obj obj = this.s.sensors.find(rel.parent);
        if (obj == null) {
            return;
        }
        float[] fArray = RelationService.rotate(obj.qx, obj.qy, obj.qz, obj.qw, rel.dx, rel.dy, rel.dz);
        float f = obj.x + fArray[0];
        float f2 = obj.y + fArray[1];
        float f3 = obj.z + fArray[2];
        float[] fArray2 = RelationService.mul(obj.qx, obj.qy, obj.qz, obj.qw, rel.qx, rel.qy, rel.qz, rel.qw);
        boolean bl = this.inFollow;
        this.inFollow = true;
        try {
            if (this.s.sensors.find(rel.child) != null) {
                this.s.sensors.objectMoved(rel.child, f, f2, f3, fArray2[0], fArray2[1], fArray2[2], fArray2[3]);
                ++this.followed;
            }
        }
        finally {
            this.inFollow = bl;
        }
        List<Rel> list = this.byParent.get(rel.child.getGUID());
        if (list != null) {
            for (Rel rel2 : new ArrayList<Rel>(list)) {
                this.follow(rel2, n + 1);
            }
        }
    }

    static float[] rotate(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        float f8 = f * f + f2 * f2 + f3 * f3 + f4 * f4;
        if (f8 < 1.0E-6f || Math.abs(f8 - 1.0f) > 0.5f) {
            return new float[]{f5, f6, f7};
        }
        float f9 = f2 * f7 - f3 * f6;
        float f10 = f3 * f5 - f * f7;
        float f11 = f * f6 - f2 * f5;
        float f12 = f2 * f11 - f3 * f10;
        float f13 = f3 * f9 - f * f11;
        float f14 = f * f10 - f2 * f9;
        return new float[]{f5 + 2.0f * (f4 * f9 + f12), f6 + 2.0f * (f4 * f10 + f13), f7 + 2.0f * (f4 * f11 + f14)};
    }

    static float[] mul(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        return new float[]{f4 * f5 + f * f8 + f2 * f7 - f3 * f6, f4 * f6 - f * f7 + f2 * f8 + f3 * f5, f4 * f7 + f * f6 - f2 * f5 + f3 * f8, f4 * f8 - f * f5 - f2 * f6 - f3 * f7};
    }

    synchronized Rel relation(SFGUID sFGUID) {
        return sFGUID == null ? null : this.byGuid.get(sFGUID.getGUID());
    }

    synchronized List<Rel> childrenOf(SFGUID sFGUID) {
        List<Rel> list = sFGUID == null ? null : this.byParent.get(sFGUID.getGUID());
        return list == null ? new ArrayList<Rel>() : new ArrayList<Rel>(list);
    }

    synchronized List<Rel> parentsOf(SFGUID sFGUID) {
        List<Rel> list = sFGUID == null ? null : this.byChild.get(sFGUID.getGUID());
        return list == null ? new ArrayList<Rel>() : new ArrayList<Rel>(list);
    }

    synchronized int count() {
        return this.byGuid.size();
    }

    String report() {
        return "relations: live=" + this.byGuid.size() + " created=" + this.created + " deleted=" + this.deleted + " modified=" + this.modified + " notFound=" + this.notFound + " rejected=" + this.strictRejected + " acceptedUnknownParent=" + this.acceptedUnknownParent + " acceptedUnknownChild=" + this.acceptedUnknownChild + " receipts=" + this.receipts + " noReceipt=" + this.noReceipt + " unknownType=" + this.unknownType + " follows=" + this.followed + " perType=" + this.perType + (STRICT ? " strict" : "");
    }

    private void maybeDiag() {
        long l = System.currentTimeMillis();
        if (l - this.lastDiagMs < (long)DIAG_INTERVAL_MS) {
            return;
        }
        this.lastDiagMs = l;
        try {
            NativeServices.log(RelationService.diag(3));
        }
        catch (Throwable throwable) {
            NativeServices.log("relations: diag failed: " + throwable);
        }
    }

    static String diagnose(int n) {
        try {
            return RelationService.diag(n);
        }
        catch (Throwable throwable) {
            return "relations diag: failed " + throwable;
        }
    }

    static String diag(int n) throws Exception {
        Map map2;
        Object object;
        StringBuilder stringBuilder = new StringBuilder("relations diag:");
        Object object2 = Class.forName("jtq").getMethod("bUz", new Class[0]).invoke(null, new Object[0]);
        Map map3 = (Map)Refl.get(object2, "jQB");
        Object object3 = map3.get(Refl.getStatic("jtq", "jQv"));
        if (object3 == null && (object = map3.get(Refl.getStatic("jtq", "jQs"))) != null) {
            object3 = Refl.getOr(object, "gcl", null);
        }
        if (object3 == null) {
            return stringBuilder.append(" no SFObjectSpaceManager (modules=" + map3.keySet() + ")").toString();
        }
        object = (Map)Refl.get(object3, "aFv");
        stringBuilder.append(" object spaces=" + object.size());
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        boolean bl = false;
        int n6 = 0;
        int n7 = 0;
        int n8 = 0;
        ArrayList arrayList = new ArrayList(object.values());
        Object var15_15 = null;
        block0: for (Object object4 : arrayList) {
            Object object52;
            Object object62;
            Object object72;
            Map<Integer, Integer> map4;
            Object object8;
            Object object9;
            Object object10;
            Serializable serializable;
            Object object112;
            map2 = (Map)Refl.get(object4, "hJm");
            int n9 = 0;
            int n10 = 0;
            int n11 = 0;
            TreeMap<Integer, Integer> treeMap = new TreeMap<Integer, Integer>();
            for (Object object112 : new ArrayList(map2.values())) {
                int n12 = (Integer)object112.getClass().getMethod("getObjectType", new Class[0]).invoke(object112, new Object[0]);
                serializable = (Integer)treeMap.get(n12);
                treeMap.put(n12, serializable == null ? 1 : (Integer)serializable + 1);
                if (n12 == 65) {
                    ++n9;
                    continue;
                }
                if (n12 == 68) {
                    ++n10;
                    continue;
                }
                if (n12 != 96) continue;
                ++n11;
            }
            n4 += n9;
            n5 += n10;
            Object object12 = Refl.getOr(object4, "hJy", null);
            object112 = Refl.getOr(object4, "hJz", null);
            if (object112 != null) {
                var15_15 = object112;
            }
            if (n9 == 0 && n11 == 0) continue;
            ++n3;
            if (n2++ >= n) continue;
            Object object13 = object4.getClass().getMethod("getGUID", new Class[0]).invoke(object4, new Object[0]);
            stringBuilder.append("\n   space " + object13 + ": objects=" + map2.size() + " (65 inn=" + n9 + ", 68 quest=" + n10 + ", 96 vendor=" + n11 + ") byType=" + treeMap);
            stringBuilder.append("\n      filters: ato=" + (object12 != null) + " kez=" + (object112 != null));
            serializable = new HashMap();
            if (object12 != null) {
                Object object14;
                object10 = Refl.get(object12, "bhf");
                object9 = (Map)Refl.get(object10, "cOY");
                object8 = (List)Refl.get(object12, "bhg");
                map4 = new TreeMap();
                for (Object object72 : new ArrayList(object9.values())) {
                    int n13 = (Integer)object72.getClass().getMethod("getRelationType", new Class[0]).invoke(object72, new Object[0]);
                    object14 = (Integer)map4.get(n13);
                    map4.put(n13, object14 == null ? 1 : (Integer)object14 + 1);
                    serializable.put(object72.getClass().getMethod("getGUID", new Class[0]).invoke(object72, new Object[0]), object72);
                }
                stringBuilder.append("\n      ato relations (bsz.cOY)=" + object9.size() + " byRelationType=" + map4 + " pending(bhg)=" + object8.size());
                if (!object8.isEmpty()) {
                    int n14 = 0;
                    object72 = new ArrayList(object8).iterator();
                    while (object72.hasNext()) {
                        Object e = object72.next();
                        if (n14++ >= 6) break;
                        object14 = e.getClass().getMethod("rG", new Class[0]).invoke(e, new Object[0]);
                        object62 = e.getClass().getMethod("rH", new Class[0]).invoke(e, new Object[0]);
                        Object object15 = object4.getClass().getMethod("br", SFGUID.class).invoke(object4, object14);
                        object52 = object4.getClass().getMethod("br", SFGUID.class).invoke(object4, object62);
                        stringBuilder.append("\n         pending " + e + " start=" + (object15 == null ? "MISSING" : object15.getClass().getName()) + " end=" + (object52 == null ? "MISSING" : object52.getClass().getName()));
                    }
                }
            }
            if (object112 == null) continue;
            object10 = (List)Refl.get(object112, "kob");
            object9 = Refl.get(object112, "knX");
            object8 = (Map)Refl.get(object9, "bpt");
            map4 = (Map)Refl.get(object9, "bpu");
            Map map5 = (Map)object8.get(object13);
            object72 = (Map)map4.get(object13);
            TreeMap<Integer, Integer> treeMap2 = new TreeMap<Integer, Integer>();
            if (map5 != null) {
                for (Object object62 : new ArrayList(map5.values())) {
                    int n15 = (Integer)object62.getClass().getMethod("getObjectType", new Class[0]).invoke(object62, new Object[0]);
                    object52 = (Integer)treeMap2.get(n15);
                    treeMap2.put(n15, object52 == null ? 1 : object52.intValue() + 1);
                }
            }
            int n16 = 0;
            object62 = new ArrayList(object10).iterator();
            while (object62.hasNext()) {
                Object e = object62.next();
                object52 = (SFGUID)e.getClass().getMethod("getGUID", new Class[0]).invoke(e, new Object[0]);
                if (object52 == null || !object52.getOSGUID().equals(object13)) continue;
                ++n16;
            }
            stringBuilder.append("\n      kez: pending registrations (kob) here=" + n16 + " of " + object10.size() + " | state objects (aye.bpt)=" + (map5 == null ? 0 : map5.size()) + " byType=" + treeMap2 + " | relation state objects (aye.bpu)=" + (object72 == null ? 0 : object72.size()));
            int n17 = 0;
            for (Object object52 : serializable.values()) {
                int n18 = (Integer)object52.getClass().getMethod("getRelationType", new Class[0]).invoke(object52, new Object[0]);
                if (n18 != 1033 && n18 != 1029 && n18 != 1030) continue;
                if (n17++ >= 8) continue block0;
                SFGUID sFGUID = (SFGUID)object52.getClass().getMethod("rG", new Class[0]).invoke(object52, new Object[0]);
                SFGUID sFGUID2 = (SFGUID)object52.getClass().getMethod("rH", new Class[0]).invoke(object52, new Object[0]);
                SFGUID sFGUID3 = (SFGUID)object52.getClass().getMethod("getGUID", new Class[0]).invoke(object52, new Object[0]);
                Object object16 = object9.getClass().getMethod("cs", SFGUID.class).invoke(object9, sFGUID3);
                Object object17 = object9.getClass().getMethod("cn", SFGUID.class).invoke(object9, sFGUID);
                Object object18 = object9.getClass().getMethod("cn", SFGUID.class).invoke(object9, sFGUID2);
                Object object19 = object4.getClass().getMethod("br", SFGUID.class).invoke(object4, sFGUID);
                Object object20 = object4.getClass().getMethod("br", SFGUID.class).invoke(object4, sFGUID2);
                stringBuilder.append("\n         rel " + n18 + " " + sFGUID3 + " " + sFGUID + " -> " + sFGUID2 + ": relationSO=" + (object16 != null) + " startSO=" + (object17 == null ? "none" : object17.getClass().getName()) + " endSO=" + (object18 == null ? "none" : object18.getClass().getName()) + " startObj=" + (object19 == null ? "none" : object19.getClass().getName()) + " endObj=" + (object20 == null ? "none" : object20.getClass().getName()));
            }
        }
        if (var15_15 != null) {
            Object object4;
            Object object21 = Refl.get(var15_15, "knX");
            object4 = (Map)Refl.get(object21, "bpt");
            map2 = (Map)Refl.get(object21, "bpu");
            for (Object v2 : object4.values()) {
                n7 += ((Map)v2).size();
            }
            for (Object v3 : map2.values()) {
                n6 += ((Map)v3).size();
            }
            n8 = ((List)Refl.get(var15_15, "kob")).size();
        }
        stringBuilder.append("\n   totals: spaces with 65/96=" + n3 + " objects 65=" + n4 + " 68=" + n5 + " | kez state objects=" + n7 + " relation state objects=" + n6 + " pending kob=" + n8);
        return stringBuilder.toString();
    }

    static final class Rel {
        final SFGUID guid;
        final int requestType;
        SFGUID parent;
        SFGUID child;
        SFGUID requester;
        int flags;
        boolean collider;
        float dx;
        float dy;
        float dz;
        float qx;
        float qy;
        float qz;
        float qw = 1.0f;
        boolean hasDelta;
        long createdMs = System.currentTimeMillis();

        Rel(SFGUID sFGUID, int n) {
            this.guid = sFGUID;
            this.requestType = n;
        }

        public String toString() {
            return "rel{" + this.guid + " type=" + this.requestType + " parent=" + this.parent + " child=" + this.child + " flags=" + this.flags + (this.collider ? " collider" : "") + (this.hasDelta ? " dPos=[" + this.dx + "," + this.dy + "," + this.dz + "] dRot=[" + this.qx + "," + this.qy + "," + this.qz + "," + this.qw + "]" : "") + "}";
        }
    }
}

