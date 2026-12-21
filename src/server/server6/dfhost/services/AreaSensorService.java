package dfhost.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import spenefett.util.SFGUID;
import spenefett.util.SFVector3;























final class AreaSensorService {
    private final NativeServices s;
    static final float MIN_INTERVAL = 0.1f;
    static final double MAX_LIFE = Double.parseDouble(System.getProperty("dfhost.areaSensor.maxLifeSec", "600"));

    static final class Area {
        SFGUID guid, ada, attached;
        float x, y, z, radius, interval;
        boolean reachable;
        double next, born = -1;
        Map<Long, SFGUID> inside = new LinkedHashMap<Long, SFGUID>();
        int reports;
        public String toString() { return "area{" + guid + " for " + ada + (attached != null ? " on " + attached : String.format(" at [%.1f,%.1f,%.1f]", x, y, z)) + " r=" + radius + (reachable ? " reachable" : "") + "}"; }
    }

    private final Map<Long, Area> areas = new HashMap<Long, Area>();
    private int seq = 0, logged = 0;
    long created, deleted, reports, entered, expired;

    AreaSensorService(NativeServices s) { this.s = s; }



    static final float BODY_REACH = Float.parseFloat(System.getProperty("dfhost.areaSensor.bodyReach",
            Boolean.getBoolean("dfhost.hitbox.faithful") && Boolean.getBoolean("dfhost.melee.faithful") ? System.getProperty("dfhost.hitbox.lineReach", "32") : "3"));
    static float bodyReach() { return BODY_REACH; }

    static boolean handles(int type) { return type == 543 || type == 544; }

    synchronized boolean owns(Object req) {
        Object ab = Refl.getOr(req, "ab", null);
        return ab instanceof SFGUID && areas.containsKey(((SFGUID) ab).getGUID());
    }


    boolean handle(Object req, NativeServices.Stat st) {
        int type = Refl.getInt(req, "jsf");
        Object receipt = null;
        String line;
        synchronized (this) {
            SFGUID ada = (SFGUID) Refl.getOr(req, "ada", null);
            Object abo = Refl.getOr(req, "ab", null);
            SFGUID ab = abo instanceof SFGUID ? (SFGUID) abo : null;
            boolean awP = Refl.getBool(req, "awP");
            if (type == 535) {
                Area a = ab == null ? null : areas.remove(ab.getGUID());
                deleted++;
                line = "area sensor: deleted " + a + " after " + (a == null ? 0 : a.reports) + " report(s)";
                if (awP) receipt = fwe(ada, req, ab, NativeServices.SF_OK);
            } else {
                Area a = new Area();
                boolean allocate = Refl.getBool(req, "V") || ab == null || ab.equals(SFGUID.RESERVED_GUID);
                a.guid = allocate ? newGuid() : ab;
                a.ada = ada;
                a.radius = Refl.getFloat(req, "Radius");
                a.interval = Math.max(MIN_INTERVAL, Refl.getFloat(req, "emH"));
                a.reachable = Refl.getInt(req, "eiI") > 0;
                if (type == 544) {
                    Object p = Refl.getOr(req, "ggh", null);
                    if (p instanceof SFVector3) { a.x = ((SFVector3) p).x; a.y = ((SFVector3) p).y; a.z = ((SFVector3) p).z; }
                } else {
                    a.attached = (SFGUID) Refl.getOr(req, "dzd", null);
                }
                areas.put(a.guid.getGUID(), a);
                created++;
                line = "area sensor: created " + a + " (" + (type == 544 ? "544 fzb placed" : "543 ick attached") + ")";
                if (awP) receipt = fwe(ada, req, a.guid, NativeServices.SF_OK);
            }
        }
        if (logged < 60) { logged++; NativeServices.log(line); }
        st.answered++;
        if (receipt != null) s.sendResponse(receipt);
        return true;
    }

