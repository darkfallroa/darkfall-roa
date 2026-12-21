// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.HostBridge;
import dfhost.quests.CharacterProgression;
import dfhost.quests.ProgressionLedger;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.WeakHashMap;
import spenefett.util.SFGUID;

public final class DfExperience {
    private static Properties config;
    private static boolean errorLogged;
    private static final Map<String, Node> nodes;
    private static bhk factory;
    private static final String[] STATS;
    private static final int[] ATTR;
    private static final WeakHashMap<beo, DfSlayerSouls.RecentKills> recent;
    private static final WeakHashMap<beo, Boolean> restored;
    private static final WeakHashMap<beo, Integer> partyLevel;
    private static final WeakHashMap<beo, Long> partyRequest;
    private static final Map<Integer, Node> managedTypes;
    private static boolean consolidated;

    private DfExperience() {
    }

    static String nativeCraftName(String string) {
        if (string.equals("s_Engineering")) {
            return "s_Artillery Construction";
        }
        if (string.equals("s_Engineering Mastery")) {
            return "s_Warhulk Construction";
        }
        return string;
    }

    static boolean enabled() {
        return "roa64".equals(System.getProperty("dfhost.clientProfile")) && (Boolean.getBoolean("dfhost.ptsExperience") || "true".equals(DfExperience.tables().getProperty("enabled")));
    }

    private static Path root() {
        return Paths.get(System.getProperty("dfhost.worldEdit.file"), new String[0]).toAbsolutePath().getParent().resolve("quests");
    }

    private static Properties tables() {
        Properties properties;
        block12: {
            if (config != null) {
                return config;
            }
            properties = new Properties();
            if (!"roa64".equals(System.getProperty("dfhost.clientProfile")) || System.getProperty("dfhost.worldEdit.file") == null) {
                return properties;
            }
            try {
                Path path = DfExperience.root().resolve("experience.xml");
                if (Files.exists(path, new LinkOption[0])) {
                    try (InputStream inputStream = Files.newInputStream(path, new OpenOption[0]);){
                        properties.loadFromXML(inputStream);
                    }
                }
                config = properties;
                HostBridge.hostLog("experience: tables loaded (" + properties.size() + " entries)");
            }
            catch (Exception exception) {
                if (errorLogged) break block12;
                errorLogged = true;
                HostBridge.hostLog("experience: tables unavailable " + exception);
            }
        }
        return properties;
    }

    static String loot(SFGUID sFGUID, int n) {
        String string = DfWorldGeneratorLoot.table(sFGUID);
        if (string != null || !"roa64".equals(System.getProperty("dfhost.clientProfile"))) {
            return string;
        }
        return DfExperience.tables().getProperty("loot." + hsj.bvJ().getName(n));
    }

    static void initialize() throws Exception {
        DfExperience.tables();
        if (!DfExperience.enabled() || !nodes.isEmpty()) {
            return;
        }
        LinkedHashMap<String, Node> linkedHashMap = new LinkedHashMap<String, Node>();
        for (String object : Files.readAllLines(DfExperience.root().resolve("progression.tsv"), StandardCharsets.UTF_8)) {
            if (object.trim().isEmpty()) continue;
            String[] stringArray = object.split("\\t", -1);
            if (stringArray.length < 10 || stringArray.length > 12) {
                throw new IllegalArgumentException("Invalid progression catalog row");
            }
            Node node = new Node(stringArray);
            if (node.type() <= 0) continue;
            linkedHashMap.put(node.name, node);
        }
        if (linkedHashMap.size() < 70) {
            throw new IllegalStateException("Not enough installed abilities for PTS progression");
        }
        for (Node node : linkedHashMap.values()) {
            if (!node.kind.equals("alias") && !node.kind.equals("school-passive") || linkedHashMap.containsKey(node.parents)) continue;
            throw new IllegalStateException("Unregistered shared skill for " + node.name + ": " + node.parents);
        }
        for (Node node : linkedHashMap.values()) {
            if (!node.managed()) continue;
            managedTypes.put(node.type(), node);
        }
        consolidated = !managedTypes.isEmpty();
        nodes.putAll(linkedHashMap);
        HostBridge.hostLog("experience: progression enabled with " + nodes.size() + " ability nodes");
    }

    static void register() {
        DfChatCommands.register("experience", "[state|inspect|buy|unlock] [target] [points]", "Character progression", new String[0], 0, DfExperience::command);
    }

