// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.HostBridge;
import java.io.StringReader;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.stream.IntStream;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.xml.sax.InputSource;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class DfSlayer {
    static final int XP = 4115;
    static final int TASK = 4116;
    static final int LEFT = 4117;
    static final int COMPLETED = 4118;
    static final int POINTS = 4120;
    static final int TOTAL = 4127;
    static final int ACTIVE = 4832;
    static final int SLOTS = 4833;
    static final int CANCEL = 4834;
    static final int COSMETICS = 4835;
    static final int DEAL = 4838;
    static final int TALISMAN_SLOTS = 4839;
    static final int GUIDE = 4840;
    static final int PATH = 4841;
    static final int[] GUIDE_INTS = new int[]{4115, 4116, 4117, 4118, 4120, 4127, 4833, 4834, 4835, 4839, 4840, 4841};
    static final int[] INTS = IntStream.concat(Arrays.stream(GUIDE_INTS), IntStream.concat(IntStream.of(4112, 4103, 4837, 4113), IntStream.concat(Arrays.stream(DfSlayerTrials.XP), Arrays.stream(DfSlayerTrials.TIER)))).toArray();
    static final int[] STRINGS = new int[]{4832, 4838, 4842};
    private static final Random random = new Random();
    private static DfSlayerConfig config;
    private static boolean registered;
    private static long nextGuideCheck;
    private static final Map<beo, DfSlayerLogic> visits;
    private static final Map<beo, SFGUID> lastKill;
    private static final Map<beo, Long> lastRequest;
    private static final Set<beo> pendingState;
    private static bhk masterySkillFactory;

    static boolean enabled() {
        return DfRoa64SkillTiming.enabled() && Boolean.getBoolean("dfhost.slayer.enabled");
    }

    static DfSlayerConfig load(String string) throws Exception {
        DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
        documentBuilderFactory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        documentBuilderFactory.setExpandEntityReferences(false);
        Element element = documentBuilderFactory.newDocumentBuilder().parse(new InputSource(new StringReader(string))).getDocumentElement();
        if (!"SlayerConfig".equals(element.getTagName())) {
            throw new IllegalArgumentException("Unexpected Slayer config root");
        }
        DfSlayerConfig dfSlayerConfig = new DfSlayerConfig();
        HashSet<String> hashSet = new HashSet<String>();
        for (Node node = element.getFirstChild(); node != null; node = node.getNextSibling()) {
            Field field;
            if (!(node instanceof Element)) continue;
            String string2 = node.getNodeName();
            if (!hashSet.add(string2)) {
                throw new IllegalArgumentException("Repeated Slayer option " + string2);
            }
            try {
                field = DfSlayerConfig.class.getDeclaredField(string2);
            }
            catch (NoSuchFieldException noSuchFieldException) {
                continue;
            }
            if (Modifier.isStatic(field.getModifiers()) || Modifier.isTransient(field.getModifiers())) continue;
            field.setAccessible(true);
            String string3 = node.getTextContent().trim();
            if (field.getType() == String.class) {
                field.set(dfSlayerConfig, string3);
                continue;
            }
            if (field.getType() == Integer.TYPE) {
                field.setInt(dfSlayerConfig, Integer.parseInt(string3));
                continue;
            }
            if (field.getType() == Float.TYPE) {
                field.setFloat(dfSlayerConfig, Float.parseFloat(string3));
                continue;
            }
            if (field.getType() != Boolean.TYPE) continue;
            field.setBoolean(dfSlayerConfig, Boolean.parseBoolean(string3));
        }
        if (!dfSlayerConfig.isSystemEnabled() || dfSlayerConfig.getTasks().length < 100 || dfSlayerConfig.getXpTable().length != 100 || dfSlayerConfig.getQuarryRoutes().cpai != 0) {
            throw new IllegalStateException("Invalid Slayer rules: enabled=" + dfSlayerConfig.isSystemEnabled() + ", tasks=" + dfSlayerConfig.getTasks().length + ", levels=" + dfSlayerConfig.getXpTable().length + ", invalid quarry rows=" + dfSlayerConfig.getQuarryRoutes().cpai);
        }
        return dfSlayerConfig;
    }

    static DfSlayerConfig rules() {
        if (config == null) {
            try {
                config = DfSlayer.load(DfSlayerRuleData.XML);
            }
            catch (Exception exception) {
                throw new IllegalStateException("Could not load Slayer rules", exception);
            }
        }
        return config;
    }

    static void say(beo beo2, String string) {
        DfFigurinePlacement.say((Object)beo2, (String)("[Slayer] " + string));
    }

    static dsy blank(int n, boolean bl) {
        eme eme2 = bl ? new eme() : new biu();
        eme2.setType(n);
        if (bl) {
            eme2.ib("");
        }
        return eme2;
    }

    static dsy ensure(beo beo2, int n, boolean bl) {
        dsy dsy2 = beo2.baZ().js(n);
        if (dsy2 == null) {
            dsy2 = DfSlayer.blank(n, bl);
            beo2.baZ().d(dsy2);
        }
        return dsy2;
    }

    static int get(beo beo2, int n) {
        biu biu2 = beo2.baZ().ju(n);
        return biu2 == null ? 0 : biu2.NS();
    }

    static void set(beo beo2, int n, int n2) {
        biu biu2 = (biu)DfSlayer.ensure(beo2, n, false);
        if (biu2.NS() != n2) {
            biu2.hT(n2);
            pendingState.add(beo2);
        }
    }

    static String getText(beo beo2, int n) {
        eme eme2 = beo2.baZ().lE(n);
        String string = eme2 == null ? null : eme2.getStringValue();
        return string == null ? "" : string;
    }

    static void text(beo beo2, int n, String string) {
        eme eme2 = (eme)DfSlayer.ensure(beo2, n, true);
        if (!Objects.equals(eme2.getStringValue(), string)) {
            eme2.ib(string);
            pendingState.add(beo2);
        }
    }

    static String encodeText(String string) {
        return Base64.getEncoder().encodeToString(string.getBytes(StandardCharsets.UTF_8));
    }

    static void publish(beo beo2) {
        StringBuilder stringBuilder = new StringBuilder("[slayer-state] ");
        for (int i = 0; i < GUIDE_INTS.length; ++i) {
            if (i > 0) {
                stringBuilder.append(',');
            }
            stringBuilder.append(DfSlayer.get(beo2, GUIDE_INTS[i]));
        }
        stringBuilder.append('|').append(DfSlayer.encodeText(DfSlayer.getText(beo2, 4832))).append('|').append(DfSlayer.encodeText(DfSlayer.getText(beo2, 4838)));
        DfFigurinePlacement.say((Object)beo2, (String)stringBuilder.toString());
        DfFigurinePlacement.say((Object)beo2, (String)("[slayer-soul] " + DfSlayer.get(beo2, 4112) + "|0"));
        DfSlayerTrials.publish((beo)beo2);
        pendingState.remove(beo2);
    }

    static boolean attribute(int n) {
        for (int n2 : INTS) {
            if (n != n2) continue;
            return true;
        }
        for (int n2 : STRINGS) {
            if (n != n2) continue;
            return true;
        }
        return false;
    }

    public static int[] clientTypes(int[] nArray) {
        if (!DfRoa64SkillTiming.enabled()) {
            return nArray;
        }
        return IntStream.concat(Arrays.stream(nArray), IntStream.concat(Arrays.stream(INTS), Arrays.stream(STRINGS))).distinct().toArray();
    }

    public static void restore(gf gf2, jis jis2) {
        if (!DfSlayer.enabled() || gf2 == null || jis2.bQR() == null) {
            return;
        }
        beo beo2 = jis2.bQR();
        for (int n : INTS) {
            DfSlayer.ensure(beo2, n, false);
        }
        for (int n : STRINGS) {
            DfSlayer.ensure(beo2, n, true);
        }
        if (gf2.jZ != null) {
            for (dsy dsy2 : gf2.jZ) {
                if (!DfSlayer.attribute(dsy2.getType())) continue;
                if (dsy2 instanceof biu) {
                    DfSlayer.set(beo2, dsy2.getType(), ((biu)dsy2).NS());
                    continue;
                }
                if (!(dsy2 instanceof eme)) continue;
                DfSlayer.text(beo2, dsy2.getType(), ((eme)dsy2).getStringValue());
            }
        }
        DfSlayerTrials.learnPath((beo)beo2);
    }

    public static void capture(gf gf2, jis jis2) {
        if (!DfSlayer.enabled() || gf2 == null || jis2.bQR() == null) {
            return;
        }
        beo beo2 = jis2.bQR();
        ArrayList<dsy> arrayList = new ArrayList<dsy>();
        if (gf2.jZ != null) {
            for (dsy n : gf2.jZ) {
                if (DfSlayer.attribute(n.getType())) continue;
                arrayList.add(n);
            }
        }
        for (int n : INTS) {
            arrayList.add(DfSlayer.ensure(beo2, n, false).FE());
        }
        for (int n : STRINGS) {
            arrayList.add(DfSlayer.ensure(beo2, n, true).FE());
        }
        gf2.jZ = arrayList.toArray(new dsy[arrayList.size()]);
    }

    static List<DfSlayerROA> tasks(beo beo2) {
        ArrayList<DfSlayerROA> arrayList = new ArrayList<DfSlayerROA>(3);
        for (String string : DfSlayer.getText(beo2, 4832).split("\\|")) {
            int n;
            if (string.isEmpty()) continue;
            String[] stringArray = string.split(":", -1);
            if (stringArray.length < 3 || stringArray.length > 4 || arrayList.size() >= 3) {
                throw new IllegalStateException("Invalid saved Slayer contracts");
            }
            int n2 = Integer.parseInt(stringArray[0]);
            int n3 = Integer.parseInt(stringArray[1]);
            int n4 = Integer.parseInt(stringArray[2]);
            int n5 = n = stringArray.length == 4 ? Integer.parseInt(stringArray[3]) : 0;
            if (n2 <= 0 || n3 < 0 || n4 < 1 || n3 > n4) {
                throw new IllegalStateException("Invalid saved Slayer counts");
            }
            arrayList.add(new DfSlayerROA(n2, n3, n4, (n & 1) != 0, DfSlayerRNV.ffh((int)n), (n & 8) != 0, (n & 0x40000000) != 0, DfSlayerRNV.ffk((int)n)));
        }
        return arrayList;
    }

    static void saveTasks(beo beo2, List<DfSlayerROA> list) {
        StringBuilder stringBuilder = new StringBuilder();
        for (DfSlayerROA dfSlayerROA : list) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append('|');
            }
            int n = DfSlayerRNV.aap((boolean)dfSlayerROA.cozj, (int)dfSlayerROA.cozk) | DfSlayerRNV.ffj((int)dfSlayerROA.cozn) | (dfSlayerROA.cozl ? 8 : 0) | (dfSlayerROA.cozm ? 0x40000000 : 0);
            stringBuilder.append(dfSlayerROA.cozg).append(':').append(dfSlayerROA.cozh).append(':').append(dfSlayerROA.cozi);
            if (n == 0) continue;
            stringBuilder.append(':').append(n);
        }
        DfSlayer.text(beo2, 4832, stringBuilder.toString());
        Iterator<DfSlayerROA> iterator = list.isEmpty() ? null : list.get(0);
        DfSlayer.set(beo2, 4116, iterator == null ? 0 : ((DfSlayerROA)iterator).cozg);
        DfSlayer.set(beo2, 4117, iterator == null ? 0 : ((DfSlayerROA)iterator).cozh);
        DfSlayer.set(beo2, 4127, iterator == null ? 0 : ((DfSlayerROA)iterator).cozi);
    }

    static int level(beo beo2) {
        return DfSlayer.rules().getLevelForXp(DfSlayer.get(beo2, 4115));
    }

    static int slots(beo beo2) {
        return DfSlayerRNV.aaa((int)DfSlayer.get(beo2, 4833), (DfSlayerConfig)DfSlayer.rules());
    }

    static float stat(beo beo2, int n) {
        return DfSlayer.rules().getLevelBonusTotal(n, DfSlayer.level(beo2)) + DfTalismanCombat.stat((beo)beo2, (int)n);
    }

    static DfSlayerRNW deal(beo beo2, String string) {
        DfSlayerRNW dfSlayerRNW = DfSlayerRNW.cmg((String)DfSlayer.getText(beo2, 4838));
        int n = DfSlayerRNW.aff((long)System.currentTimeMillis());
        DfSlayerRNW dfSlayerRNW2 = dfSlayerRNW;
        if (dfSlayerRNW2 == null) {
            dfSlayerRNW2 = new DfSlayerRNW(random.nextLong() & 0x7FFFFFFFFFFFL, n, 0, 0);
        } else if (dfSlayerRNW2.coxs != n) {
            dfSlayerRNW2 = new DfSlayerRNW(dfSlayerRNW2.coxr, n, 0, dfSlayerRNW2.coxu, dfSlayerRNW2.coxv).aaa(dfSlayerRNW2);
        }
        if (string != null && !string.equals(dfSlayerRNW2.coxv)) {
            dfSlayerRNW2 = dfSlayerRNW2.cmf(string);
        }
        if (dfSlayerRNW2 != dfSlayerRNW) {
            DfSlayer.text(beo2, 4838, dfSlayerRNW2.xhb());
        }
        return dfSlayerRNW2;
    }

    static boolean enroll(beo beo2) {
        return DfSlayer.learnSkill(beo2, hsj.bvK().getType("s_Slayer"), 1);
    }

    static boolean learnSkill(beo beo2, int n, int n2) {
        if (n <= 0) {
            return false;
        }
        if (beo2.aty().Gx(n) > 0.0f) {
            return true;
        }
        if (DfMasteryAbilities.Skill.find((int)n) != null) {
            kor kor2;
            kor kor3 = beo2.aty().jm(n);
            if (kor3 != null) {
                kor3.cq((float)n2);
                return kor3.cdw() > 0.0f;
            }
            if (masterySkillFactory == null) {
                masterySkillFactory = new bhk(true);
            }
            if ((kor2 = masterySkillFactory.hG(n)) == null) {
                String string = hsj.bvK().getName(n);
                if (string == null) {
                    return false;
                }
                try {
                    kor2 = masterySkillFactory.Mf().m(hip.iiF + string.toLowerCase(Locale.ROOT) + ".xml", false);
                }
                catch (Exception exception) {
                    HostBridge.hostLog((String)("slayer skill: could not load " + string + ": " + exception));
                    return false;
                }
                if (kor2 == null || kor2.gQ() != n) {
                    return false;
                }
            }
            kor2.setGUID(beo2.getMessageDelegator().DT());
            kor2.cq((float)n2);
            beo2.bi(kor2);
            float f = beo2.aty().Gx(n);
            if (f > 0.0f) {
                HostBridge.hostLog((String)("slayer skill: trained " + n + " at " + f));
            }
            return f > 0.0f;
        }
        amg amg2 = new amg();
        amg2.SkillType = n;
        amg2.SkillLevel = n2;
        exv exv2 = beo2.getMessageDelegator();
        afn afn2 = (afn)exv2.a(9235, beo2.getGUID(), beo2.getGUID().getOSGUID());
        afn2.bt = lmr.lnU;
        afn2.SourceObjectGUID = beo2.getGUID();
        afn2.TargetObjectGUID = beo2.getGUID();
        afn2.apl = new amg[]{amg2};
        afn2.apm = false;
        exv2.w((SFMessageBase)afn2);
        return true;
    }

    static void opened(beo beo2, DfSlayerLogic dfSlayerLogic) {
        DfSlayer.rules();
        visits.put(beo2, dfSlayerLogic);
        for (int n : INTS) {
            DfSlayer.ensure(beo2, n, false);
        }
        for (int n : STRINGS) {
            DfSlayer.ensure(beo2, n, true);
        }
        if (dfSlayerLogic.master) {
            DfSlayer.openGuide(beo2);
        }
        DfSlayerTrials.learnPath((beo)beo2);
        if (DfSlayer.get(beo2, 4840) >= 2) {
            DfSlayer.enroll(beo2);
        }
        if (!dfSlayerLogic.master) {
            DfSlayer.deal(beo2, dfSlayerLogic.camp());
        }
        Object object = DfSlayer.tasks(beo2).iterator();
        while (object.hasNext()) {
            DfSlayerROA dfSlayerROA = (DfSlayerROA)object.next();
            if (dfSlayerROA.cozh != 0) continue;
            DfSlayer.handIn(beo2, dfSlayerROA.cozg, false);
        }
        DfSlayer.publish(beo2);
    }

    static boolean canChoosePath(int n, boolean bl) {
        return bl && (n == 0 || n == 1);
    }

    static void openGuide(beo beo2) {
        if (DfSlayer.get(beo2, 4840) != 0) {
            return;
        }
        DfSlayer.set(beo2, 4840, DfSlayer.rules().isGuideEnabled() ? 1 : 100);
        if (DfSlayer.get(beo2, 4840) == 1) {
            DfSlayer.say(beo2, "Every Slayer walks a path. Choose yours.");
        }
    }

    static boolean visitingMaster(beo beo2) {
        DfSlayerLogic dfSlayerLogic = visits.get(beo2);
        return DfSlayer.enabled() && dfSlayerLogic != null && dfSlayerLogic.master && dfSlayerLogic.valid(beo2);
    }

    static void register() {
        if (registered) {
            return;
        }
        registered = true;
        DfChatCommands.register("slayer_mastery_buy", "MASTERY", "learn a mastery at Aero", new String[0], 0, ctx -> {
            beo beo2 = DfChatCommands.body(ctx.pso);
            if (beo2 == null || ctx.args.length != 1) {
                return;
            }
            if (!DfSlayer.visitingMaster(beo2)) {
                DfSlayer.say(beo2, "Speak to Aero to buy another mastery.");
                return;
            }
            DfSlayerTrials.buy((beo)beo2, (int)Integer.parseInt(ctx.args[0]));
        });
        DfChatCommands.register("mastery_swap", "MASTERY", "activate a learned mastery", new String[0], 0, ctx -> {
            beo beo2 = DfChatCommands.body(ctx.pso);
            if (DfSlayer.enabled() && beo2 != null && ctx.args.length == 1) {
                DfSlayerTrials.beginSwap((beo)beo2, (int)Integer.parseInt(ctx.args[0]));
            }
        });
        DfChatCommands.register("mastery_rank", "PATH SLOT RANK", "choose an unlocked mastery rank", new String[0], 0, ctx -> {
            beo beo2 = DfChatCommands.body(ctx.pso);
            if (DfSlayer.enabled() && beo2 != null && ctx.args.length == 3) {
                DfMasteryAbilities.selectRank((beo)beo2, (int)Integer.parseInt(ctx.args[0]), (int)Integer.parseInt(ctx.args[1]), (int)Integer.parseInt(ctx.args[2]));
            }
        });
        DfChatCommands.register("slayer_guide_start", "", "start the Slayer introduction", new String[0], 0, ctx -> {
            beo beo2 = DfChatCommands.body(ctx.pso);
            if (beo2 == null) {
                return;
            }
            if (!DfSlayer.visitingMaster(beo2)) {
                DfSlayer.say(beo2, "Talk to Slayer Master Aero again to start the introduction.");
                return;
            }
            DfSlayer.openGuide(beo2);
            DfSlayer.publish(beo2);
        });
        DfChatCommands.register("slayer_guide_path", "PATH", "choose a Slayer guide path", new String[0], 0, ctx -> {
            beo beo2 = DfChatCommands.body(ctx.pso);
            if (beo2 == null || ctx.args.length != 1) {
                return;
            }
            if (!DfSlayer.visitingMaster(beo2)) {
                DfSlayer.say(beo2, "Talk to Slayer Master Aero again before choosing a path.");
                return;
            }
            if (!DfSlayer.canChoosePath(DfSlayer.get(beo2, 4840), DfSlayer.rules().isGuideEnabled())) {
                DfSlayer.publish(beo2);
                DfSlayer.say(beo2, "Your Slayer path has already been set or the guide is disabled.");
                return;
            }
            int n = Integer.parseInt(ctx.args[0]);
            if (!DfSlayerSouls.eligiblePath((int)n)) {
                return;
            }
            if (!DfSlayer.enroll(beo2)) {
                DfSlayer.say(beo2, "Slayer training is unavailable; nothing was changed.");
                return;
            }
            DfSlayer.set(beo2, 4841, n);
            DfSlayer.set(beo2, 4840, 2);
            DfSlayerTrials.learnPath((beo)beo2);
            DfSlayer.publish(beo2);
            DfSlayer.say(beo2, "Your first mastery is active. Take your first contract at the board.");
        });
        DfChatCommands.register("slayer_guide_lesson", "", "finish the Slayer introduction", new String[0], 0, ctx -> {
            beo beo2 = DfChatCommands.body(ctx.pso);
            if (DfSlayer.enabled() && beo2 != null && DfSlayer.get(beo2, 4840) == 7) {
                DfSlayer.set(beo2, 4840, 100);
                DfSlayer.set(beo2, 4120, DfSlayer.plus(DfSlayer.get(beo2, 4120), DfSlayer.rules().getGuideRewardPoints()));
                DfSlayer.say(beo2, "Slayer introduction complete.");
            }
        });
    }

    public static void tick() {
        DfTownProjects.tick();
        if (!DfSlayer.enabled()) {
            return;
        }
        long l = System.currentTimeMillis();
        if (l < nextGuideCheck) {
            return;
        }
        nextGuideCheck = l + 500L;
        List list = DfSkillExt.onlineBodies();
        block0: for (beo beo2 : list) {
            gxu gxu2;
            int n;
            DfSlayerTrials.tickSwap((beo)beo2, (long)l);
            DfMasteryAbilities.tick((beo)beo2, (List)list, (long)l);
            if (pendingState.contains(beo2)) {
                DfSlayer.publish(beo2);
            }
            if ((n = DfSlayer.get(beo2, 4840)) != 5 && n != 6) continue;
            if (!DfTalismanCombat.equipped((beo)beo2).isEmpty()) {
                DfSlayer.set(beo2, 4840, 7);
                continue;
            }
            if (n != 5 || (gxu2 = DfLootBoxes.inventory(beo2)) == null) continue;
            for (Object v : gxu2.ccW().aoX().values()) {
                jyq jyq2 = ((aji)v).xA();
                int n2 = jyq2 instanceof buk ? ((buk)jyq2).br() : 0;
                if (n2 < 905570 || n2 > 905574) continue;
                DfSlayer.set(beo2, 4840, 6);
                continue block0;
            }
        }
    }

    static boolean throttle(beo beo2) {
        long l = System.currentTimeMillis();
        Long l2 = lastRequest.get(beo2);
        if (l2 != null && l - l2 < 200L) {
            return true;
        }
        lastRequest.put(beo2, l);
        return false;
    }

    static void accept(beo beo2, int n, String string) {
        boolean bl;
        boolean bl2;
        DfSlayerConfig dfSlayerConfig = DfSlayer.rules();
        DfSlayerROF dfSlayerROF = dfSlayerConfig.getTaskById(n);
        int n2 = DfSlayer.get(beo2, 4840);
        boolean bl3 = bl2 = n2 == 2 && n == dfSlayerConfig.getGuideTaskId();
        if (n2 < 2 || n2 < 5 && !bl2) {
            DfSlayer.say(beo2, "Finish the Slayer introduction first.");
            return;
        }
        List<DfSlayerROA> list = DfSlayer.tasks(beo2);
        if (list.size() >= DfSlayer.slots(beo2)) {
            DfSlayer.say(beo2, "Your contract slots are full.");
            return;
        }
        for (DfSlayerROA dfSlayerROA : list) {
            if (dfSlayerROA.cozg != n) continue;
            DfSlayer.say(beo2, "You already hold that contract.");
            return;
        }
        DfSlayerRNW dfSlayerRNW = DfSlayer.deal(beo2, string);
        if (dfSlayerROF == null || !bl2 && (!DfSlayerRNV.aox((int)DfSlayer.level(beo2), (int)dfSlayerROF.cpau) || !dfSlayerRNW.aaa(dfSlayerConfig, dfSlayerROF.cpau, n) || dfSlayerRNW.aak(n, System.currentTimeMillis()))) {
            DfSlayer.say(beo2, "That contract is not posted for you.");
            return;
        }
        int n3 = bl2 ? 0 : dfSlayerRNW.aac(dfSlayerConfig, n, DfSlayer.level(beo2));
        boolean bl4 = bl = !bl2 && dfSlayerConfig.isStagedContract(dfSlayerROF);
        int n4 = bl2 ? dfSlayerConfig.getGuideKills() : (bl ? dfSlayerConfig.getStagedContractKills(n, DfSlayer.stat(beo2, 5)) : dfSlayerConfig.contractKills(dfSlayerROF, dfSlayerROF.cpaq + random.nextInt(dfSlayerROF.cpar - dfSlayerROF.cpaq + 1), n3, DfSlayer.stat(beo2, 5)));
        list.add(new DfSlayerROA(n, n4, n4, !bl2 && dfSlayerRNW.aab(dfSlayerConfig, dfSlayerROF.cpau, n), n3, bl, bl && n4 < dfSlayerConfig.getStagedContractKills(n, 0.0f)));
        DfSlayer.saveTasks(beo2, list);
        if (bl2) {
            DfSlayer.set(beo2, 4840, 3);
        }
        DfSlayer.say(beo2, "Contract accepted: " + dfSlayerROF.DisplayName + " (" + n4 + " kills).");
    }

    public static void credit(jis jis2, SFGUID sFGUID, int n) {
        DfSlayer.credit(jis2, sFGUID, n, null);
    }

    public static void credit(jis jis2, SFGUID sFGUID, int n, SFVector3 sFVector3) {
        DfTownProjects.credit(jis2, sFGUID, n, sFVector3);
        if (!DfSlayer.enabled() || jis2 == null || jis2.bQR() == null || sFGUID == null) {
            return;
        }
        beo beo2 = jis2.bQR();
        try {
            DfSlayerSouls.award((beo)beo2, (SFGUID)sFGUID, (int)n, (SFVector3)sFVector3);
        }
        catch (RuntimeException runtimeException) {
            HostBridge.hostLog((String)("slayer: soul award refused: " + runtimeException));
        }
        if (DfSlayer.getText(beo2, 4832).isEmpty() || sFGUID.equals((Object)lastKill.get(beo2))) {
            return;
        }
        try {
            DfSlayerConfig dfSlayerConfig = DfSlayer.rules();
            List<DfSlayerROA> list = DfSlayer.tasks(beo2);
            float f = DfSlayerResources.bry((int)n);
            if (!(f > 0.0f)) {
                return;
            }
            int[] nArray = new int[list.size()];
            boolean[] blArray = new boolean[list.size()];
            for (int i = 0; i < list.size(); ++i) {
                DfSlayerROA dfSlayerROA = list.get(i);
                DfSlayerROF dfSlayerROF = dfSlayerConfig.getTaskById(dfSlayerROA.cozg);
                if (dfSlayerROF == null || dfSlayerROA.cozh <= 0 || !dfSlayerROF.aaa(n, hsj.bvJ())) continue;
                nArray[i] = DfSlayerConfig.getContractBand((DfSlayerROF)dfSlayerROF);
                blArray[i] = true;
            }
            boolean[] blArray2 = DfSlayerConfig.pickCreditedContracts((int)DfSlayerConfig.getSlayerBandForHealth((float)f), (int[])nArray, (boolean[])blArray);
            boolean bl = false;
            for (int i = 0; i < blArray2.length; ++i) {
                if (!blArray2[i]) continue;
                DfSlayerROA dfSlayerROA = list.get(i);
                --dfSlayerROA.cozh;
                dfSlayerROA.bgc(f);
                bl = true;
                if (dfSlayerROA.cozh != 0) continue;
                if (DfSlayer.get(beo2, 4840) == 3 && dfSlayerROA.cozg == dfSlayerConfig.getGuideTaskId()) {
                    DfSlayer.set(beo2, 4840, 4);
                }
                DfSlayer.say(beo2, dfSlayerConfig.getTaskById((int)dfSlayerROA.cozg).DisplayName + " complete. Return to a board or Slayer Master.");
            }
            if (bl) {
                lastKill.put(beo2, sFGUID);
                DfSlayer.saveTasks(beo2, list);
            }
        }
        catch (RuntimeException runtimeException) {
            HostBridge.hostLog((String)("slayer: kill credit refused: " + runtimeException));
        }
    }

    static int plus(int n, int n2) {
        return (int)Math.min(Integer.MAX_VALUE, (long)Math.max(0, n) + (long)Math.max(0, n2));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static boolean grant(beo beo2, String string, int n) {
        gxu gxu2 = DfLootBoxes.inventory(beo2);
        int n2 = hsj.bvJ().getType(string);
        if (gxu2 == null || n2 <= 0 || n < 1 || n > 20 || gxu2.ccW().aoX().size() >= 1900) {
            return false;
        }
        exv exv2 = beo2.getMessageDelegator();
        buk buk2 = new buk();
        buk2.setGUID(exv2.DT());
        buk2.S(n2);
        buk2.a(((cex)hsj.bvJ().pi(n2)).zr());
        buk2.aa(n);
        efr efr2 = new efr();
        efr2.setType(1104);
        efr2.cL(DfTalismans.unitWeight((int)n2) * (float)n);
        buk2.c((dsy)efr2);
        DfTalismans.prepare((jyq)buk2);
        gcu gcu2 = DfTalismans.rewardPhysical((buk)buk2);
        try {
            DfTalismans.registerReward((exv)exv2, (gcu)gcu2);
            gxu2.x(buk2);
            boolean bl = gxu2.e(buk2.getGUID()) != null;
            return bl;
        }
        finally {
            if (gxu2.e(buk2.getGUID()) == null) {
                DfTalismans.discardReward((exv)exv2, (gcu)gcu2);
            }
        }
    }

    static void handIn(beo beo2, int n, boolean bl) {
        kor kor2;
        int n2;
        int n3;
        int n4;
        DfSlayerConfig dfSlayerConfig = DfSlayer.rules();
        List<DfSlayerROA> list = DfSlayer.tasks(beo2);
        DfSlayerROF dfSlayerROF = dfSlayerConfig.getTaskById(n);
        if (dfSlayerROF == null) {
            return;
        }
        DfSlayerROA dfSlayerROA = null;
        for (DfSlayerROA dfSlayerROA2 : list) {
            if (dfSlayerROA2.cozg != n) continue;
            dfSlayerROA = dfSlayerROA2;
            break;
        }
        if (dfSlayerROA == null || dfSlayerROA.cozh > 0 && (!bl || !dfSlayerROA.cozl)) {
            return;
        }
        int n5 = n4 = dfSlayerROA.cozl ? dfSlayerConfig.getStageReached(n, dfSlayerROA.cozi, dfSlayerROA.cozh) : 0;
        if (dfSlayerROA.cozl && n4 < 1) {
            DfSlayer.say(beo2, "The first stage is not complete yet.");
            return;
        }
        boolean bl2 = n == dfSlayerConfig.getGuideTaskId() && DfSlayer.get(beo2, 4840) == 4;
        int n6 = n4 > 0 ? dfSlayerConfig.getStagedHandInXp(dfSlayerROF, dfSlayerConfig.getStageThresholds(n, dfSlayerROA.cozi), n4, dfSlayerROA.cozk, dfSlayerROA.xip(), dfSlayerROA.cozn) : dfSlayerConfig.getContractHandInXp(dfSlayerROF, dfSlayerROA.cozi, 0, dfSlayerROA.cozk, dfSlayerROA.xip(), dfSlayerROA.cozn);
        float f = dfSlayerConfig.getTargetPricingHealth(dfSlayerROF.cpap);
        float f2 = DfSlayer.stat(beo2, 1);
        int n7 = n3 = n4 > 0 ? dfSlayerConfig.getContractStagePoints(f, dfSlayerROF, dfSlayerROA.cozi, n4, f2, dfSlayerROA.xip(), dfSlayerROA.cozn, dfSlayerROA.cozm) : dfSlayerConfig.getContractSinglePoints(f, dfSlayerROF, dfSlayerConfig.getCommonKills(dfSlayerROF, dfSlayerROA.cozi, dfSlayerROA.cozk), f2, dfSlayerROA.xip(), dfSlayerROA.cozn);
        if (dfSlayerROA.cozj) {
            n3 = Math.round((float)n3 * (1.0f + dfSlayerConfig.getAnywherePointsBonus()));
        }
        n3 = n4 > 0 ? dfSlayerConfig.applyContractRarityToStagedPay(n3, dfSlayerROA.cozk) : dfSlayerConfig.applyContractRarityToPoints(n3, dfSlayerROA.cozk);
        Random random = new Random((long)beo2.getGUID().getObjectSpaceGUID() << 32 ^ (long)n ^ (long)DfSlayer.get(beo2, 4115) ^ (long)dfSlayerROA.cozi << 12 ^ (long)dfSlayerROA.cozk);
        int n8 = bl2 ? dfSlayerConfig.getGuideTalismanTier() : (n2 = dfSlayerConfig.rollHandInTalismanTier(dfSlayerROF.cpam, dfSlayerROA.cozk, random.nextDouble() < (double)(DfSlayer.stat(beo2, 4) / 100.0f), n, dfSlayerROA.cozi, n4, dfSlayerROA.cozm, random::nextFloat));
        if (n2 > 0 && !DfSlayer.grant(beo2, "r_Slayer Talisman Unidentified " + DfSlayerRNV.cosx[n2], 1)) {
            DfSlayer.say(beo2, "Make room for the talisman, then return to claim it.");
            return;
        }
        list.remove(dfSlayerROA);
        DfSlayer.saveTasks(beo2, list);
        DfSlayer.set(beo2, 4115, DfSlayer.plus(DfSlayer.get(beo2, 4115), n6));
        DfSlayer.set(beo2, 4120, DfSlayer.plus(DfSlayer.get(beo2, 4120), n3));
        if (bl2 || dfSlayerConfig.isContractStageFullReward(n, dfSlayerROA.cozi, n4)) {
            DfSlayer.set(beo2, 4118, DfSlayer.plus(DfSlayer.get(beo2, 4118), 1));
        }
        DfSlayerRNW dfSlayerRNW = DfSlayer.deal(beo2, null).aaj(n, System.currentTimeMillis());
        if (bl2 || dfSlayerConfig.isContractStageFullReward(n, dfSlayerROA.cozi, n4)) {
            dfSlayerRNW = new DfSlayerRNW(dfSlayerRNW.coxr, dfSlayerRNW.coxs, 0, dfSlayerRNW.coxu + 1, dfSlayerRNW.coxv).aaa(dfSlayerRNW);
        }
        DfSlayer.text(beo2, 4838, dfSlayerRNW.xhb());
        if (bl2) {
            DfSlayer.set(beo2, 4840, n2 > 0 ? 5 : 7);
        }
        if ((kor2 = beo2.aty().jm(hsj.bvK().getType("s_Slayer"))) != null) {
            kor2.cq(dfSlayerConfig.getDisplayLevelForXp(DfSlayer.get(beo2, 4115)));
        }
        DfSlayer.say(beo2, dfSlayerROF.DisplayName + " turned in: +" + n6 + " Slayer XP, +" + n3 + " points.");
    }

    static void reroll(beo beo2, int n, String string) {
        DfSlayerRNW dfSlayerRNW = DfSlayer.deal(beo2, string);
        int n2 = dfSlayerRNW.xhd();
        int n3 = DfSlayer.get(beo2, 4120);
        if (DfSlayer.get(beo2, 4840) < 5 || DfSlayer.tasks(beo2).size() >= DfSlayer.slots(beo2) || n != n2 || n2 < 0 || n2 > n3 || dfSlayerRNW.coxt >= 10000) {
            DfSlayer.say(beo2, "New postings unavailable. Check your slots and Slayer points.");
            return;
        }
        DfSlayer.set(beo2, 4120, n3 - n2);
        DfSlayer.text(beo2, 4838, new DfSlayerRNW(dfSlayerRNW.coxr, dfSlayerRNW.coxs, dfSlayerRNW.coxt + 1, dfSlayerRNW.coxu + 1, dfSlayerRNW.coxv).aaa(dfSlayerRNW).xhb());
    }

    static boolean buy(beo beo2, int n, int n2) {
        int n3;
        DfSlayerConfig dfSlayerConfig = DfSlayer.rules();
        if (n2 < 1 || n2 > 20 || DfSlayer.get(beo2, 4840) < 2) {
            return false;
        }
        int n4 = DfSlayer.get(beo2, 4120);
        if (n == 3) {
            n3 = dfSlayerConfig.getSlotPointCost(DfSlayer.slots(beo2));
            if (n2 != 1 || n3 <= 0 || DfSlayer.slots(beo2) >= dfSlayerConfig.getMaxSlots() || n4 < n3) {
                return false;
            }
            DfSlayer.set(beo2, 4833, DfSlayer.get(beo2, 4833) + 1);
        } else if (n == 1 || n == 2) {
            n3 = (n == 1 ? dfSlayerConfig.getMasteryOrbPointCost() : dfSlayerConfig.getAncientOrbPointCost()) * n2;
            if (n3 <= 0 || n4 < n3 || !DfSlayer.grant(beo2, n == 1 ? "r_Mastery Orb" : "r_Ancient Orb", n2)) {
                return false;
            }
        } else {
            return false;
        }
        DfSlayer.set(beo2, 4120, n4 - n3);
        DfSlayer.say(beo2, "Purchased for " + n3 + " Slayer points.");
        return true;
    }

    private DfSlayer() {
    }

    static {
        visits = new WeakHashMap<beo, DfSlayerLogic>();
        lastKill = new WeakHashMap<beo, SFGUID>();
        lastRequest = new WeakHashMap<beo, Long>();
        pendingState = Collections.newSetFromMap(new WeakHashMap());
    }
}