    private Object fwe(SFGUID ada, Object req, SFGUID sensor, int result) {
        Object r = Refl.newInstance("fwe");
        Refl.set(r, "ada", ada);
        Refl.set(r, "pt", Refl.getOr(req, "GUID", null));
        Refl.set(r, "ckF", sensor);
        Refl.set(r, "cW", Integer.valueOf(result));
        return r;
    }

    private SFGUID newGuid() {
        seq = (seq + 1) & 0xFFFFF;
        if (seq == 0) seq = 1;
        return new SFGUID(NativeServices.OWN_NODE, 0xFFFFFF3, seq);
    }


    void tick(double t) {
        List<Object> out = null;
        synchronized (this) {
            if (areas.isEmpty()) return;
            List<Long> dead = null;
            for (Map.Entry<Long, Area> e : areas.entrySet()) {
                Area a = e.getValue();
                if (a.born < 0) { a.born = t; a.next = t; }
                if (t - a.born > MAX_LIFE) { if (dead == null) dead = new ArrayList<Long>(); dead.add(e.getKey()); continue; }
                if (t < a.next) continue;
                a.next = t + a.interval;
                if (a.attached != null) {
                    SensorService.Obj c = s.sensors.objectByEngineOrOwner(a.attached);
                    if (c == null) continue;
                    a.x = c.x; a.y = c.y; a.z = c.z;
                }
                Map<Long, SFGUID> now = new LinkedHashMap<Long, SFGUID>();
                List<SensorService.Obj> objs = new ArrayList<SensorService.Obj>();



                for (SensorService.Obj ob : s.sensors.objectsWithin(a.x, a.y, a.z, a.radius + bodyReach())) {
                    if (ob.remoteReplica) continue;
                    SFGUID own = ob.owner != null ? ob.owner : ob.engine;
                    if (a.attached != null && (RequestService.sameObject(own, a.attached) || RequestService.sameObject(ob.engine, a.attached))) continue;
                    long key = own.getGUID();
                    if (now.containsKey(key)) continue;
                    if (RequestService.bodyDistance(a.x, a.y, a.z, ob) > a.radius) continue;
                    if (a.reachable && !RequestService.reachable(a.x, a.y, a.z, ob)) continue;
                    now.put(key, own);
                    objs.add(ob);
                }
                List<SFGUID> left = new ArrayList<SFGUID>();
                for (Map.Entry<Long, SFGUID> in : a.inside.entrySet()) if (!now.containsKey(in.getKey())) left.add(in.getValue());
                for (Long k : now.keySet()) if (!a.inside.containsKey(k)) entered++;
                a.inside = now;
                if (objs.isEmpty() && left.isEmpty()) continue;
                int n = objs.size();
                SFGUID[] egu = new SFGUID[n];
                int[] egv = new int[n];
                SFVector3[] egw = new SFVector3[n];
                for (int i = 0; i < n; i++) { SensorService.Obj ob = objs.get(i); egu[i] = ob.owner != null ? ob.owner : ob.engine; egv[i] = ob.type; egw[i] = ob.pos(); }
                Object r = Refl.newInstance("cxy");
                Refl.set(r, "ada", a.ada);
                Refl.set(r, "ckF", a.guid);
                Refl.set(r, "cW", Integer.valueOf(NativeServices.SF_OK));
                Refl.set(r, "egu", egu);
                Refl.set(r, "egv", egv);
                Refl.set(r, "egw", egw);
                Refl.set(r, "egx", left.toArray(new SFGUID[left.size()]));
                a.reports++; reports++;
                if (out == null) out = new ArrayList<Object>();
                out.add(r);
                if (logged < 60) { logged++; NativeServices.log("area sensor: report " + a + " -> " + n + " inside, " + left.size() + " left" + (n > 0 ? " first " + egu[0] + " type " + egv[0] : "")); }
            }
            if (dead != null) for (Long k : dead) { areas.remove(k); expired++; }
        }
        if (out != null) for (Object r : out) s.sendResponse(r);
    }

    synchronized String report() {
        return "area sensors: live=" + areas.size() + " created=" + created + " deleted=" + deleted + " expired=" + expired + " reports=" + reports + " entered=" + entered;
    }
}