    private static void command(DfChatCommands.Ctx ctx) {
        beo beo2 = DfChatCommands.body(ctx.pso);
        if (beo2 == null || !beo2.bbg() || !DfExperience.enabled()) {
            return;
        }
        if (ctx.args.length == 1 && ctx.args[0].equals("party")) {
            DfExperience.partyLevels(beo2);
            return;
        }
        try {
            int n;
            DfExperience.initialize();
            if (ctx.args.length == 0 || ctx.args[0].equals("state")) {
                DfExperience.snapshot(beo2, DfExperience.ledger(beo2));
                return;
            }
            if (ctx.args.length < 2 || ctx.args.length > 3 || ctx.args[1].length() > 160) {
                throw new IllegalArgumentException("Invalid progression request");
            }
            String string = new String(Base64.getUrlDecoder().decode(ctx.args[1]), StandardCharsets.UTF_8);
            ProgressionLedger progressionLedger = DfExperience.ledger(beo2);
            String string2 = ctx.args[0];
            if (string2.equals("inspect")) {
                DfExperience.selection(beo2, progressionLedger, string);
                return;
            }
            if (!string2.equals("buy") && !string2.equals("unlock")) {
                throw new IllegalArgumentException("Invalid progression request");
            }
            if (!beo2.bbg() || beo2.iH() == null || beo2.iH().LI() == null || !beo2.iH().LI().isAlive()) {
                throw new IllegalArgumentException("You must be alive and in the world.");
            }
            int n2 = n = ctx.args.length == 3 ? Integer.parseInt(ctx.args[2]) : 1;
            if (n < 1 || n > 99) {
                throw new IllegalArgumentException("Choose 1 to 99 points.");
            }
            DfExperience.spend(beo2, progressionLedger, string, n, string2.equals("unlock"));
            HostBridge.hostLog("experience: " + string2 + " character=" + beo2.Kw().getGUID().getObjectSpaceGUID() + " ability=" + string + " xpRemaining=" + progressionLedger.availableXp() + " credits=" + progressionLedger.credits());
            DfExperience.points(beo2, progressionLedger);
            DfExperience.selection(beo2, progressionLedger, string);
            DfExperience.ui(beo2, "spent|" + DfExperience.encode(string));
        }
        catch (Exception exception) {
            DfExperience.ui(beo2, "error|" + DfExperience.encode(exception.getMessage() == null ? "Progression request failed" : exception.getMessage()));
        }
    }

    private static String encode(String string) {
        return Base64.getUrlEncoder().withoutPadding().encodeToString(string.getBytes(StandardCharsets.UTF_8));
    }

    private static void ui(beo beo2, String string) {
        DfFigurinePlacement.say((Object)beo2, "[experience-ui] " + string);
    }

    private static void partyLevels(beo beo2) {
        long l = System.currentTimeMillis();
        if (l - partyRequest.getOrDefault((Object)beo2, 0L) < 4000L) {
            return;
        }
        partyRequest.put(beo2, l);
        StringBuilder stringBuilder = new StringBuilder("party");
        jis jis2 = beo2.Kw();
        for (Object e : DfPartyInfo.members((Object)jis2)) {
            beo beo3;
            SFGUID sFGUID;
            jis jis3;
            if (!(e instanceof SFGUID) || !((jis3 = DfChatCommands.pso(sFGUID = (SFGUID)e)) instanceof jis) || !DfPartyInfo.sameParty((Object)jis2, (Object)jis3) || (beo3 = jis3.bQR()) == null || !beo3.bbg()) continue;
            try {
                Integer n = partyLevel.get((Object)beo3);
                if (n == null) {
                    Path path = DfExperience.playerFile(beo3);
                    Properties properties = new Properties();
                    if (Files.exists(path, new LinkOption[0])) {
                        try (InputStream inputStream = Files.newInputStream(path, new OpenOption[0]);){
                            properties.load(inputStream);
                        }
                    }
                    n = new ProgressionLedger(properties).level();
                    partyLevel.put(beo3, n);
                }
                stringBuilder.append('|').append(sFGUID.getObjectSpaceGUID()).append(':').append(n);
            }
            catch (Exception exception) {}
        }
        DfExperience.ui(beo2, stringBuilder.toString());
    }

    private static void points(beo beo2, ProgressionLedger progressionLedger) {
        int n = progressionLedger.level();
        DfExperience.ui(beo2, "state|" + n + "|" + (progressionLedger.xp() - CharacterProgression.threshold(n)) + "|" + CharacterProgression.nextCost(n) + "|" + progressionLedger.credits() + "|0|" + progressionLedger.xp() + "|" + progressionLedger.availableXp());
    }

