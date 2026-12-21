package dfhost.services;

import java.util.HashMap;
import java.util.Map;

import spenefett.util.SFGUID;
import spenefett.util.SFVector3;


















final class RequestService {
    private final NativeServices s;

    static final Map<Integer, String> FAMILY_RECEIPT = new HashMap<Integer, String>();
    static {
        FAMILY_RECEIPT.put(256, "ny");
        FAMILY_RECEIPT.put(512, "fwe");
        FAMILY_RECEIPT.put(768, "gbx");
        FAMILY_RECEIPT.put(1024, "agy");
        FAMILY_RECEIPT.put(1280, "eht");
        FAMILY_RECEIPT.put(1536, "jng");
        FAMILY_RECEIPT.put(1792, "aig");
        FAMILY_RECEIPT.put(2304, "djr");
        FAMILY_RECEIPT.put(2560, "ii");
    }
    int receipts = 0, fireAndForget = 0, conditional = 0, parking = 0, rayCasts = 0, discQueries = 0, discHits = 0, lineQueries = 0, lineHits = 0;

    static final float LINE_EYE = Float.parseFloat(System.getProperty("dfhost.staticWorld.lineEye", "1.0"));

    static final float HOUSE_HALF_HEIGHT = 8f;

    static float probeLanding(float ground, float water, float top, float length) {
        if (!Float.isFinite(top) || !Float.isFinite(length) || length <= 0) return Float.NaN;
        float bottom = top - length;
        if (!Float.isFinite(ground) || ground > top || ground < bottom) ground = Float.NaN;
        if (Float.isFinite(water) && water <= top && water >= bottom
                && (Float.isNaN(ground) || water > ground)) return water;
        return ground;
    }



    static float houseRadius(int type) {
        switch (type) {
            case 103187: case 103182: return 8.2f;
            case 103188: case 103183: return 10.5f;
            case 103189: case 103184: return 11.6f;
            case 103190: case 103185: return 13.4f;
            case 103493: case 103494: return 16.2f;
            default: return 0f;
        }
    }
    static final long PROBE_WAIT_MS = Long.getLong("dfhost.staticWorld.probeWaitMs",
            NativeServices.OWN_NODE >= 300 && NativeServices.OWN_NODE < 400 ? 1000L : 0L).longValue();
    int lineOccluded = 0, probeStatic = 0, losOccluded = 0;
    private int typedLogged = 0;
    static final int TYPED_LOG = Integer.getInteger("dfhost.services.typedLog", 60).intValue();
    private void typedLog(String what) { if (typedLogged < TYPED_LOG) { typedLogged++; NativeServices.log("services: typed answer " + what); } }
    String typedReport() { return "typed answers: parking=" + parking + " rayCasts=" + rayCasts + " discQueries=" + discQueries + " (with hits " + discHits + (DISC_VERBOSE ? ", sector " + discSector + ", rayFan " + discRayFan : "") + ") lineQueries=" + lineQueries + " (stopped by static " + lineOccluded + ") groundProbesOnStatic=" + probeStatic + " losBlockedByStatic=" + losOccluded + " receipts=" + receipts + " fireAndForget=" + fireAndForget + (MELEE_FAITHFUL ? " collisionSwaps=" + collisionSwaps : "") + " | " + areaReport() + (los != null ? " | " + los.report() : "") + (disc != null ? " | " + disc.report() : ""); }














    static final boolean MELEE_FAITHFUL = Boolean.getBoolean("dfhost.melee.faithful");
    static final boolean DISC_RAY_FAN = Boolean.getBoolean("dfhost.disc.rayFan") || MELEE_FAITHFUL;
    static final int DISC_LOG = Integer.getInteger("dfhost.disc.log", 0).intValue();
    static final boolean DISC_VERBOSE = DISC_RAY_FAN || DISC_LOG > 0;
    private int discLogged = 0;
    private int playerRayTraces;
    private int clientContactTraces;
    private int mobRayViewTraces;
    int discSector = 0, discRayFan = 0;
    private void discLog(String what) { if (discLogged < DISC_LOG) { discLogged++; NativeServices.log("services: " + what); } }
    private final DiscService disc;
    private final ShooterService.LiquidSurface liquidSurface;
    RequestService(NativeServices s) {
        this(s, Ground::liquidHeight);
    }
    RequestService(NativeServices s, ShooterService.LiquidSurface liquidSurface) {
        this.s = s;
        this.liquidSurface = liquidSurface;
        this.disc = DISC_RAY_FAN ? new DiscService(s) : null;
        if (DISC_VERBOSE) NativeServices.log("services: melee disc 2821 answered by " + (DISC_RAY_FAN ? "the 3D ray fan (DiscService, dfhost.disc.rayFan=true)"
                : "the 32-bit sector test (main RequestService, dfhost.disc.rayFan=false)"));
        if (MELEE_FAITHFUL) NativeServices.log("services: melee faithful mode ON (dfhost.melee.faithful=true): ray fan + structures + fallback bodies, front/back on line / sphere / missile hits");
        if (disc != null) disc.loaded();
    }
    LosService los;

    DiscService disc() { return disc; }
    int collisionSwaps = 0;

