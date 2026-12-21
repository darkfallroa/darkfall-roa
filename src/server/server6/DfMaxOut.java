














import java.util.ArrayList;
import java.util.List;
import java.util.Map;

final class DfMaxOut {
    private DfMaxOut() {
    }


    static final int[] VITALS = {352, 384, 400};

    private static List<amg> allSkills;





    static final String CLIENT_SKILL_DIR = System.getProperty("dfhost.maxout.clientSkillDir",
            new java.io.File("dfdata/xml-files/client/skill").isDirectory() ? "dfdata/xml-files/client/skill" : "xml-files/client/skill");
    static int skippedNoClient = 0, treeCreatable = 0;

    static boolean clientHas(String name) {
        if (name == null) return false;
        String n = name.toLowerCase();
        if (n.contains("test")) return false;
        return new java.io.File(CLIENT_SKILL_DIR, n + ".xml").isFile();
    }


    static synchronized List<amg> allSkills() {
        if (allSkills == null) {
            List l = new ArrayList();
            dux tree = hsj.bvK();
            new ayo().a(tree.getType(tree.awh().getName()), 100f, l);
            List<amg> r = new ArrayList<amg>();
            int skipped = 0;
            StringBuilder ex = new StringBuilder();
            for (Object o : l) {
                amg a = (amg) o;
                String name = tree.getName(a.SkillType);
                if (clientHas(name)) r.add(a);
                else {
                    skipped++;
                    if (ex.length() < 300) ex.append(ex.length() > 0 ? ", " : "").append(name);
                }
            }
            treeCreatable = l.size();
            skippedNoClient = skipped;
            allSkills = r;
            try {
                dfhost.HostBridge.hostLog("[maxout] " + r.size() + " of " + l.size() + " creatable skills / spells have a client definition in "
                        + new java.io.File(CLIENT_SKILL_DIR).getAbsolutePath() + "; " + skipped + " are never granted (e.g. " + ex + ")");
            } catch (Throwable e) {
            }
        }
        return allSkills;
    }

    static Map skills(beo body) {
        return body.aty().bWP();
    }


    static final class Start {
        int added, low, attrs, otherRace;

        boolean changed() {
            return added > 0 || low > 0 || attrs > 0;
        }

        public String toString() {
            return "adding " + added + " skills / spells, " + low + " below their cap, " + attrs + " attributes raised"
                    + (otherRace > 0 ? ", " + otherRace + " other-race racials skipped" : "");
        }
    }


    static Start start(beo body) {
        Start s = new Start();
        Map have = skills(body);
        List<amg> add = new ArrayList<amg>();
        int race = body.br();
        for (amg a : allSkills()) {
            if (have.containsKey(Integer.valueOf(a.SkillType))) continue;


            if (!lji.cm(race, a.SkillType)) {
                s.otherRace++;
                continue;
            }
            add.add(a);
        }
        for (int id : DfAttributesCommand.IDS) {
            efr a = body.aup().jt(id);
            if (!(a instanceof cbw)) continue;
            float hi = ((cbw) a).abn();
            if (hi > 0 && a.aBS() < hi - 0.001f) {
                a.cL(hi);
                s.attrs++;
            }
        }
        if (!add.isEmpty()) {
            exv md = body.getMessageDelegator();
            afn m = (afn) md.a(9235, body.getGUID(), body.getGUID().getOSGUID());
            m.bt = lmr.lnU;
            m.SourceObjectGUID = body.getGUID();
            m.TargetObjectGUID = body.getGUID();
            m.apl = add.toArray(new amg[add.size()]);
            m.apm = true;
            md.w(m);
        }
        s.added = add.size();
        s.low = lowSkills(body);
        return s;
    }


    static int lowSkills(beo body) {
        int n = 0;
        for (Object o : skills(body).values()) {
            kor k = (kor) o;
            if (k.getAdvancementRate() > 0f && k.NM() < k.cdx() - 0.001f) n++;
        }
        return n;
    }


    static String finish(beo body) {
        int lowBefore = lowSkills(body);
        if (lowBefore > 0) {
            exv md = body.getMessageDelegator();
            hhh h = (hhh) md.a(4624, body.getGUID(), body.getGUID());
            h.ConfigType = 9;
            h.SkillLevel = 100f;
            md.w(h);
        }
        String ext = extensions(body);
        heal(body);
        int skills = 0, spells = 0;
        for (Object o : skills(body).values()) {
            kor k = (kor) o;
            skills++;
            if (k.cdA() != null && k.cdA() != spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_UNDEFINED) spells++;
        }
        return skills + " skills, " + spells + " spells (of " + allSkills().size() + " in the tree), attributes max"
                + (lowBefore > 0 ? ", " + lowBefore + " were below their cap before the level pass" : "") + ext;
    }







    static String extensions(beo body) {
        try {
            int n = DfSkillExt.normalize(body);
            return n > 0 ? ", skill extensions: " + n + " removed (not allowed on that skill)" : "";
        } catch (Throwable e) {
            return ", skill extensions: normalize failed: " + e;
        }
    }


    static void heal(beo body) {
        for (int i = 0; i < VITALS.length; i++) {
            efr a = body.aup().jt(VITALS[i]);
            if (a instanceof cbw) a.cL(((cbw) a).abn());
        }
    }
}