    private static void snapshot(beo beo2, ProgressionLedger progressionLedger) {
        DfExperience.points(beo2, progressionLedger);
        HostBridge.hostLog("experience: trainer state character=" + beo2.Kw().getGUID().getObjectSpaceGUID() + " level=" + progressionLedger.level() + " credits=" + progressionLedger.credits() + " xpRemaining=" + progressionLedger.availableXp());
        StringBuilder stringBuilder = new StringBuilder("ranks|");
        for (int i = 0; i < STATS.length; ++i) {
            stringBuilder = DfExperience.appendRank(beo2, stringBuilder, STATS[i], DfExperience.base(beo2, ATTR[i]).aBS());
        }
        stringBuilder = DfExperience.appendRank(beo2, stringBuilder, "healthMax", beo2.aup().q(354));
        stringBuilder = DfExperience.appendRank(beo2, stringBuilder, "staminaMax", beo2.aup().q(402));
        stringBuilder = DfExperience.appendRank(beo2, stringBuilder, "manaMax", beo2.aup().q(386));
        for (Node node : nodes.values()) {
            float f = node.kind.equals("retired") ? 0.0f : (node.kind.equals("baseline") && DfExperience.recallWithoutSkill(node) ? 100.0f : DfExperience.rank(beo2, node));
            stringBuilder = DfExperience.appendRank(beo2, stringBuilder, node.name, f);
        }
        DfExperience.ui(beo2, stringBuilder.toString());
        DfExperience.ui(beo2, "ranks-end|" + DfExperience.race(beo2));
    }

    private static StringBuilder appendRank(beo beo2, StringBuilder stringBuilder, String string, float f) {
        String string2 = DfExperience.encode(string) + "=" + f;
        if (stringBuilder.length() + string2.length() + 1 > 3500) {
            DfExperience.ui(beo2, stringBuilder.toString());
            stringBuilder = new StringBuilder("ranks+|");
        }
        if (stringBuilder.charAt(stringBuilder.length() - 1) != '|') {
            stringBuilder.append(',');
        }
        return stringBuilder.append(string2);
    }

    private static int attr(String string) {
        for (int i = 0; i < STATS.length; ++i) {
            if (!STATS[i].equals(string)) continue;
            return ATTR[i];
        }
        return 0;
    }

    private static float rank(beo beo2, Node node) {
        kor kor2 = node == null || beo2.aty() == null ? null : beo2.aty().jm(node.type());
        return kor2 == null ? 0.0f : kor2.NM();
    }

    private static efr base(beo beo2, int n) {
        dsy dsy2 = beo2.baZ().js(n);
        if (!(dsy2 instanceof efr)) {
            throw new IllegalArgumentException("Attribute is unavailable");
        }
        return (efr)dsy2;
    }

    private static boolean prerequisite(beo beo2, Node node) {
        return ProgressionRequirements.met(node.requirements, string -> {
            int n = hsj.bvK().getType((String)string);
            kor kor2 = n > 0 ? beo2.aty().jm(n) : null;
            return kor2 == null ? 0.0 : (double)kor2.NM();
        }, string -> {
            int n = DfExperience.attr(string.toLowerCase(Locale.ROOT));
            return n == 0 ? 0.0 : (double)DfExperience.base(beo2, n).aBS();
        });
    }

    private static String label(String string) {
        Node node = nodes.get(string);
        return node != null && !node.label.isEmpty() ? node.label : string.replaceFirst("^s_", "");
    }

    private static float limit(Node node, kor kor2, int n) {
        return Math.min(kor2.cdx(), 100.0f);
    }

