











import java.util.HashMap;
import java.util.Map;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$SFAINavMeshType;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class DfGmSpawn {
    private static int seq = 0;






    private static final float RADIUS = Float.parseFloat(System.getProperty("dfhost.gmSpawnRadius", "100"));
    private static final float NAV_RANGE = Float.parseFloat(System.getProperty("dfhost.gmSpawnNavRange", "300"));

    private DfGmSpawn() {
    }












    private static byte[] key;

    private static synchronized byte[] key() {
        if (key != null) return key;
        String path = System.getProperty("dfhost.gmSpawnKeyFile");
        if (path == null) {
            path = "../../Source/server_host/secrets/shared_password.txt";
            if (!new java.io.File(path).isFile() && dfhost.Home.WORKSPACE != null) {
                String dir = System.getenv("DFI_SECRETS_DIR");
                path = (dir != null && dir.trim().length() > 0 ? dir.trim() : dfhost.Home.WORKSPACE + "/local/secrets") + "/shared_password.txt";
            }
        }
        byte[] secret = new byte[0];
        try {
            java.io.File f = new java.io.File(path);
            java.io.InputStream in = new java.io.FileInputStream(f);
            try {
                java.io.ByteArrayOutputStream b = new java.io.ByteArrayOutputStream();
                byte[] buf = new byte[4096];
                int n;
                while ((n = in.read(buf)) > 0 && b.size() < 65536) b.write(buf, 0, n);
                secret = new String(b.toByteArray(), "UTF-8").trim().getBytes("UTF-8");
            } finally {
                in.close();
            }
            dfhost.HostBridge.hostLog("gm-spawn: stamp key from " + f.getCanonicalPath());
        } catch (Throwable e) {
            dfhost.HostBridge.hostLog("gm-spawn: WARNING no stamp secret (" + e + "): GM spawn stamps use the build label only");
        }
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
            md.update("dfi gm-spawn stamp v1|".getBytes("UTF-8"));
            md.update(secret);
            key = md.digest();
        } catch (Exception e) {
            throw new IllegalStateException("SHA-256: " + e);
        }
        return key;
    }


    static int[] mac(cvq c) {
        SFVector3 p = c.ecX;
        return p == null ? macOf(c.ecW, false, 0, 0, 0, c.rH) : macOf(c.ecW, true, p.x, p.y, p.z, c.rH);
    }


    static int[] macOf(int type, boolean hasPos, float x, float y, float z, String name) {
        try {
            String s = type + "|" + (!hasPos ? "-" : Float.floatToIntBits(x) + "," + Float.floatToIntBits(y) + "," + Float.floatToIntBits(z))
                    + "|" + (name == null ? "" : name);
            byte[] h = hmac(key(), s.getBytes("UTF-8"));
            return new int[] {((h[0] & 0xff) << 16) | ((h[1] & 0xff) << 8) | (h[2] & 0xff), ((h[3] & 0xff) << 16) | ((h[4] & 0xff) << 8) | (h[5] & 0xff)};
        } catch (Exception e) {
            throw new IllegalStateException("gm-spawn stamp: " + e);
        }
    }


    static boolean stampMatches(boolean ecV, float ecZ, float aKZ, int[] w) {
        return !ecV && ecZ == (float) w[0] && aKZ == (float) w[1];
    }


    static byte[] hmac(byte[] k, byte[] data) throws Exception {
        byte[] ipad = new byte[64], opad = new byte[64];
        for (int i = 0; i < 64; i++) {
            byte b = i < k.length ? k[i] : 0;
            ipad[i] = (byte) (b ^ 0x36);
            opad[i] = (byte) (b ^ 0x5c);
        }
        java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
        md.update(ipad);
        md.update(data);
        byte[] inner = md.digest();
        md.update(opad);
        md.update(inner);
        return md.digest();
    }


    static final int SPAWN_LEVEL = Integer.getInteger("dfhost.gmSpawnLevel", 15).intValue();







    public static String requesterProblem(spenefett.gamelogic.message.SFMessageBase jrk) {
        SFGUID from = jrk.cC();
        int srcNode = from == null ? 0 : from.getNodeID();
        if (srcNode != 0 && srcNode < 1024) return null;
        SFGUID source = jrk instanceof ayz ? ((ayz) jrk).SourceObjectGUID : null;
        jis pso = DfOwnership.psoOf(source);
        int owner = DfOwnership.clientNodeOf(pso);
        int level = -1;
        try {
            level = pso == null || pso.bRw() == null ? -1 : pso.bRw().ordinal();
        } catch (Throwable t) {

        }
        return requesterAllowed(srcNode, owner, level) ? null : "request from " + from + " for " + source + " (client node " + owner
                + ", access level " + level + "; needs the requester's own client and level " + SPAWN_LEVEL + "+)";
    }


    static boolean requesterAllowed(int srcNode, int ownerClientNode, int level) {
        if (srcNode != 0 && srcNode < 1024) return true;
        return DfOwnership.owns(srcNode, ownerClientNode) && level >= SPAWN_LEVEL;
    }


    public static void stamp(cvq c) {
        int[] w = mac(c);
        c.ecZ = (float) w[0];
        c.aKZ = (float) w[1];
    }


    static boolean stamped(cvq c) {
        return stampMatches(c.ecV, c.ecZ, c.aKZ, mac(c));
    }


    public static String spawn(Object message) {
        if (!(message instanceof cvq)) {
            return "not a cvq: " + message;
        }
        cvq cvq2 = (cvq)message;

        SFGUID from = cvq2.cC();
        if (from == null || from.getNodeID() == 0 || from.getNodeID() >= 1024) {
            return "rejected: cvq from " + from + " (not a GameLogic node)";
        }
        if (!stamped(cvq2)) {
            return "rejected: cvq from " + from + " without the GameLogic's gm-spawn stamp (type " + cvq2.ecW + " at " + cvq2.ecX + ")";
        }
        if(cvq2.ecW==DfMasteryTaunt.CONTROL)return DfMasteryTaunt.accept(cvq2);
        int type = cvq2.ecW;
        SFVector3 pos = cvq2.ecX;
        String display = cvq2.rH;
        if (type <= 0 || pos == null) {
            return "rejected: type " + type + " position " + pos;
        }
        dux tree = hsj.bvJ();
        String resource = tree.getName(type);
        if (resource == null || resource.length() == 0) {
            return "rejected: unknown resource type " + type;
        }
        if (!tree.isDescendant(type, lft.kYd)) {
            return "rejected: '" + resource + "' is not a monster (not under r_Monsters)";
        }





        if (tree.isDescendant(type, lft.kXX) || tree.isDescendant(type, lft.kXT)) {
            return "rejected: '" + resource + "' is a flying / aquatic monster; a GM spawn has no air / underwater navmesh for it (it would crash the AI node)";
        }
        if (!hsj.bwl().containsKey(type)) {
            try {
                keo.qg(resource);
            }
            catch (Throwable t) {
                return "rejected: monster info of '" + resource + "' could not be loaded: " + t;
            }
        }
        auo info = (auo)hsj.bwl().get(type);
        if (info == null || !info.isValid()) {
            return "rejected: monster info of '" + resource + "' missing or invalid";
        }
        if (display != null && display.startsWith("pirate|")) {
            return DfPirateSpawnpoint.spawn(display, resource, pos);
        }
        String nav = dfhost.services.GmSpawnSupport.navMeshAt(pos.x, pos.y, pos.z, NAV_RANGE);
        if (nav == null) {
            return "rejected: no loaded navmesh within " + NAV_RANGE + " m of " + pos + " (the spawnpoint would self-destruct; generate one or spawn nearer a spawn area)";
        }
        spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager osm = jej.gcl;
        if (osm == null) {
            return "rejected: no objectspace manager";
        }
        guv os = osm.bx(bvd.cVt);
        fro guids = osm.bt(bvd.cVt);
        if (os == null || guids == null) {
            return "rejected: spawnpoint objectspace " + bvd.cVt + " not found (not an AI node?)";
        }
        int n = ++seq;
        String label = "gm_dungeon_" + n + " '" + resource + "'";
        SFVector3 at = pos.createCopy();



        double ang = n * 2.399963229728653, rad = 2.5 + 0.75 * Math.sqrt(n % 40);
        at.x += (float) (rad * Math.cos(ang));
        at.z += (float) (rad * Math.sin(ang));
        DfGmSpawnpoint sp = new DfGmSpawnpoint(at, label);
        SFGUID guid = guids.DT();
        guids.ho(guid);
        sp.setGUID(guid);
        sp.setName("gm_dungeon_" + n);
        sp.setObjectDescriptionFilename("gm_spawn_" + n);
        sp.setPosition(pos.createCopy());
        sp.setRadius(RADIUS);
        sp.fr(1000000.0f);
        sp.fq(1000000.0f);
        sp.an(0.1);
        sp.pI(1);
        sp.pH(1);
        Map list = new HashMap();
        list.put(resource, new Integer(100));
        sp.k(list);
        sp.hI(nav);
        sp.b(SFAINavMeshGenerator$SFAINavMeshType.NORMAL);
        os.a(sp);
        return "spawnpoint " + guid + " (" + label + ", display '" + display + "') at " + pos + " navmesh " + nav + " requested by " + cvq2.dD + "; monster appears when the navmesh and sensor are ready";
    }
}