    boolean handle(Object req, NativeServices.Stat st) {
        int type = Refl.getInt(req, "jsf");
        boolean receipt = Refl.getBool(req, "awP");
        boolean conditionalReceipt = Refl.getBool(req, "jse");

        if (type == 1035 && !receipt) {
            st.ignored++;
            return true;
        }





        if (type == 3353 && MELEE_FAITHFUL && disc != null && Refl.cls("oc") != null) {
            SFGUID bT = (SFGUID) Refl.getOr(req, "bT", null);
            Object scheme = Refl.getOr(req, "hQn", null);
            disc.posture(bT, scheme instanceof String ? (String) scheme : null, bT == null ? null : s.sensors.objectByEngine(bT));
            Object r = Refl.newInstance("oc");
            Refl.set(r, "ada", Refl.getOr(req, "ada", null));
            Refl.set(r, "pt", Refl.getOr(req, "GUID", null));
            Refl.set(r, "cW", NativeServices.SF_OK);
            Refl.set(r, "IS", Boolean.TRUE);
            collisionSwaps++; typedLog("3353 collision scheme " + scheme + " for " + bT + " -> 5385 oc IS=true");
            st.answered++;
            s.sendResponse(r);
            return true;
        }






        if (type == 1040 && Refl.cls("avr") != null) {
            Object r = Refl.newInstance("avr");
            Refl.set(r, "ada", Refl.getOr(req, "ada", null));
            Refl.set(r, "pt", Refl.getOr(req, "GUID", null));
            Refl.set(r, "ckF", engineGuid(req));
            Refl.set(r, "cW", NativeServices.SF_OK);




            SensorService.Obj me = s.sensors.objectByEngine(engineGuid(req));
            if (me != null) {
                Refl.set(r, "blj", Boolean.TRUE);
                Refl.set(r, "blk", new SFVector3(me.x, me.y, me.z));
                Refl.set(r, "bll", Refl.newInstance("jei"));
                Refl.set(r, "blm", Boolean.FALSE);
            } else {
                Refl.set(r, "blj", Boolean.FALSE);
            }
            parking++; typedLog("1040 parking for " + Refl.getOr(req, "ada", null) + " -> " + Refl.getOr(r, "blk", "keep stored position"));
            st.answered++;
            s.sendResponse(r);
            return true;
        }




        if (type == 2818 && Refl.cls("bpi") != null) {
            Object r = Refl.newInstance("bpi");
            Refl.set(r, "ada", Refl.getOr(req, "ada", null));
            Refl.set(r, "pt", Refl.getOr(req, "GUID", null));
            Refl.set(r, "cW", NativeServices.SF_OK);
            Object gs = Refl.getOr(req, "GS", null);
            Object dir = Refl.getOr(req, "Direction", null);
            float len = Refl.getFloat(req, "Length");
            int rayKind = Refl.getInt(req, "erM");
            boolean nexusFloor = rayKind==2 && Refl.getInt(req,"erN")==2 && len==0.75f
                && dir instanceof SFVector3 && ((SFVector3)dir).x==0 && ((SFVector3)dir).z==0
                && ((SFVector3)dir).y==-1;




            if (rayKind == 2 && !nexusFloor && gs instanceof SFVector3 && dir instanceof SFVector3 && len > 0) {
                SFVector3 o = (SFVector3) gs;
                float[] d = rotate((SFVector3) dir, Refl.getOr(req, "Rotation", null));
                float mx = o.x + d[0] * len * 0.5f, my = o.y + d[1] * len * 0.5f, mz = o.z + d[2] * len * 0.5f;
                SFGUID ada = (SFGUID) Refl.getOr(req, "ada", null);



                float wallT = len;
                boolean worldTarget = Refl.getInt(req, "erN") == 4;
                CastMotion.Release rayRelease = worldTarget && CastMotion.RAYS ? CastMotion.takeRay(req, System.nanoTime()) : null;
                CastMotion.MeleeView swing = worldTarget && disc != null ? CastMotion.takeMelee(req, System.nanoTime()) : null;


                dfhost.terrain.StaticWorld.Hit wall = Ground.STATIC ? Ground.staticRay(o.x, o.y + (worldTarget ? 0 : LINE_EYE), o.z, d[0], d[1], d[2], len, 0L) : null;
                if (wall != null) { wallT = wall.t; lineOccluded++; }







                float groundT = Float.MAX_VALUE;
                if (worldTarget) {
                    groundT = terrainCrossing(o.x, o.y, o.z, d[0], d[1], d[2], len);
                    ShooterService.Shot ray = new ShooterService.Shot();
                    ray.lx=o.x;ray.ly=o.y;ray.lz=o.z;
                    float[] water=ShooterService.liquidHit(ray,d[0]*len,d[1]*len,d[2]*len,len,liquidSurface);
                    if(water!=null&&water[0]<groundT)groundT=water[0];
                    if (wall != null && wall.t < groundT) groundT = wall.t;
                    if (groundT < wallT) wallT = groundT;
                }
                java.util.List<Object[]> hits = new java.util.ArrayList<Object[]>();
                for (SensorService.Obj ob : s.sensors.objectsWithin(mx, my, mz, len * 0.5f + (worldTarget ? 16f : 2f))) {


                    if (ob.remoteReplica) continue;
                    if (ada != null && ob.owner != null && ada.getObjectSpaceGUID() == ob.owner.getObjectSpaceGUID() && ada.getNodeID() == ob.owner.getNodeID()) continue;
                    if (downedPlayer(ob.type)) {

                        float t = downedEntry(o, d, Math.min(len, wallT), ob.x, ob.y, ob.z);
                        if (!Float.isNaN(t)) hits.add(new Object[] {Float.valueOf(t), ob,
                                new SFVector3(o.x+d[0]*t, o.y+d[1]*t, o.z+d[2]*t)});
                        continue;
                    }
                    DiscService.Body body = worldTarget && disc != null ? disc.missileBody(ob) : null;
                    if (body != null) {
                        SFVector3 actorOrigin = o;
                        boolean mobViewUsed = false;
                        if (swing != null && body.box == null) {
                            SFVector3 pose = CastMotion.meleePose(s.sensors, disc, ob, swing);
                            if (pose != null) actorOrigin = new SFVector3(o.x + ob.x - pose.x, o.y + ob.y - pose.y, o.z + ob.z - pose.z);
                        } else if (rayRelease != null && rayRelease.targeted) {
                            actorOrigin = CastMotion.targetedSpellOrigin(s.sensors, ob, body, o, rayRelease, disc.playerBody(ob));
                        } else if (body.box == null && rayRelease != null &&
                                (ob.aiMovementStream || ob.rayPoses != null || ob.playerRayPoses != null)) {
                            SFVector3 mobView = CastMotion.streamedMobRayOrigin(s.sensors, ob, o, rayRelease);
                            mobViewUsed = mobView != null;
                            actorOrigin = mobView != null ? mobView : CastMotion.playerRayOrigin(s.sensors, ob, o, rayRelease);
                        }
                        float t = DiscService.bodyRay(body, ob, actorOrigin, d, Math.min(len, wallT));
                        if (mobViewUsed && mobRayViewTraces < 24) {
                            mobRayViewTraces++;
                            NativeServices.log("mob ray: history on " + ob.engine + " rtt=" + rayRelease.measuredRtt
                                    + "ms shift=" + SFVector3.distance(o, actorOrigin) + "m " + (Float.isNaN(t) ? "miss" : "hit"));
                        }
                        if (rayRelease != null && rayRelease.contact != null && body.box == null
                                && disc.playerBody(ob)
                                && ob.owner.getObjectSpaceGUID() == rayRelease.contact.target) {
                            float contactT = rayRelease.contact.mm / 1000f;
                            if (contactT <= Math.min(len, wallT)) {
                                SFVector3 point = new SFVector3(o.x + d[0]*contactT, o.y + d[1]*contactT, o.z + d[2]*contactT);


                                float dx = point.x - ob.x, dy = point.y - (ob.y + 1f), dz = point.z - ob.z;
                                if (dx*dx + dy*dy + dz*dz <= 3.25f*3.25f) {
                                    t = contactT;
                                    if (clientContactTraces++ < 128) NativeServices.log("pvp ray: accepted client contact at " + contactT
                                            + "m on body " + ob.engine + "; ordinary server trace=" +
                                            (Float.isNaN(DiscService.bodyRay(body, ob, actorOrigin, d, Math.min(len, wallT))) ? "miss" : "hit"));
                                }
                            }
                        }
                        if (rayRelease != null && !rayRelease.targeted && Float.isNaN(t)) {
                            float limit = Math.min(len, wallT);
                            SFVector3 observed = CastMotion.mobContactOrigin(s.sensors, ob, body, o, d, limit, rayRelease);
                            if (observed != null) {
                                actorOrigin = observed;
                                t = DiscService.bodyRay(body, ob, actorOrigin, d, limit);
                                if (clientContactTraces++ < 128) NativeServices.log("mob ray: confirmed observed contact on " + ob.engine + " at " + t + "m");
                            }
                        }
                        if (rayRelease != null && !rayRelease.targeted && CastMotion.PLAYER_PLAYBACK && ob.playerRayPoses != null && playerRayTraces < 48) {
                            playerRayTraces++;
                            SFVector3 old = CastMotion.actorRayOrigin(s.sensors, ob, o, rayRelease.rewindTime());
                            float oldT = DiscService.bodyRay(body, ob, old, d, Math.min(len, wallT));
                            NativeServices.log("pvp ray: playback=" + (Float.isNaN(t) ? "miss" : "hit")
                                    + " old rewind=" + (Float.isNaN(oldT) ? "miss" : "hit") + " rtt=" + rayRelease.rtt
                                    + "ms target-time=" + (rayRelease.playerViewTime()-rayRelease.time)/1_000_000L
                                    + "ms offset=" + SFVector3.distance(o, actorOrigin) + "m cover-limit=" + wallT
                                    + "m shape=" + body.name);
                        }
                        if (!Float.isNaN(t)) hits.add(new Object[] {Float.valueOf(t), ob,
                                new SFVector3(o.x+d[0]*t, o.y+d[1]*t, o.z+d[2]*t), actorOrigin});
                        continue;
                    }
                    float vx = ob.x - o.x, vy = ob.y - o.y, vz = ob.z - o.z;
                    float t = vx * d[0] + vy * d[1] + vz * d[2];
                    if (t < 0 || t > len || t > wallT) continue;
                    float px = o.x + d[0] * t, py = o.y + d[1] * t, pz = o.z + d[2] * t;
                    float ex = ob.x - px, ey = ob.y - py, ez = ob.z - pz;


                    float hr = houseRadius(ob.type);
                    if (hr > 0) {
                        float hy = Math.max(0, Math.abs(ey) - HOUSE_HALF_HEIGHT);
                        if (ex * ex + ez * ez > hr * hr || hy > 0) continue;
                        hits.add(new Object[] {Float.valueOf(t), ob, new SFVector3(px, py, pz)});
                        continue;
                    }
                    float perp2 = ex * ex + ez * ez + Math.max(0, Math.abs(ey) - 1.0f) * Math.max(0, Math.abs(ey) - 1.0f);
                    if (perp2 > 1.2f * 1.2f) continue;
                    hits.add(new Object[] {Float.valueOf(t), ob, new SFVector3(px, py, pz)});
                }
                java.util.Collections.sort(hits, new java.util.Comparator<Object[]>() {
                    public int compare(Object[] a, Object[] b) { return Float.compare((Float) a[0], (Float) b[0]); }
                });
                boolean world = worldTarget && groundT <= len;
                if (world) { lineGround++; hits.add(new Object[] {Float.valueOf(groundT), null, new SFVector3(o.x + d[0] * groundT, o.y + d[1] * groundT, o.z + d[2] * groundT)}); }
                int k = hits.size();
                SFGUID[] eng = new SFGUID[k], own = new SFGUID[k];
                SFVector3[] pos = new SFVector3[k];
                float[] dist = new float[k], ck = new float[k];
                int[] rt = new int[k], hl = new int[k], cu = new int[k];
                for (int i = 0; i < k; i++) {
                    SensorService.Obj ob = (SensorService.Obj) hits.get(i)[1];
                    pos[i] = (SFVector3) hits.get(i)[2];
                    dist[i] = (Float) hits.get(i)[0];
                    if (ob == null) { eng[i] = SFGUID.RESERVED_GUID; own[i] = SFGUID.RESERVED_GUID; rt[i] = GROUND_RESOURCE_TYPE; hl[i] = -1; continue; }
                    eng[i] = ob.engine; own[i] = ob.owner != null ? ob.owner : ob.engine;
                    rt[i] = ob.type;
                    if (MELEE_FAITHFUL) {
                        Object[] hit = hits.get(i);
                        hl[i] = lineHitLocation(ob, hit.length == 4 ? (SFVector3)hit[3] : o, d, dist[i]);
                        if (rayRelease != null && !rayRelease.targeted && hit.length == 4)
                            RayImpactVisuals.note(pos[i], o, (SFVector3)hit[3], ob);
                    }
                }
                Refl.set(r, "cKp", eng); Refl.set(r, "cKq", own); Refl.set(r, "cKs", pos); Refl.set(r, "cKr", dist);
                Refl.set(r, "cKt", ck); Refl.set(r, "ResourceTypes", rt); Refl.set(r, "cKu", hl); Refl.set(r, "cKv", cu);
                lineQueries++; if (k > 0) lineHits++;
                if (MELEE_FAITHFUL && k > 0) discLog("line[faithful] from " + o + " len " + len + " -> " + k + " object(s) " + locations(rt, hl));
                typedLog("2818 line query from " + o + " dir [" + d[0] + "," + d[1] + "," + d[2] + "] len " + len + " -> " + k + " object(s)" + (k > 0 ? " first " + eng[0] + " type " + rt[0] + " at " + dist[0] + " m" : "")
                        + (wall != null ? " (stopped by " + wall.object + " at " + wall.t + " m)" : ""));
                st.answered++;
                s.sendResponse(r);
                return true;
            }
            if (gs instanceof SFVector3 && dir instanceof SFVector3 && ((SFVector3) dir).y < -0.5f) {
                SFVector3 o = (SFVector3) gs;
                float hy = Ground.heightAt(o.x, o.z, o.y, len, Float.NaN);



                if (Ground.STATIC) {
                    float sf = Ground.staticFloor(o.x, o.z, o.y, o.y - len, PROBE_WAIT_MS);
                    if (!Float.isNaN(sf) && (Float.isNaN(hy) || sf > hy)) { hy = sf; probeStatic++; }
                }
                if (rayKind == 1)
                    hy = probeLanding(hy, Ground.liquidHeight(o.x, o.z), o.y, len);
                if (!Float.isNaN(hy)) {
                    SFVector3 hit = new SFVector3(o.x, hy, o.z);
                    SFGUID none = new SFGUID(0, 0, 0);
                    Refl.set(r, "cKs", new SFVector3[] {hit});
                    Refl.set(r, "cKq", new SFGUID[] {none});
                    Refl.set(r, "cKp", new SFGUID[] {none});
                    Refl.set(r, "cKr", new float[] {o.y - hy});
                    Refl.set(r, "cKt", new float[] {0f});
                    DataFiles.TreeEntry terrain=s.data.treeEntry("r_Terrain");
                    Refl.set(r, "ResourceTypes", new int[] {nexusFloor&&terrain!=null?terrain.type:0});
                    Refl.set(r, "cKu", new int[] {0});
                    Refl.set(r, "cKv", new int[] {0});
                }
            }
            rayCasts++; typedLog("2818 ray cast from " + gs + " -> " + java.util.Arrays.toString((Object[]) Refl.getOr(r, "cKs", new Object[0])));
            st.answered++;
            s.sendResponse(r);
            return true;
        }







        if (type == 2821 && Refl.cls("cfi") != null) {
            Object r = Refl.newInstance("cfi");
            Refl.set(r, "ada", Refl.getOr(req, "ada", null));
            Refl.set(r, "pt", Refl.getOr(req, "GUID", null));
            Refl.set(r, "cW", NativeServices.SF_OK);
            if (DISC_RAY_FAN) {


                java.util.List<DiscService.Hit> hits = disc.cast(req);
                int k = hits.size(); SFGUID[] eng = new SFGUID[k], own = new SFGUID[k];
                SFVector3[] pos = new SFVector3[k]; int[] types = new int[k], locations = new int[k];
                for (int i = 0; i < k; i++) { DiscService.Hit h = hits.get(i); eng[i] = h.engine; own[i] = h.owner;
                    pos[i] = h.position; types[i] = h.type; locations[i] = h.location; }
                Refl.set(r, "cKp", eng); Refl.set(r, "cKq", own); Refl.set(r, "cKs", pos);
                Refl.set(r, "ResourceTypes", types); Refl.set(r, "cKu", locations);
                discQueries++; if (k > 0) discHits++; discRayFan++;
                typedLog("2821 disc ray fan at " + Refl.getOr(req, "lpx", null) + " reach " + Refl.getFloat(req, "dpc")
                    + " -> " + k + " target(s)" + (k > 0 ? " first " + eng[0] + " type " + types[0] : ""));
                if (discLogged < DISC_LOG) {
                    StringBuilder sb = new StringBuilder();
                    for (DiscService.Hit h : hits) sb.append(' ').append(h.type).append('/').append(h.kind).append('@').append(String.format(java.util.Locale.ROOT, "%.2f", h.distance))
                        .append('/').append(h.location == 0 ? "FRONT" : h.location == 1 ? "BACK" : "none");
                    Object ax = Refl.getOr(req, "dvV", null);
                    discLog("disc[rayFan] at " + Refl.getOr(req, "lpx", null) + " fwd " + Refl.getOr(req, "lpy", null) + " normal " + ax
                        + (ax instanceof SFVector3 && Math.abs(((SFVector3) ax).y) < 0.5f ? " (vertical swing)" : "")
                        + " reach " + Refl.getFloat(req, "dpc") + String.format(java.util.Locale.ROOT, " arc %.1f deg", Math.toDegrees(Refl.getFloat(req, "liF")))
                        + " rays " + Refl.getInt(req, "lpz") + " mask " + Refl.getInt(req, "glW") + " -> " + k + " target(s)" + sb);
                }
                st.answered++; s.sendResponse(r); return true;
            }
            java.util.List<SFGUID> eng = new java.util.ArrayList<SFGUID>();
            java.util.List<SFGUID> own = new java.util.ArrayList<SFGUID>();
            java.util.List<SFVector3> pos = new java.util.ArrayList<SFVector3>();
            java.util.List<Integer> types = new java.util.ArrayList<Integer>();
            Object p = Refl.getOr(req, "lpx", null);









            Object d = Refl.getOr(req, "dvV", null);
            Object fwd = Refl.getOr(req, "lpy", null);
            if (fwd instanceof SFVector3
                    && Math.abs(((SFVector3) fwd).x) + Math.abs(((SFVector3) fwd).z) > 1e-3f) d = fwd;
            float reach = Refl.getFloat(req, "dpc");
            float arc = Refl.getFloat(req, "liF");
            int max = Refl.getInt(req, "lpz");
            Object own0 = Refl.getOr(req, "eiK", null);
            if (p instanceof SFVector3 && reach > 0) {
                SFVector3 o = (SFVector3) p;
                float dx = 0, dy = 0, dz = 1;
                if (d instanceof SFVector3) {
                    SFVector3 v = (SFVector3) d; float n = (float) Math.sqrt(v.x * v.x + v.y * v.y + v.z * v.z);
                    if (n > 1e-6f) { dx = v.x / n; dy = v.y / n; dz = v.z / n; }
                }
                float cosArc = (float) Math.cos(arc > 0 ? arc : Math.PI / 3);


                for (SensorService.Obj ob : s.sensors.objectsWithin(o.x, o.y, o.z, reach + 4.0f)) {
                    boolean self = false;
                    if (own0 instanceof SFGUID[]) for (SFGUID g : (SFGUID[]) own0) if (g != null && (g.equals(ob.engine) || g.equals(ob.owner))) self = true;
                    if (self) continue;
                    SFGUID ada = (SFGUID) Refl.getOr(req, "ada", null);
                    if (ada != null && ob.owner != null && ada.getObjectSpaceGUID() == ob.owner.getObjectSpaceGUID() && ada.getNodeID() == ob.owner.getNodeID()) continue;
                    float vx = ob.x - o.x, vy = ob.y - o.y, vz = ob.z - o.z;
                    if (Math.abs(vy) > 3.0f) continue;
                    float n = (float) Math.sqrt(vx * vx + vz * vz);
                    if (n > reach + 0.5f) continue;
                    float hn = (float) Math.sqrt(dx * dx + dz * dz);
                    float hx = hn > 1e-6f ? dx / hn : 0, hz = hn > 1e-6f ? dz / hn : 1;
                    if (n > 1e-3f && (vx * hx + vz * hz) / n < cosArc) continue;
                    eng.add(ob.engine); own.add(ob.owner != null ? ob.owner : ob.engine); pos.add(ob.pos()); types.add(ob.type);
                    if (max > 0 && eng.size() >= max) break;
                }
            }
            int k = eng.size();
            int[] rt = new int[k], hl = new int[k];
            for (int i = 0; i < k; i++) { rt[i] = types.get(i); hl[i] = 0; }
            Refl.set(r, "cKp", eng.toArray(new SFGUID[k]));
            Refl.set(r, "cKq", own.toArray(new SFGUID[k]));
            Refl.set(r, "cKs", pos.toArray(new SFVector3[k]));
            Refl.set(r, "ResourceTypes", rt);
            Refl.set(r, "cKu", hl);
            discQueries++; if (k > 0) discHits++; typedLog("2821 disc query at " + p + " reach " + reach + " -> " + k + " target(s)" + (k > 0 ? " first " + eng.get(0) + " type " + rt[0] : ""));
            discSector++; discLog("disc[sector] at " + p + " reach " + reach + " -> " + k + " target(s)" + (k > 0 ? " first " + eng.get(0) + " type " + rt[0] : ""));
            st.answered++;
            s.sendResponse(r);
            return true;
        }












        if (type == 2819 && Refl.cls("gtz") != null) {
            Object r = Refl.newInstance("gtz");
            Refl.set(r, "ada", Refl.getOr(req, "ada", null));
            Refl.set(r, "pt", Refl.getOr(req, "GUID", null));
            Refl.set(r, "cW", NativeServices.SF_OK);
            Object c = Refl.getOr(req, "eiH", null);
            float radius = Refl.getFloat(req, "SphereRadius");
            boolean reach = Refl.getBool(req, "dzf");
            boolean useType = Refl.getBool(req, "eiJ");
            int objType = Refl.getInt(req, "ObjectType");
            Object ign = Refl.getOr(req, "eiK", null);
            long impactView = ArrowReplay.ENABLED && disc != null && c instanceof SFVector3
                    ? SpellAreaTiming.consume((SFVector3)c, System.nanoTime()) : 0;
            CastMotion.MeleeView swing = disc != null ? CastMotion.takeMelee(req, System.nanoTime()) : null;
            java.util.List<SensorService.Obj> found = new java.util.ArrayList<SensorService.Obj>();
            java.util.List<SFVector3> sampled = impactView != 0 ? new java.util.ArrayList<SFVector3>() : null;
            int blocked = 0;
            if (c instanceof SFVector3 && radius >= 0f) {
                SFVector3 o = (SFVector3) c;
                java.util.Set<Long> owners = new java.util.HashSet<Long>();
                float search = radius + (impactView != 0 ? 3.0f + ArrowReplay.MAX_REWIND_METRES : swing != null ? 6.5f : 3.0f);
                for (SensorService.Obj ob : s.sensors.objectsWithin(o.x, o.y, o.z, search)) {
                    if (ob.remoteReplica) continue;
                    if (useType && objType != 0 && ob.type != objType) continue;
                    boolean skip = false;
                    if (ign instanceof SFGUID[]) for (SFGUID g : (SFGUID[]) ign) if (g != null && (sameObject(g, ob.engine) || sameObject(g, ob.owner))) skip = true;
                    if (skip) continue;
                    float[] pose = null;
                    if (impactView != 0 && disc.playerBody(ob)) synchronized (s.sensors) {
                        pose = ArrowReplay.pose(ob, impactView);
                    }
                    SFVector3 melee = CastMotion.meleePose(s.sensors, disc, ob, swing);
                    if (melee != null) pose = new float[]{melee.x, melee.y, melee.z};
                    if ((pose == null ? bodyDistance(o.x, o.y, o.z, ob)
                            : bodyDistance(o.x, o.y, o.z, pose[0], pose[1], pose[2])) > radius) continue;
                    SFGUID own = ob.owner != null ? ob.owner : ob.engine;
                    long key = ((long) own.getObjectSpaceGUID() << 32) ^ (own.getObjectGUID() & 0xffffffffL);
                    if (owners.contains(key)) continue;
                    if (reach && !(pose == null ? reachable(o.x, o.y, o.z, ob)
                            : reachable(o.x, o.y, o.z, pose[0], pose[1], pose[2]))) { blocked++; continue; }
                    owners.add(key);
                    found.add(ob);
                    if (sampled != null) sampled.add(pose == null ? ob.pos() : new SFVector3(pose[0], pose[1], pose[2]));
                }
            }
            int k = found.size();
            SFGUID[] eng = new SFGUID[k], own = new SFGUID[k];
            SFVector3[] pos = new SFVector3[k];
            int[] rt = new int[k], hl = new int[k];
            for (int i = 0; i < k; i++) {
                SensorService.Obj ob = found.get(i);
                eng[i] = ob.engine; own[i] = ob.owner != null ? ob.owner : ob.engine;
                pos[i] = sampled == null ? ob.pos() : sampled.get(i); rt[i] = ob.type; hl[i] = 0;

                if (MELEE_FAITHFUL && c instanceof SFVector3) { SFVector3 sc = (SFVector3) c; hl[i] = disc.lineLocation(ob, sc.x, sc.y, sc.z); }
            }
            Refl.set(r, "cKp", eng); Refl.set(r, "cKq", own); Refl.set(r, "cKs", pos);
            Refl.set(r, "ResourceTypes", rt); Refl.set(r, "cKu", hl);
            sphereQueries++; if (k > 0) sphereHits++; sphereBlocked += blocked;
            typedLog("2819 sphere query at " + c + " radius " + radius + (reach ? " (reachable from centre)" : "") + " -> " + k + " target(s)"
                    + (k > 0 ? " first " + own[0] + " type " + rt[0] : "") + (blocked > 0 ? ", " + blocked + " behind cover" : ""));
            if (MELEE_FAITHFUL && k > 0) discLog("sphere[faithful] at " + c + " radius " + radius + " -> " + k + " target(s) " + locations(rt, hl));
            st.answered++;
            s.sendResponse(r);
            return true;
        }


        if (type == 2823 && LosService.NATIVE) {
            if (los == null) los = new LosService(s.sensors);
            Object r = los.answer(req);
            st.answered++; s.sendResponse(r);
            if (CombatTap.ON) CombatTap.probe(Refl.getOr(req, "hsC", null), los.lastHits, los.lastKinds);
            return true;
        }
        if (type == 2823) {
            Object lines = Refl.getOr(req, "hsC", null);
            java.util.List<Object> hits = new java.util.ArrayList<Object>();
            int count = lines == null ? 0 : java.lang.reflect.Array.getLength(lines);
            for (int i = 0; i < count; i++) {
                Object line = java.lang.reflect.Array.get(lines, i);
                SFVector3 from = (SFVector3)Refl.getOr(line, "GS", null), dir = (SFVector3)Refl.getOr(line, "Direction", null);
                float length = Refl.getFloat(line, "Length");
                if (from == null || dir == null || length <= 0 || Float.isInfinite(length) || Float.isNaN(length)) continue;


                float dirLen = (float) Math.sqrt(dir.x * dir.x + dir.y * dir.y + dir.z * dir.z);
                dfhost.terrain.StaticWorld.Hit wall = Ground.STATIC && dirLen > 1e-6f ? Ground.staticRay(from.x, from.y, from.z, dir.x, dir.y, dir.z, length * dirLen, 0L) : null;
                float wallD = wall == null ? Float.MAX_VALUE : wall.t / dirLen;
                int samples = Math.min(512, Math.max(1, (int)Math.ceil(length / 2f)));
                boolean found = false;
                for (int j = 1; j <= samples; j++) {
                    float d = length * j / samples;
                    if (d > wallD) break;
                    float x = from.x + dir.x * d, y = from.y + dir.y * d, z = from.z + dir.z * d;
                    float ground = Ground.heightAt(x, z, Math.max(from.y, y) + 2f, Math.abs(from.y - y) + 4f, Float.NaN);
                    if (Float.isNaN(ground) || y > ground) continue;
                    found = true;
                    Object hit = Refl.newInstance("dum");
                    Refl.set(hit, "eGh", i); Refl.set(hit, "bT", new SFGUID(0,0,0)); Refl.set(hit, "mF", new SFGUID(0,0,0));
                    Refl.set(hit, "lB", d); Refl.set(hit, "WorldPosition", new SFVector3(x,ground,z));
                    Refl.set(hit, "eGi", new SFVector3(0,1,0)); Refl.set(hit, "ResourceType", 0);
                    hits.add(hit); break;
                }
                if (!found && wall != null) {
                    Object hit = Refl.newInstance("dum");
                    Refl.set(hit, "eGh", i); Refl.set(hit, "bT", new SFGUID(0,0,0)); Refl.set(hit, "mF", new SFGUID(0,0,0));
                    Refl.set(hit, "lB", wallD); Refl.set(hit, "WorldPosition", new SFVector3(wall.x, wall.y, wall.z));
                    Refl.set(hit, "eGi", new SFVector3(wall.nx, wall.ny, wall.nz)); Refl.set(hit, "ResourceType", 0);
                    hits.add(hit); losOccluded++;
                }
            }
            Object r = Refl.newInstance("cjl");
            Refl.set(r, "ada", Refl.getOr(req, "ada", null)); Refl.set(r, "pt", Refl.getOr(req, "GUID", null));
            Refl.set(r, "cW", NativeServices.SF_OK);
            Object array = java.lang.reflect.Array.newInstance(Refl.cls("dum"), hits.size());
            for (int i = 0; i < hits.size(); i++) java.lang.reflect.Array.set(array, i, hits.get(i));
            Refl.set(r, "dGO", array); st.answered++; s.sendResponse(r);
            if (CombatTap.ON) CombatTap.probe(lines, hits, null);
            return true;
        }

        if (!receipt) {
            if (conditionalReceipt) conditional++; else fireAndForget++;
            catchAllOnce(type, conditionalReceipt ? 1 : 0, req, conditionalReceipt
                    ? "consumed without a response (ConditionalReceipt only: the native answered only a failure)"
                    : "consumed without a response (fire-and-forget, no Receipt flag)");
            st.ignored++;
            return true;
        }
        String cls = FAMILY_RECEIPT.get(type & 0xFF00);
        if (cls == null || Refl.cls(cls) == null) {
            st.unknown++;
            s.unknown(req, "receipt requested for SFRequestBase type " + type + " (family " + (type & 0xFF00) + ") and no response class is known");
            return true;
        }
        Object r = Refl.newInstance(cls);
        Refl.set(r, "ada", Refl.getOr(req, "ada", null));
        Refl.set(r, "pt", Refl.getOr(req, "GUID", null));
        Refl.set(r, "ckF", engineGuid(req));
        Refl.set(r, "cW", NativeServices.SF_OK);
        receipts++;
        catchAllOnce(type, 2, req, "answered with the generic family receipt " + cls + " cW=SF_OK, but NOTHING was done: no typed answer"
                + " and no native model behind this request type (SERVER_PARITY_REPORT #8)");
        st.answered++;
        s.sendResponse(r);
        return true;
    }