    private static void selection(beo beo2, ProgressionLedger progressionLedger, String string) throws Exception {
        int n = DfExperience.attr(string);
        if (n != 0) {
            DfExperience.quote(beo2, string, DfExperience.base(beo2, n).aBS(), 110.0f, true);
            return;
        }
        Node node = nodes.get(string);
        if (node == null) {
            throw new IllegalArgumentException("This ability is not installed on this server.");
        }
        if (node.managed() || consolidated && (node.kind.equals("racial") || node.kind.equals("general"))) {
            throw new IllegalArgumentException("This ability has no separate XP rank.");
        }
        if (!DfExperience.eligible(beo2, node)) {
            throw new IllegalArgumentException("That racial skill belongs to a different race.");
        }
        kor kor2 = beo2.aty().jm(node.type());
        float f = DfExperience.rank(beo2, node);
        if (node.kind.equals("mastery")) {
            DfExperience.quote(beo2, string, f, 100.0f, false);
            DfExperience.ui(beo2, "mode|" + DfExperience.encode(string) + "|mastery");
            return;
        }
        if (kor2 == null) {
            kor2 = DfExperience.prepare(node);
        }
        if (!(kor2 instanceof aml) && !(kor2 instanceof fgx)) {
            DfExperience.ui(beo2, "error|" + DfExperience.encode("This ability uses its own progression system"));
            return;
        }
        DfExperience.quote(beo2, string, f, DfExperience.limit(node, kor2, progressionLedger.level()), false);
        DfExperience.ui(beo2, "mode|" + DfExperience.encode(string) + "|" + (node.kind.equals("mastery") ? "mastery" : (node.kind.equals("craft") ? "use" : "xp")));
    }

    private static void quote(beo beo2, String string, float f, float f2, boolean bl) {
        int n = DfExperience.trainingLevel(string);
        int n2 = DfExperience.trainingCost(string);
        StringBuilder stringBuilder = new StringBuilder("select|").append(DfExperience.encode(string)).append('|').append(f).append('|').append(f2).append('|').append(n2).append('|').append(n).append('|').append(bl || DfExperience.prerequisite(beo2, nodes.get(string)));
        for (int n3 : new int[]{1, 5, 10}) {
            stringBuilder.append('|').append(f > 0.0f && f2 > f ? ProgressionLedger.xpCost(f, Math.min(f2, f + (float)n3), bl) : 0L);
        }
        DfExperience.ui(beo2, stringBuilder.toString());
    }

    static int trainingLevel(String string) {
        if (string.equals("s_Enchantment")) {
            return 50;
        }
        return string.equals("s_Armorsmithing Mastery") || string.equals("s_Bowyer Mastery") || string.equals("s_Weaponsmithing Mastery") ? 125 : 1;
    }

    static int trainingCost(String string) {
        return DfExperience.trainingLevel(string) == 125 ? 25 : (DfExperience.trainingLevel(string) == 50 ? 20 : 1);
    }

    private static void spend(beo beo2, ProgressionLedger progressionLedger, String string, int n, boolean bl) throws Exception {
        int n2 = DfExperience.attr(string);
        if (n2 != 0 && !bl) {
            float f = DfExperience.base(beo2, n2).aBS();
            float f2 = Math.min(110.0f, f + (float)n);
            if (f2 <= f) {
                throw new IllegalArgumentException("Attribute is at its cap.");
            }
            progressionLedger.improve(true, string, f, f2);
            DfExperience.save(beo2, progressionLedger);
            DfExperience.applyAttribute(beo2, n2, f2);
            return;
        }
        Node node = nodes.get(string);
        if (node == null || node.type() <= 0) {
            throw new IllegalArgumentException("Ability is unavailable.");
        }
        if (node.managed() || consolidated && (node.kind.equals("racial") || node.kind.equals("general"))) {
            throw new IllegalArgumentException("This ability has no separate XP rank.");
        }
        if (!DfExperience.eligible(beo2, node)) {
            throw new IllegalArgumentException("That racial skill belongs to a different race.");
        }
        if (node.kind.equals("mastery")) {
            throw new IllegalArgumentException("Masteries are learned through their mastery services, not credits.");
        }
        if (node.kind.equals("craft") && !bl) {
            throw new IllegalArgumentException("Gathering and crafting advance through use, not spendable XP.");
        }
        if (!DfExperience.prerequisite(beo2, node)) {
            throw new IllegalArgumentException("Requires " + ProgressionRequirements.describe(node.requirements, DfExperience::label) + ".");
        }
        float f = DfExperience.rank(beo2, node);
        if (bl) {
            if (progressionLedger.level() < DfExperience.trainingLevel(string)) {
                throw new IllegalArgumentException("Training requires character level " + DfExperience.trainingLevel(string) + ".");
            }
            if (node.kind.equals("racial")) {
                throw new IllegalArgumentException("Racial abilities are granted by your current race.");
            }
            if (f > 0.0f) {
                throw new IllegalArgumentException("This ability is already trained.");
            }
            kor kor2 = DfExperience.prepare(node);
            if (!(kor2 instanceof aml) && !(kor2 instanceof fgx)) {
                throw new IllegalArgumentException("This ability uses its own progression system.");
            }
            progressionLedger.train(string, DfExperience.trainingCost(string));
            DfExperience.save(beo2, progressionLedger);
            DfExperience.applySkill(beo2, node, 1.0f, kor2);
            DfExperience.applyMergedRanks(beo2, progressionLedger);
            return;
        }
        kor kor3 = beo2.aty().jm(node.type());
        if (f <= 0.0f || !(kor3 instanceof aml) && !(kor3 instanceof fgx)) {
            throw new IllegalArgumentException("Learn this ability first.");
        }
        float f3 = Math.min(DfExperience.limit(node, kor3, progressionLedger.level()), f + (float)n);
        if (f3 <= f) {
            throw new IllegalArgumentException("Ability is at its current level cap.");
        }
        progressionLedger.improve(false, string, f, f3);
        DfExperience.save(beo2, progressionLedger);
        DfExperience.applySkill(beo2, node, f3, null);
        DfExperience.applyMergedRanks(beo2, progressionLedger);
    }

