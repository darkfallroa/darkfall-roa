


























import java.util.List;
import java.util.Locale;

import spenefett.gamelogic.framework.object.session.SFContextConstants$ContextCommandTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class DfInteractGuard {
    static final int OFF = 0, LOG = 1, ENFORCE = 2;
    static final int DEFAULT = mode("dfhost.validate.mode", ENFORCE);
    static final int FOREIGN = mode("dfhost.validate.foreign", DEFAULT);
    static final int CLAIM = mode("dfhost.validate.claim", DEFAULT);
    static final int STATIC = mode("dfhost.validate.static", DEFAULT);
    static final float CLAIM_SLACK = num("dfhost.validate.claimSlack", 15f);
    static final float STATIC_RANGE = num("dfhost.validate.staticRange", 10f);
    static final float HARVEST_RANGE = num("dfhost.validate.harvestRange", 8f);
    static final boolean HARVEST_KEY = "true".equalsIgnoreCase(System.getProperty("dfhost.validate.harvestKey", "false"));

    static final int P_CGS = 4617, P_HHJ = 4873;
    static int useObjectSkill = -1;
    static int[] harvestSkills;
    static long seen, refused, wouldRefuse, errors, keyMatch, keyMiss;
    static int lines;
    static boolean announced, warming;
    static long nextReport, reported;

    private DfInteractGuard() {
    }

    static int mode(String key, int def) {
        String v = System.getProperty(key);
        if (v == null) return def;
        v = v.trim().toLowerCase(Locale.ROOT);
        return v.equals("off") || v.equals("false") ? OFF : v.equals("log") ? LOG : ENFORCE;
    }

    static float num(String key, float def) {
        try { return Float.parseFloat(System.getProperty(key, String.valueOf(def))); } catch (NumberFormatException e) { return def; }
    }

    static String name(int m) { return m == OFF ? "off" : m == LOG ? "log" : "enforce"; }

    static void log(String s) {
        try {
            dfhost.HostBridge.hostLog("validate: " + s);
        } catch (Throwable e) {
            System.out.println("validate: " + s);
        }
    }


    public static SFMessageBase[] filter(SFMessageBase[] a) {
        if (a == null || a.length == 0 || (FOREIGN == OFF && CLAIM == OFF && STATIC == OFF)) return a;
        if (!announced) {
            announced = true;
            log("interaction checks: foreign=" + name(FOREIGN) + " claim=" + name(CLAIM) + " (slack " + CLAIM_SLACK + " m) static=" + name(STATIC)
                    + " (range " + STATIC_RANGE + " m, harvest " + HARVEST_RANGE + " m, harvest key " + (HARVEST_KEY ? "= matched record" : "= client IU") + ")");
        }
        long now = System.currentTimeMillis();
        if (now >= nextReport) {
            if (nextReport > 0 && (refused + wouldRefuse + errors) > reported) log(report());
            reported = refused + wouldRefuse + errors;
            nextReport = now + 30 * 60 * 1000L;
        }
        boolean[] drop = null;
        int dropped = 0;
        for (int i = 0; i < a.length; i++) {
            SFMessageBase m = a[i];
            if (m == null) continue;
            SFGUID src = m.cC();
            if (src == null || src.getNodeID() < 1024) continue;
            if (!warming && STATIC != OFF) {
                warming = true;
                Thread t = new Thread(new Runnable() { public void run() { DfStaticObjects.get(); } }, "dfhost-validate-init");
                t.setDaemon(true);
                t.start();
            }
            String why = null;
            try {
                seen++;
                why = check(m);
            } catch (Throwable t) {
                errors++;
                if (errors <= 5) log("check of " + m.getClass().getName() + " threw " + t + " (allowed)");
            }
            if (why == null) continue;
            if (drop == null) drop = new boolean[a.length];
            drop[i] = true;
            dropped++;
        }
        if (dropped == 0) return a;
        SFMessageBase[] r = new SFMessageBase[a.length - dropped];
        int k = 0;
        for (int i = 0; i < a.length; i++) if (!drop[i]) r[k++] = a[i];
        return r;
    }


    static String check(SFMessageBase m) {
        SFGUID dst = m.alC();
        if (dst == null || jej.gcl == null) return null;
        int srcNode = m.cC().getNodeID();

        SFGUID inv = m instanceof ctc ? ((ctc) m).dZh : m instanceof ivt ? ((ivt) m).dZh : m instanceof ggz ? ((ggz) m).gce : null;
        if (inv != null && !reserved(inv)) {
            kof t = jej.gcl.br(new SFGUID(dst.getNodeID(), inv.getObjectSpaceGUID(), inv.getObjectGUID()));
            beo tp = t == null ? null : playerOf(t);
            jis tpso = tp == null ? null : tp.Kw();
            int on = tpso == null ? 0 : clientNode(tpso);
            if (on >= 1024 && on != srcNode) {
                String w = verdict(FOREIGN, "foreign-inventory", m, tpso, "src node " + srcNode + " names the inventory " + inv + " of client node " + on + " (dst " + dst + ")");
                if (w != null) return w;
            }
        }
        kof o = jej.gcl.br(dst);
        if (o == null) return null;
        beo player = playerOf(o);
        jis pso = player != null ? player.Kw() : o instanceof jis ? (jis) o : null;
        if (pso == null) return null;
        int owner = clientNode(pso);
        if (owner >= 1024 && owner != srcNode) {
            String w = verdict(FOREIGN, "foreign", m, pso, "src node " + srcNode + " is not the owner's client node " + owner + " (dst " + dst + " " + o.getClass().getName() + ")");
            if (w != null) return w;
        }
        if (player == null) return null;
        int type = m.caC();
        if (type == P_CGS && m instanceof cgs) return checkSkill(m, player, pso, (cgs) m);
        if (type == P_HHJ && m instanceof hhj) return checkContext(m, player, pso, (hhj) m);
        return null;
    }


    static int clientNode(jis pso) {
        int a = 0, b = 0;
        try { a = pso.uD(); } catch (Throwable e) { }
        try { SFGUID sys = pso.kP(); b = sys == null ? 0 : sys.getNodeID(); } catch (Throwable e) { }
        return a >= 1024 ? a : b >= 1024 ? b : 0;
    }


    static beo playerOf(kof o) {
        if (o instanceof beo) return (beo) o;
        Object owner = null;
        if (o instanceof kor) { kcf k = ((kor) o).aty(); owner = k == null ? null : k.bWI(); }
        else if (o instanceof exn) owner = ((exn) o).aKg();
        else if (o instanceof kna) owner = ((kna) o).fGQ;
        else if (o instanceof jdx) owner = ((jdx) o).vK();
        else if (o instanceof cbg) { jdx j = ((cbg) o).aaZ(); owner = j == null ? null : j.vK(); }
        return owner instanceof beo ? (beo) owner : null;
    }

    static SFVector3 pos(beo p) {
        try {
            bdf b = p.bu();
            return b == null ? null : b.getPosition();
        } catch (Throwable t) {
            return null;
        }
    }

    static boolean reserved(SFGUID g) {
        return g != null && (g.equals(bvd.cVR) || g.equals(SFGUID.RESERVED_GUID));
    }

    static float dist(SFVector3 a, SFVector3 b) {
        float dx = a.x - b.x, dy = a.y - b.y, dz = a.z - b.z;
        return (float) Math.sqrt(dx * dx + dy * dy + dz * dz);
    }

    static String v(SFVector3 p) { return p == null ? "null" : String.format(Locale.ROOT, "[%.1f, %.1f, %.1f]", p.x, p.y, p.z); }



    static void skills() {
        if (harvestSkills != null) return;
        int[] h = new int[0];
        try {
            java.io.File root = new java.io.File(System.getProperty("dfhost.dataRoot", dfhost.terrain.TerrainHeight.DEFAULT_ROOT));
            String s = new String(DfStaticObjects.read(new java.io.File(root, "xml-files/gamelogicinfo/skilltree.xml")), "UTF-8");
            java.util.regex.Matcher mm = java.util.regex.Pattern.compile("<SFName>\\s*<SFString Value=\"([^\"]*)\"\\s*/>\\s*</SFName>\\s*<SFValue>\\s*<SFInteger Value=\"(-?\\d+)\"").matcher(s);
            java.util.List<Integer> hs = new java.util.ArrayList<Integer>();
            while (mm.find()) {
                String n = mm.group(1).toLowerCase(Locale.ROOT);
                int id = Integer.parseInt(mm.group(2));
                if (n.equals("s_use object")) useObjectSkill = id;
                if (n.equals("s_logging") || n.equals("s_mining") || n.equals("s_herb gathering") || n.equals("s_fishing")) hs.add(id);
            }
            h = new int[hs.size()];
            for (int i = 0; i < h.length; i++) h[i] = hs.get(i);
            log("skills: s_Use Object " + useObjectSkill + ", harvesting " + java.util.Arrays.toString(h));
        } catch (Throwable t) {
            log("skill table unreadable (" + t + "): use / harvest checks off");
        }
        harvestSkills = h;
    }

    static boolean harvesting(int skill) {
        for (int h : harvestSkills) if (h == skill) return true;
        return false;
    }

    static String checkSkill(SFMessageBase m, beo player, jis pso, cgs c) {
        skills();
        boolean use = c.SkillType == useObjectSkill, harvest = !use && harvesting(c.SkillType);
        if (!use && !harvest) return null;

        if (use && DfBoatControls.release(player, pso, c)) return "handled occupied helm release";
        if (use) DfBoatControls.prepareCannonUse(player, pso, c);
        SFVector3 at = pos(player);
        if (at == null) return null;
        if (use && (c.ConfigType & 0x20) != 0 && c.Position != null) {
            float d = dist(c.Position, at);
            if (d > CLAIM_SLACK) {
                String w = verdict(CLAIM, "use-position", m, pso, String.format(Locale.ROOT, "claimed view position %s is %.1f m from the player at %s (slack %.0f m), target %s res %d",
                        v(c.Position), d, v(at), CLAIM_SLACK, c.TargetObjectGUID, c.TargetResourceType));
                if (w != null) {
                    DfBoatControls.rejectUse(player, pso, c);
                    return w;
                }
            }
        }
        if ((c.ConfigType & 0x8) == 0 || !reserved(c.TargetObjectGUID) || c.TargetResourceType <= 0) return null;
        float range = use ? STATIC_RANGE : HARVEST_RANGE;
        DfStaticObjects.Hit h = staticMatch(at, range, c.TargetResourceType, c.IU, c.TargetPosition, false);
        if (h == null) {
            String why = verdict(STATIC, use ? "use-static" : "harvest-static", m, pso, String.format(Locale.ROOT, "no static %s (res %d) within %.0f m of the player at %s (claimed target %s, IU %s)",
                    resName(c.TargetResourceType), c.TargetResourceType, range, v(at), v(c.TargetPosition), c.IU));
            if (why != null && use) DfBoatControls.rejectUse(player, pso, c);
            return why;
        }
        if (harvest && c.IU != null) {
            boolean match = (c.IU.getObjectGUID() & 0xfffff) == (h.guid & 0xfffff);
            if (match) keyMatch++; else keyMiss++;
            if (keyMatch + keyMiss <= 20) log("harvest key: client IU " + c.IU + (match ? " = " : " != ") + "record " + h + (HARVEST_KEY && !match ? " -> key replaced" : ""));
            if (HARVEST_KEY && !match) c.IU = new SFGUID(c.IU.getNodeID(), 1, h.guid & 0xfffff);
        }
        return null;
    }



    static String checkContext(SFMessageBase m, beo player, jis pso, hhj h) {
        if (!reserved(h.aau) || h.Position == null) return null;
        SFVector3 at = pos(player);
        if (at == null) return null;
        float d = dist(h.Position, at);
        if (d > CLAIM_SLACK) {
            String w = verdict(CLAIM, "bank-position", m, pso, String.format(Locale.ROOT, "claimed position %s is %.1f m from the player at %s (slack %.0f m)", v(h.Position), d, v(at), CLAIM_SLACK));
            if (w != null) return w;
        }
        boolean bankCommand = h.hXS == SFContextConstants$ContextCommandTypes.OPEN_PERSONAL_ACCOUNT.ordinal()
                || h.hXS == SFContextConstants$ContextCommandTypes.OPEN_CLAN_ACCOUNT.ordinal() || h.hXS == SFContextConstants$ContextCommandTypes.OPEN_LOCAL_SAFE.ordinal();
        if (bankCommand && !bank(h.ResourceType))
            return verdict(STATIC, "bank-static", m, pso, "command " + h.hXS + " on " + resName(h.ResourceType) + " (res " + h.ResourceType + "), not a bank");
        DfStaticObjects.Hit hit = staticMatch(at, STATIC_RANGE, h.ResourceType, h.bp, h.Position, bankCommand);
        if (hit == null)
            return verdict(STATIC, "bank-static", m, pso, String.format(Locale.ROOT, "no static %s (res %d) within %.0f m of the player at %s (claimed %s)",
                    resName(h.ResourceType), h.ResourceType, STATIC_RANGE, v(at), v(h.Position)));
        return null;
    }

    static boolean bank(int res) {
        try {
            return res > 0 && (res == lft.lcT || lft.Kf(res) || hsj.bvJ().isDescendant(res, lft.lcT));
        } catch (Throwable t) {
            return true;
        }
    }

    static boolean matches(int objRes, int want) {
        if (objRes == want) return true;
        try {
            return hsj.bvJ().isDescendant(objRes, want) || hsj.bvJ().isDescendant(want, objRes);
        } catch (Throwable t) {
            return false;
        }
    }





    static DfStaticObjects.Hit staticMatch(SFVector3 at, float range, int res, SFGUID key, SFVector3 target, boolean bankOnly) {
        DfStaticObjects idx = DfStaticObjects.get();
        if (idx == null) {
            DfStaticObjects.Hit h = new DfStaticObjects.Hit();
            h.level = "(no index)";
            return h;
        }
        List<DfStaticObjects.Hit> hits = idx.near(at.x, at.y, at.z, range);
        DfStaticObjects.Hit best = null;
        float bd = Float.MAX_VALUE;
        for (DfStaticObjects.Hit h : hits) {
            if (!matches(h.res, res) || (bankOnly && !bank(h.res))) continue;
            if (key != null && (key.getObjectGUID() & 0xfffff) == (h.guid & 0xfffff)) return h;
            float d = target == null ? h.dist : (float) Math.sqrt((h.x - target.x) * (h.x - target.x) + (h.y - target.y) * (h.y - target.y) + (h.z - target.z) * (h.z - target.z));
            if (d < bd) { bd = d; best = h; }
        }
        return best;
    }

    static String resName(int res) {
        try {
            return hsj.bvJ().getName(res);
        } catch (Throwable t) {
            return "res " + res;
        }
    }




    static String verdict(int mode, String rule, SFMessageBase m, jis pso, String detail) {
        if (mode == OFF) return null;
        String who;
        try { who = pso.kQ() + " (M " + pso.getGUID().getObjectSpaceGUID() + ")"; } catch (Throwable t) { who = String.valueOf(pso); }
        String line = (mode == ENFORCE ? "REFUSED " : "WOULD REFUSE ") + rule + ": " + m.getClass().getName() + "/" + m.caC() + " from " + m.cC() + " for " + who + ": " + detail;
        if (mode == ENFORCE) refused++; else wouldRefuse++;
        lines++;
        if (lines <= 500 || lines % 100 == 0) log(line);
        return mode == ENFORCE ? line : null;
    }

    public static String report() {
        DfStaticObjects s = DfStaticObjects.get();
        return "validate: checked " + seen + " client messages, refused " + refused + ", would refuse " + wouldRefuse + ", errors " + errors
                + ", harvest keys matched " + keyMatch + " / missed " + keyMiss + (s == null ? "" : "; " + s.report());
    }
}