    private static boolean downedPlayer(int type) {
        Object root=Refl.getStatic("lft","kXZ");
        return root instanceof Integer && ((Integer)root)>0
                && (type==((Integer)root) || SensorService.isDescendant(type,((Integer)root)));
    }

    static float downedEntry(SFVector3 from,float[] direction,float limit,float x,float y,float z) {
        float[] hit=LosService.cylinder(from.x,from.y,from.z,direction[0],direction[1],direction[2],limit,
                x,y,z,0.7f,0.7f);
        return hit==null?Float.NaN:hit[0];
    }



    private final java.util.Set<Integer> catchAllLogged = new java.util.HashSet<Integer>();
    private void catchAllOnce(int type, int path, Object req, String what) {
        synchronized (catchAllLogged) { if (catchAllLogged.size() >= 512 || !catchAllLogged.add(type * 4 + path)) return; }
        NativeServices.log("services: catch-all request type " + type + " (" + req.getClass().getName() + ", family " + (type & 0xFF00)
                + ") " + what + "; first one from " + Refl.getOr(req, "ada", null) + " (logged once per type)");
    }




    static final int GROUND_RESOURCE_TYPE = Integer.getInteger("dfhost.groundResourceType", 103404).intValue();
    int sphereQueries = 0, sphereHits = 0, sphereBlocked = 0, lineGround = 0;