    private static kor prepare(Node node) {
        kor kor2;
        if (factory == null) {
            factory = new bhk(true);
        }
        if ((kor2 = factory.hG(node.type())) == null || kor2.gQ() != node.type()) {
            throw new IllegalArgumentException("Native ability definition is unavailable: " + node.name);
        }
        return kor2;
    }

    private static void applySkill(beo beo2, Node node, float f, kor kor2) {
        DfExperience.applySkill(beo2, node, f, kor2, false);
    }

    private static void applySkill(beo beo2, Node node, float f, kor kor2, boolean bl) {
        float f2 = DfExperience.rank(beo2, node);
        if (bl ? Math.abs(f2 - f) < 0.001f : f2 >= f) {
            return;
        }
        kor kor3 = beo2.aty().jm(node.type());
        if (kor3 instanceof aml || kor3 instanceof fgx) {
            kor3.cq(f);
            beo2.Ku().bk(kor3);
        } else if (kor3 == null) {
            kor3 = kor2 == null ? DfExperience.prepare(node) : kor2;
            kor3.setGUID(beo2.getMessageDelegator().DT());
            kor3.cq(f);
            beo2.bi(kor3);
        } else {
            throw new IllegalStateException("Unsupported skill " + node.name);
        }
        if (Math.abs(DfExperience.rank(beo2, node) - f) > 0.001f) {
            throw new IllegalStateException("The native skill rank did not update: " + node.name);
        }
    }

    private static void applyAttribute(beo beo2, int n, float f) {
        efr efr2 = DfExperience.base(beo2, n);
        if (efr2.aBS() >= f) {
            return;
        }
        efr2.cL(f);
        lgv.g(beo2);
        lgv.j(beo2);
        lgv.o(beo2);
    }

    private static void applyFloors(beo beo2, ProgressionLedger progressionLedger) {
        for (String string : progressionLedger.values.stringPropertyNames()) {
            Node node;
            if (string.startsWith("attribute.")) {
                int n = DfExperience.attr(string.substring(10));
                if (n <= 0) continue;
                DfExperience.applyAttribute(beo2, n, Float.parseFloat(progressionLedger.values.getProperty(string)));
                continue;
            }
            if (!string.startsWith("skill.") || (node = nodes.get(string.substring(6))) == null || node.managed() || !DfExperience.eligible(beo2, node)) continue;
            DfExperience.applySkill(beo2, node, Float.parseFloat(progressionLedger.values.getProperty(string)), null);
        }
    }

    private static float savedRank(ProgressionLedger progressionLedger, Node node) {
        return Float.parseFloat(progressionLedger.values.getProperty("skill." + node.name, "0"));
    }

    private static boolean recallWithoutSkill(Node node) {
        return node.name.equals("s_House Recall");
    }

    static float linkedRank(float f, boolean bl) {
        return Math.max(bl ? 1.0f : 0.0f, f);
    }

    private static void applyMergedRanks(beo beo2, ProgressionLedger progressionLedger) throws Exception {
        float f;
        if (!consolidated) {
            return;
        }
        LinkedHashMap<Node, Float> linkedHashMap = new LinkedHashMap<Node, Float>();
        for (Node iterator : managedTypes.values()) {
            if (!iterator.kind.equals("alias")) continue;
            Node node = nodes.get(iterator.parents);
            float f2 = linkedHashMap.containsKey(node) ? ((Float)linkedHashMap.get(node)).floatValue() : Math.max(DfExperience.rank(beo2, node), DfExperience.savedRank(progressionLedger, node));
            f = Math.max(DfExperience.rank(beo2, iterator), DfExperience.savedRank(progressionLedger, iterator));
            if (iterator.starter && f <= 1.0f) {
                f = 0.0f;
            }
            linkedHashMap.put(node, Float.valueOf(Math.min(100.0f, Math.max(f2, f))));
        }
        boolean bl = false;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Node node = (Node)entry.getKey();
            f = ((Float)entry.getValue()).floatValue();
            bl |= progressionLedger.preserveSkillRank(node.name, f);
            DfExperience.applySkill(beo2, node, f, null);
        }
        for (Node node : managedTypes.values()) {
            float f3;
            if (node.kind.equals("alias")) {
                f3 = ((Float)linkedHashMap.get(nodes.get(node.parents))).floatValue();
                f = DfExperience.linkedRank(f3, node.starter);
                if (!(f > 0.0f)) continue;
                DfExperience.applySkill(beo2, node, f, null, true);
                continue;
            }
            if (node.kind.equals("baseline") && !DfExperience.recallWithoutSkill(node)) {
                DfExperience.applySkill(beo2, node, 100.0f, null);
                continue;
            }
            if (!node.kind.equals("school-passive") || !((f3 = DfExperience.rank(beo2, nodes.get(node.parents))) > 0.0f)) continue;
            DfExperience.applySkill(beo2, node, f3, null, true);
        }
        for (Node node : nodes.values()) {
            if (!node.kind.equals("racial") || !DfExperience.eligible(beo2, node)) continue;
            DfExperience.applySkill(beo2, node, 100.0f, null);
        }
        if (bl) {
            DfExperience.save(beo2, progressionLedger);
        }
    }

    public static void initializePlayer(beo beo2) {
        if (!DfExperience.enabled()) {
            return;
        }
        try {
            DfExperience.initialize();
            if (consolidated) {
                DfExperience.ledger(beo2);
                StringBuilder stringBuilder = new StringBuilder("experience: shared ranks");
                for (String string : new String[]{"Greatswords", "Whirlwind Attack_Greatsword", "Power Attack_Greatsword", "Disabling Blow_Greatsword", "Knockback_Greatsword", "Archery", "Disabling Shot", "Air Magic", "Arcane Magic", "Elemental Weakness", "Physical Weakness"}) {
                    stringBuilder.append(" ").append(string).append("=").append(DfExperience.rank(beo2, nodes.get("s_" + string)));
                }
                HostBridge.hostLog(stringBuilder.toString());
            }
        }
        catch (Exception exception) {
            HostBridge.hostLog("experience: could not initialize shared skills: " + exception);
        }
    }

    public static boolean retired(kor kor2) {
        Node node = managedTypes.get(kor2.gQ());
        return node != null && node.kind.equals("retired") && kor2.aty() != null && kor2.aty().bWI() instanceof beo;
    }

    public static boolean stopSkillGain(kor kor2) {
        if (!DfExperience.enabled() || kor2 == null || kor2.aty() == null || !(kor2.aty().bWI() instanceof beo)) {
            return false;
        }
        dux dux2 = hsj.bvK();
        Node node = nodes.get(hsj.bvK().getName(kor2.gQ()));
        if (node != null && node.managed()) {
            return true;
        }
        if (node != null && (node.kind.equals("craft") || node.kind.equals("mastery"))) {
            return false;
        }
        for (String string : new String[]{"s_Spells", "s_Magic Skills", "s_Weapon Skills", "s_Combat Skills", "s_General Skills"}) {
            int n = dux2.getType(string);
            if (n <= 0 || !dux2.isDescendant(kor2.gQ(), n)) continue;
            return true;
        }
        return false;
    }

    public static boolean stopAttributeGain(hdb hdb2) {
        return DfExperience.enabled() && hdb2.bWI() instanceof beo;
    }

    public static boolean stopInheritedSkillGain(hdb hdb2, cvz cvz2) {
        return DfExperience.enabled() && DfExperience.stopSkillGain(hdb2.jm(cvz2.gQ()));
    }

    public static void gather(kor kor2) {
        DfTownProjects.gathered(kor2);
        if (!DfExperience.enabled() || kor2 == null || !(kor2.aty().bWI() instanceof beo)) {
            return;
        }
        try {
            String string = DfExperience.tables().getProperty("gather." + hsj.bvK().getName(kor2.gQ()));
            if (string != null) {
                DfExperience.credit((beo)((Object)kor2.aty().bWI()), Integer.parseInt(string));
            }
        }
        catch (Exception exception) {
            HostBridge.hostLog("experience: gathering award failed " + exception);
        }
    }

    private static Path playerFile(beo beo2) {
        return DfExperience.root().resolve("experience").resolve(beo2.Kw().getGUID().getObjectSpaceGUID() + ".properties");
    }

    private static ProgressionLedger ledger(beo beo2) throws Exception {
        Object object;
        Path path = DfExperience.playerFile(beo2);
        Properties properties = new Properties();
        if (Files.exists(path, new LinkOption[0])) {
            object = Files.newInputStream(path, new OpenOption[0]);
            try {
                properties.load((InputStream)object);
            }
            finally {
                if (object != null) {
                    ((InputStream)object).close();
                }
            }
        }
        object = new ProgressionLedger(properties);
        if (!"2".equals(properties.getProperty("trainer.version"))) {
            ((ProgressionLedger)object).migrate(0, 0);
            DfExperience.save(beo2, (ProgressionLedger)object);
            HostBridge.hostLog("experience: AC trainer migrated character=" + beo2.Kw().getGUID().getObjectSpaceGUID() + " level=" + ((ProgressionLedger)object).level());
        }
        if (!DfExperience.race(beo2).equals(properties.getProperty("racial.race"))) {
            DfExperience.transferRacials(beo2, (ProgressionLedger)object);
            DfExperience.save(beo2, (ProgressionLedger)object);
        }
        if (!restored.containsKey((Object)beo2)) {
            DfExperience.applyFloors(beo2, (ProgressionLedger)object);
            DfExperience.applyMergedRanks(beo2, (ProgressionLedger)object);
            restored.put(beo2, Boolean.TRUE);
        }
        partyLevel.put(beo2, ((ProgressionLedger)object).level());
        return object;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void save(beo beo2, ProgressionLedger progressionLedger) throws Exception {
        Path path = DfExperience.playerFile(beo2);
        Path path2 = path.getParent();
        Files.createDirectories(path2, new FileAttribute[0]);
        Path path3 = Files.createTempFile(path2, "experience-", ".pending", new FileAttribute[0]);
        try {
            try (FileOutputStream fileOutputStream = new FileOutputStream(path3.toFile());){
                progressionLedger.values.store(fileOutputStream, "Character progression");
                fileOutputStream.getFD().sync();
            }
            Files.move(path3, path, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            partyLevel.put(beo2, progressionLedger.level());
        }
        finally {
            Files.deleteIfExists(path3);
        }
    }

    static int credit(beo beo2, int n) throws Exception {
        if (!DfExperience.enabled() || n <= 0) {
            return 0;
        }
        DfExperience.initialize();
        ProgressionLedger progressionLedger = DfExperience.ledger(beo2);
        long l = DfTownProjects.experienceUnits(beo2, n) + (long)Integer.parseInt(progressionLedger.values.getProperty("standing.xpRemainder", "0"));
        n = (int)Math.min(Integer.MAX_VALUE, l / 100L);
        progressionLedger.values.setProperty("standing.xpRemainder", Long.toString(l % 100L));
        long l2 = progressionLedger.xp();
        long l3 = CharacterProgression.award(l2, n);
        if (l3 == l2) {
            return 0;
        }
        progressionLedger.values.setProperty("xp", Long.toString(l3));
        DfExperience.save(beo2, progressionLedger);
        int n2 = CharacterProgression.level(l3);
        int n3 = (int)(l3 - l2);
        DfFigurinePlacement.say((Object)beo2, "[Experience] +" + n3 + " XP (level " + n2 + ")");
        DfExperience.points(beo2, progressionLedger);
        return n3;
    }

    static void validateCredits(beo beo2, int n) throws Exception {
        if (!DfExperience.enabled()) {
            throw new IllegalArgumentException("Character experience is not enabled");
        }
        DfExperience.initialize();
        ProgressionLedger progressionLedger = DfExperience.ledger(beo2);
        progressionLedger.grantCredits(n);
    }

    static void grantCredits(beo beo2, int n) throws Exception {
        DfExperience.initialize();
        ProgressionLedger progressionLedger = DfExperience.ledger(beo2);
        progressionLedger.grantCredits(n);
        DfExperience.save(beo2, progressionLedger);
        DfExperience.points(beo2, progressionLedger);
    }

    static void kill(beo beo3, SFGUID sFGUID, int n) {
        if (!(DfExperience.enabled() && DfSlayerSouls.monster(n) && recent.computeIfAbsent(beo3, beo2 -> new DfSlayerSouls.RecentKills()).first(sFGUID, System.nanoTime()))) {
            return;
        }
        try {
            String string = DfExperience.tables().getProperty("kill." + hsj.bvJ().getName(n));
            int n2 = string == null ? Math.max(0, Math.round(DfSlayerResources.bry(n))) : Integer.parseInt(string);
            DfExperience.credit(beo3, n2);
        }
        catch (Exception exception) {
            HostBridge.hostLog("experience: kill award failed " + exception);
        }
    }

    private static String race(beo beo2) {
        String string = DfRecall.raceName(beo2.Kw()).toLowerCase(Locale.ROOT);
        for (String string2 : new String[]{"human", "dwarf", "alfar", "mahirim", "mirdain", "ork"}) {
            if (!string.contains(string2)) continue;
            return string2;
        }
        return "";
    }

    private static boolean eligible(beo beo2, Node node) {
        return !node.kind.equals("racial") || node.parents.equals(DfExperience.race(beo2));
    }

    private static void transferRacials(beo beo2, ProgressionLedger progressionLedger) throws Exception {
        String string = DfExperience.race(beo2);
        for (Node iterator : nodes.values()) {
            if (!iterator.kind.equals("racial")) continue;
            int entry = DfExperience.slot(iterator);
            float f = Math.max(DfExperience.rank(beo2, iterator), Float.parseFloat(progressionLedger.values.getProperty("skill." + iterator.name, "0")));
            progressionLedger.rememberRacial(entry, f);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Node node : nodes.values()) {
            if (!node.kind.equals("racial") || !DfExperience.eligible(beo2, node)) continue;
            linkedHashMap.put(node, DfExperience.prepare(node));
        }
        for (Node node : nodes.values()) {
            if (!node.kind.equals("racial") || DfExperience.eligible(beo2, node)) continue;
            progressionLedger.values.remove("skill." + node.name);
            for (int i = 0; i < 32 && beo2.aty().jm(node.type()) != null; ++i) {
                kor kor2 = beo2.aty().Gp(node.type());
                if (kor2 == null) continue;
                kor2.selfDestruct();
            }
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Node node = (Node)entry.getKey();
            float f = progressionLedger.racialRank(DfExperience.slot(node));
            progressionLedger.values.setProperty("skill." + node.name, Float.toString(f));
            DfExperience.applySkill(beo2, node, f, (kor)entry.getValue());
        }
        progressionLedger.values.setProperty("racial.race", string);
    }

    private static int slot(Node node) {
        return node.racialSlot;
    }

    static void raceChanged(beo beo2) throws Exception {
        if (beo2 == null || !DfExperience.enabled()) {
            return;
        }
        DfExperience.initialize();
        ProgressionLedger progressionLedger = DfExperience.ledger(beo2);
        DfExperience.snapshot(beo2, progressionLedger);
    }

    static {
        nodes = new LinkedHashMap<String, Node>();
        STATS = new String[]{"strength", "vitality", "dexterity", "quickness", "intelligence", "wisdom"};
        ATTR = new int[]{208, 224, 160, 192, 176, 240};
        recent = new WeakHashMap();
        restored = new WeakHashMap();
        partyLevel = new WeakHashMap();
        partyRequest = new WeakHashMap();
        managedTypes = new LinkedHashMap<Integer, Node>();
    }

    private static final class Node {
        final String kind;
        final String name;
        final String school;
        final String parents;
        final String requirements;
        final String label;
        final int level;
        final int cost;
        final int racialSlot;
        final boolean starter;

        Node(String[] stringArray) {
            this.kind = stringArray[0];
            this.name = stringArray[1];
            this.school = stringArray[2];
            this.level = Integer.parseInt(stringArray[3]);
            this.cost = Integer.parseInt(stringArray[4]);
            this.parents = stringArray[5];
            this.racialSlot = Integer.parseInt(stringArray[6]);
            this.starter = stringArray[9].equals("1");
            this.requirements = stringArray.length > 10 ? stringArray[10] : "";
            this.label = stringArray.length > 11 ? stringArray[11] : "";
        }

        int type() {
            return hsj.bvK().getType(DfExperience.nativeCraftName(this.name));
        }

        boolean managed() {
            return this.kind.equals("alias") || this.kind.equals("baseline") || this.kind.equals("retired") || this.kind.equals("school-passive");
        }
    }
}