    int lineHitLocation(SensorService.Obj ob, SFVector3 o, float[] d, float t) {
        if (disc == null) return 0;
        float px = o.x + d[0] * t, py = o.y + d[1] * t, pz = o.z + d[2] * t;
        float ex = ob.x - px, ez = ob.z - pz, r = LosService.bodyDims(ob.type)[0], perp2 = ex * ex + ez * ez;
        float back = (float) Math.sqrt(Math.max(0f, r * r - perp2));
        return disc.lineLocation(ob, px - d[0] * back, py - d[1] * back, pz - d[2] * back);
    }

    static String locations(int[] rt, int[] hl) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < rt.length; i++) sb.append(i == 0 ? "" : " ").append(rt[i]).append('/').append(hl[i] == 0 ? "FRONT" : hl[i] == 1 ? "BACK" : "none");
        return sb.append(']').toString();
    }

    static boolean sameObject(SFGUID a, SFGUID b) {
        return a != null && b != null && a.getObjectSpaceGUID() == b.getObjectSpaceGUID() && a.getObjectGUID() == b.getObjectGUID();
    }


    static float bodyDistance(float x, float y, float z, SensorService.Obj ob) {
        return bodyDistance(x, y, z, ob.x, ob.y, ob.z);
    }

    private static float bodyDistance(float x, float y, float z, float bx, float by, float bz) {
        float hx = x - bx, hz = z - bz;
        float h = (float) Math.sqrt(hx * hx + hz * hz) - ShooterService.BODY_RADIUS;
        if (h < 0f) h = 0f;
        float lo = by + ShooterService.BODY_LOW, hi = by + ShooterService.BODY_HIGH;
        float v = y < lo ? lo - y : y > hi ? y - hi : 0f;
        return (float) Math.sqrt(h * h + v * v);
    }



    static boolean reachable(float cx, float cy, float cz, SensorService.Obj ob) {
        return reachable(cx, cy, cz, ob.x, ob.y, ob.z);
    }

    private static boolean reachable(float cx, float cy, float cz, float bx, float by, float bz) {
        float sy = cy + 0.5f;
        float[] hs = {1.5f, 0.9f, 0.3f};
        for (float h : hs) {
            float tx = bx, ty = by + h, tz = bz;
            float dx = tx - cx, dy = ty - sy, dz = tz - cz;
            float len = (float) Math.sqrt(dx * dx + dy * dy + dz * dz);
            if (len < 0.3f) return true;
            float ux = dx / len, uy = dy / len, uz = dz / len;
            float probe = Math.max(0f, len - 0.4f);
            if (Ground.STATIC) {
                dfhost.terrain.StaticWorld.Hit w = Ground.staticRay(cx, sy, cz, ux, uy, uz, probe, 0L);
                if (w != null) continue;
            }
            if (terrainCrossing(cx, sy, cz, ux, uy, uz, probe) < Float.MAX_VALUE) continue;
            return true;
        }
        return false;
    }




    static float terrainCrossing(float ox, float oy, float oz, float dx, float dy, float dz, float len) {
        float g0 = Ground.terrainHeight(ox, oz);
        float allowance = 0f;
        if (!Float.isNaN(g0)) {
            float d0 = g0 - oy;
            if (d0 > ShooterService.UNDERGROUND) return Float.MAX_VALUE;
            allowance = Math.max(0f, d0) + ShooterService.START_SLACK;
        }
        boolean above = !Float.isNaN(g0) && g0 - oy <= 0f;
        int n = Math.max(1, (int) Math.ceil(len / 1.0f));
        float prevT = 0f, prevDepth = Float.isNaN(g0) ? Float.NaN : g0 - oy;
        for (int k = 1; k <= n; k++) {
            float t = len * k / n;
            float px = ox + dx * t, py = oy + dy * t, pz = oz + dz * t;
            float g = Ground.terrainHeight(px, pz);
            if (Float.isNaN(g)) { prevT = t; continue; }
            float depth = g - py, limit = above ? 0f : allowance;
            if (depth > limit) {
                float frac = 1f;
                if (!Float.isNaN(prevDepth) && prevDepth <= limit && depth - prevDepth > 1e-6f) frac = (limit - prevDepth) / (depth - prevDepth);
                return prevT + (t - prevT) * frac;
            }
            if (depth <= 0f) above = true;
            prevDepth = depth; prevT = t;
        }
        return Float.MAX_VALUE;
    }

    String areaReport() {
        return "area spells: sphereQueries=" + sphereQueries + " (with targets " + sphereHits + ", bodies behind cover " + sphereBlocked + ") lineGroundHits=" + lineGround + " groundResourceType=" + GROUND_RESOURCE_TYPE;
    }


    static float[] rotate(SFVector3 v, Object q) {
        float x = v.x, y = v.y, z = v.z;
        if (q != null) {
            float qx = Refl.getFloat(q, "x"), qy = Refl.getFloat(q, "y"), qz = Refl.getFloat(q, "z"), qw = Refl.getFloat(q, "jxk");
            float n = qx * qx + qy * qy + qz * qz + qw * qw;
            if (n > 1e-6f && Math.abs(n - 1f) < 0.5f) {

                float cx = qy * z - qz * y, cy = qz * x - qx * z, cz = qx * y - qy * x;
                float dx = qy * cz - qz * cy, dy = qz * cx - qx * cz, dz = qx * cy - qy * cx;
                x = x + 2 * (qw * cx + dx); y = y + 2 * (qw * cy + dy); z = z + 2 * (qw * cz + dz);
            }
        }
        float l = (float) Math.sqrt(x * x + y * y + z * z);
        if (l < 1e-6f) return new float[] {0, 0, 1};
        return new float[] {x / l, y / l, z / l};
    }


    static SFGUID engineGuid(Object req) {
        Object g = Refl.getOr(req, "bT", null);
        if (!(g instanceof SFGUID)) g = Refl.getOr(req, "ab", null);





        if (!(g instanceof SFGUID)) g = Refl.getOr(req, "RelationGUID", null);
        if (!(g instanceof SFGUID)) g = Refl.getOr(req, "amv", null);
        return g instanceof SFGUID ? (SFGUID) g : null;
    }
}
