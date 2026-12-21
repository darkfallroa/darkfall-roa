// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.HostBridge;
import dfhost.quests.TownProjects;
import dfhost.terrain.Tiles;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ThreadLocalRandom;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class DfTownProjects {
    private static final Map<Integer, TownProjects.State> states = new HashMap<Integer, TownProjects.State>();
    private static final Map<Integer, Long> polled = new HashMap<Integer, Long>();
    private static final Map<Integer, LinkedHashSet<Long>> kills = new HashMap<Integer, LinkedHashSet<Long>>();
    private static final Map<Integer, Map<Long, Long>> playerKills = new HashMap<Integer, Map<Long, Long>>();
    private static final WeakHashMap<kor, Integer> pendingFish = new WeakHashMap();
    private static final Map<Integer, Visit> boardVisits = new HashMap<Integer, Visit>();
    private static final Set<String> located = new HashSet<String>();
    private static final Map<String, DfQuestTargets.Entry> boards = new LinkedHashMap<String, DfQuestTargets.Entry>();
    private static long boardAttempt;
    private static boolean registered;
    private static boolean catalogReady;
    private static boolean configured;
    private static boolean configErrorLogged;
    private static long nextTick;

    static void register() {
        if (registered) {
            return;
        }
        registered = true;
        DfChatCommands.register("town", "[list|accept|claim|track|abandon] [task]", "Sanguine town projects", new String[0], 0, (DfChatCommands.Handler)new /* Unavailable Anonymous Inner Class!! */);
    }

    private static int id(beo beo2) {
        return beo2.Kw().getGUID().getObjectSpaceGUID();
    }

    static List<TownProjects.Task> tasks() throws IOException {
        if (!configured) {
            Path path;
            String string = System.getProperty("dfhost.worldEdit.file");
            if (string != null && Files.exists(path = Paths.get(string, new String[0]).toAbsolutePath().getParent().resolve("quests/town-projects.xml"), new LinkOption[0])) {
                Properties properties = new Properties();
                try (InputStream inputStream = Files.newInputStream(path, new OpenOption[0]);){
                    properties.loadFromXML(inputStream);
                }
                TownProjects.configure((Properties)properties);
                HostBridge.hostLog((String)("town projects: configuration loaded (" + TownProjects.boards().size() + " boards)"));
            }
            configured = true;
        }
        return TownProjects.tasks();
    }

    private static Path file(beo beo2) {
        String string = System.getProperty("dfhost.worldEdit.file");
        if (string == null) {
            throw new IllegalStateException("Instance-local state path is missing");
        }
        return Paths.get(string, new String[0]).toAbsolutePath().getParent().resolve("town-projects").resolve(DfTownProjects.id(beo2) + ".properties");
    }

    private static TownProjects.State state(beo beo2) throws Exception {
        DfTownProjects.tasks();
        TownProjects.State state = states.get(DfTownProjects.id(beo2));
        long l = System.currentTimeMillis();
        if (state == null) {
            Path path = DfTownProjects.file(beo2);
            state = new TownProjects.State(l);
            if (Files.exists(path, new LinkOption[0])) {
                if (Files.size(path) > 32768L) {
                    throw new IOException("Town record is too large");
                }
                Properties properties = new Properties();
                try (InputStream inputStream = Files.newInputStream(path, new OpenOption[0]);){
                    properties.load(inputStream);
                }
                state = TownProjects.State.decode((Properties)properties, (long)l);
                if (!Long.toString(state.day).equals(properties.getProperty("day")) || !Long.toString(TownProjects.resetInterval()).equals(properties.getProperty("interval"))) {
                    DfTownProjects.save(beo2, state);
                }
            }
            states.put(DfTownProjects.id(beo2), state);
        }
        long l2 = state.day;
        state.refresh(l);
        if (l2 != state.day) {
            DfTownProjects.save(beo2, state);
        }
        return state;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void save(beo beo2, TownProjects.State state) throws Exception {
        Path path = DfTownProjects.file(beo2);
        Files.createDirectories(path.getParent(), new FileAttribute[0]);
        Path path2 = Files.createTempFile(path.getParent(), "town-", ".pending", new FileAttribute[0]);
        try {
            try (FileOutputStream fileOutputStream = new FileOutputStream(path2.toFile());){
                state.encode().store(fileOutputStream, "Local town task state and reward receipts");
                fileOutputStream.getFD().sync();
            }
            Files.move(path2, path, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        }
        finally {
            Files.deleteIfExists(path2);
        }
    }

    private static void ui(beo beo2, String string) {
        DfFigurinePlacement.say((Object)beo2, (String)("[town-ui] " + string));
    }

    private static String text(String string) {
        return Base64.getEncoder().encodeToString(string.getBytes(StandardCharsets.UTF_8));
    }

    private static SFVector3 at(beo beo2) {
        return beo2.bu() == null ? null : beo2.bu().getPosition();
    }

    private static boolean near(beo beo2, float f, float f2, float f3) {
        SFVector3 sFVector3 = DfTownProjects.at(beo2);
        return sFVector3 != null && sFVector3.y > 0.0f && Math.hypot(sFVector3.x - f, sFVector3.z - f2) <= (double)f3;
    }

    private static int onHand(beo beo2, TownProjects.Task task) {
        gxu gxu2 = DfLootBoxes.inventory(beo2);
        int n = hsj.bvJ().getType(task.resource);
        int n2 = 0;
        if (gxu2 != null && n > 0) {
            for (Object v : gxu2.ccW().aoX().values()) {
                buk buk2;
                jyq jyq2 = ((aji)v).xA();
                if (!(jyq2 instanceof buk) || (buk2 = (buk)jyq2).br() != n || !gxu2.ccX().ix(buk2.getGUID())) continue;
                n2 += Math.max(0, buk2.eo());
            }
        }
        return n2;
    }

    private static void catalog() throws Exception {
        if (catalogReady) {
            return;
        }
        File file = new File(System.getProperty("dfhost.dataRoot"));
        Tiles tiles = new Tiles(file);
        DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
        documentBuilderFactory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        documentBuilderFactory.setExpandEntityReferences(false);
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        for (TownProjects.Task task : DfTownProjects.tasks()) {
            int n;
            int n2 = task.kind.equals("pvp") ? 1 : (n = "gather".equals(task.kind) ? hsj.bvK().getType(task.resource) : hsj.bvJ().getType(task.resource));
            if (n <= 0 || task.rewardCount > 0 && hsj.bvJ().getType(task.reward) <= 0) {
                throw new IllegalStateException("Missing task resource " + task.id);
            }
            if (!"kill".equals(task.kind)) continue;
            double d = Double.MAX_VALUE;
            int n3 = hsj.bvJ().getType(task.resource);
            block1: for (Tiles.Spawnpoint spawnpoint : tiles.spawnpoints()) {
                double d2;
                double d3 = d2 = task.daily ? Double.MAX_VALUE : Math.hypot((double)spawnpoint.x - 4750.5063, (double)spawnpoint.z + 2628.8965);
                if (task.daily) {
                    for (Object object2 : TownProjects.boards()) {
                        d2 = Math.min(d2, Math.sqrt(object2.distanceSquared(spawnpoint.x, spawnpoint.y, spawnpoint.z)));
                    }
                }
                if (d2 >= d || !task.daily && (spawnpoint.y <= 0.0f || d2 > 1800.0)) continue;
                Object object = (int[])hashMap.get(spawnpoint.descriptionFile);
                if (object == null) {
                    Object object2;
                    object2 = new File(file, "xml-files/object/spawnpoint/" + spawnpoint.descriptionFile);
                    NodeList nodeList = ((File)object2).isFile() ? documentBuilderFactory.newDocumentBuilder().parse((File)object2).getElementsByTagName("SFResourceName") : null;
                    object = new int[nodeList == null ? 0 : nodeList.getLength()];
                    for (int i = 0; i < ((Object)object).length; ++i) {
                        NodeList nodeList2 = ((Element)nodeList.item(i)).getElementsByTagName("SFString");
                        if (nodeList2.getLength() <= 0) continue;
                        object[i] = hsj.bvJ().getType(((Element)nodeList2.item(0)).getAttribute("Value"));
                    }
                    hashMap.put(spawnpoint.descriptionFile, object);
                }
                for (TownProjects.Board board : object) {
                    if (board <= 0 || board != n3 && !hsj.bvJ().isDescendant((int)board, n3)) continue;
                    d = d2;
                    task.x = spawnpoint.x;
                    task.y = spawnpoint.y;
                    task.z = spawnpoint.z;
                    located.add(task.id);
                    continue block1;
                }
            }
        }
        catalogReady = true;
    }

    private static void snapshot(beo beo2, boolean bl) throws Exception {
        DfTownProjects.snapshot(beo2, bl ? "open" : "update");
    }

    private static void snapshot(beo beo2, String string) throws Exception {
        DfTownProjects.catalog();
        TownProjects.State state = DfTownProjects.state(beo2);
        long l = System.currentTimeMillis();
        if (state.prepareOffers()) {
            DfTownProjects.save(beo2, state);
        }
        String string2 = "";
        DfTownProjects.ui(beo2, "begin|" + TownProjects.refreshAt((long)l) + "|" + state.standing + "|" + (string2.isEmpty() ? state.tracked : string2) + "|" + string);
        StringBuilder stringBuilder = new StringBuilder("bonuses");
        for (int task : state.bonuses) {
            stringBuilder.append('|').append(task);
        }
        DfTownProjects.ui(beo2, stringBuilder.toString());
        Object object = new StringBuilder("offers");
        for (int n : state.offers()) {
            ((StringBuilder)object).append('|').append(n);
        }
        DfTownProjects.ui(beo2, ((StringBuilder)object).toString());
        DfTownProjects.ui(beo2, "limit|" + state.used() + "|" + TownProjects.maximum());
        TownProjects.Board board = DfTownProjects.nearestBoard(beo2);
        for (TownProjects.Task entry : DfTownProjects.tasks()) {
            int n;
            n = state.count(entry, DfTownProjects.onHand(beo2, entry));
            String string3 = state.status(entry);
            if (!entry.daily && "kill".equals(entry.kind) && !located.contains(entry.id) && "available".equals(string3)) {
                string3 = "unavailable";
            }
            boolean bl = board != null && entry.daily && (!entry.kind.equals("kill") || n >= entry.goal || !located.contains(entry.id));
            DfTownProjects.ui(beo2, "row|" + entry.id + "|" + DfTownProjects.text(entry.section) + "|" + DfTownProjects.text(entry.title) + "|" + DfTownProjects.text(entry.description) + "|" + entry.kind + "|" + (entry.kind.equals("pvp") ? 0 : hsj.bvJ().getType(entry.kind.equals("gather") ? (entry.resource.equals("s_Logging") ? "r_Timber" : (entry.resource.equals("s_Mining") ? "r_Iron Ore" : (entry.resource.equals("s_Fishing") ? "r_Fish" : "r_Mandrake"))) : entry.resource)) + "|" + entry.goal + "|" + state.gold(entry) + "|" + (entry.rewardCount > 0 ? hsj.bvJ().getType(entry.reward) : 0) + "|" + entry.rewardCount + "|" + state.renown(entry) + "|" + entry.daily + "|" + string3 + "|" + Math.min(entry.goal, n) + "|" + (bl ? board.x : entry.x) + "|" + (bl ? board.y : entry.y) + "|" + (bl ? board.z : entry.z));
            DfTownProjects.ui(beo2, "projectxp|" + entry.id + "|" + entry.xp);
        }
        for (DfQuestTargets.Entry entry : boards.values()) {
            DfTownProjects.ui(beo2, "boardid|" + DfTownProjects.identity(entry.guid) + "|" + DfTownProjects.identity(entry.mesh) + "|" + DfTownProjects.text(entry.display));
        }
        DfTownProjects.ui(beo2, "end");
        polled.put(DfTownProjects.id(beo2), l);
    }

    static void refresh(beo beo2) throws Exception {
        DfTownProjects.snapshot(beo2, false);
    }

    static long experienceUnits(beo beo2, int n) throws Exception {
        return DfTownProjects.state(beo2).experienceUnits(n);
    }

    static long marketTax(beo beo2, long l) throws Exception {
        return DfTownProjects.state(beo2).marketTax(l);
    }

    public static void gatherRewards(kor kor2, ft[] ftArray) {
        if (!"roa64".equals(System.getProperty("dfhost.clientProfile")) || kor2 == null || kor2.aty() == null || !(kor2.aty().bWI() instanceof beo) || ftArray == null) {
            return;
        }
        try {
            TownProjects.State state = DfTownProjects.state((beo)kor2.aty().bWI());
            for (ft ft2 : ftArray) {
                if (ft2 == null || ft2.jW <= 0) continue;
                ft2.jW = state.gathered(ft2.jW, ThreadLocalRandom.current().nextDouble());
            }
            if ("s_Fishing".equals(hsj.bvK().getName(kor2.gQ()))) {
                int n = hsj.bvJ().getType("r_Fish");
                int n2 = 0;
                for (ft ft3 : ftArray) {
                    if (ft3 == null || ft3.jW <= 0 || n <= 0 || ft3.ResourceType != n && !hsj.bvJ().isDescendant(ft3.ResourceType, n)) continue;
                    n2 = Math.addExact(n2, ft3.jW);
                }
                pendingFish.put(kor2, n2);
            }
        }
        catch (Exception exception) {
            HostBridge.hostLog((String)("standing: gathering bonus unavailable " + exception));
        }
    }

    static void gathered(kor kor2) {
        if (kor2 == null || kor2.aty() == null || !(kor2.aty().bWI() instanceof beo)) {
            return;
        }
        String string = hsj.bvK().getName(kor2.gQ());
        Integer n = pendingFish.remove(kor2);
        DfTownProjects.action((beo)kor2.aty().bWI(), "gather", string, string.equals("s_Fishing") ? (n == null ? 0 : n) : 1);
    }

    static void action(beo beo2, String string, String string2, int n) {
        try {
            DfTownProjects.tasks();
            TownProjects.State state = DfTownProjects.state(beo2);
            if (state.action(string, string2, n)) {
                DfTownProjects.save(beo2, state);
                DfTownProjects.snapshot(beo2, false);
            }
        }
        catch (Exception exception) {
            HostBridge.hostLog((String)("town action credit failed: " + exception));
        }
    }

    static boolean hasOffer(beo beo2) throws Exception {
        TownProjects.State state = DfTownProjects.state(beo2);
        for (TownProjects.Task task : DfTownProjects.tasks()) {
            if (task.daily || !state.status(task).equals("available") || task.kind.equals("kill") && !located.contains(task.id)) continue;
            return true;
        }
        return false;
    }

    private static TownProjects.Board nearestBoard(beo beo2) {
        SFVector3 sFVector3 = DfTownProjects.at(beo2);
        if (sFVector3 == null) {
            return null;
        }
        TownProjects.Board board = null;
        float f = Float.MAX_VALUE;
        for (TownProjects.Board board2 : TownProjects.boards()) {
            float f2;
            if (!boards.containsKey(board2.id) || !((f2 = board2.distanceSquared(sFVector3.x, sFVector3.y, sFVector3.z)) < f)) continue;
            f = f2;
            board = board2;
        }
        return board;
    }

    private static boolean atBoard(beo beo2, TownProjects.Board board) {
        SFVector3 sFVector3 = DfTownProjects.at(beo2);
        return beo2.bbg() && sFVector3 != null && board.distanceSquared(sFVector3.x, sFVector3.y, sFVector3.z) <= 64.0f;
    }

    private static void requireBoard(beo beo2) {
        Visit visit = boardVisits.get(DfTownProjects.id(beo2));
        if (visit == null || visit.until < System.currentTimeMillis() || !DfTownProjects.atBoard(beo2, visit.board)) {
            throw new IllegalArgumentException("Use a Town Projects board nearby.");
        }
    }

    private static String identity(SFGUID sFGUID) {
        return sFGUID.getObjectSpaceGUID() + ":" + sFGUID.getObjectGUID();
    }

    static boolean useBoard(SFGUID sFGUID, gcu gcu2) {
        TownProjects.Board board;
        TownProjects.Board board2 = null;
        Iterator iterator = TownProjects.boards().iterator();
        while (iterator.hasNext()) {
            board = (TownProjects.Board)iterator.next();
            DfQuestTargets.Entry entry = boards.get(board.id);
            if (entry == null || !entry.guid.equalsWithoutNodeID(gcu2.getGUID())) continue;
            board2 = board;
            break;
        }
        if (board2 == null) {
            return false;
        }
        Object object = iterator = sFGUID == null ? null : jej.gcl.br(sFGUID);
        Object object2 = iterator instanceof beo ? (beo)iterator : (board = iterator instanceof jis ? ((jis)iterator).bQR() : null);
        if (board == null || !DfTownProjects.atBoard((beo)board, board2)) {
            return true;
        }
        try {
            boardVisits.put(DfTownProjects.id((beo)board), new Visit(board2, System.currentTimeMillis() + 300000L));
            DfTownProjects.snapshot((beo)board, "board");
            HostBridge.hostLog((String)("town board: opened for " + DfTownProjects.id((beo)board)));
        }
        catch (Exception exception) {
            DfTownProjects.ui((beo)board, "error|" + DfTownProjects.text("Town Projects could not be opened."));
            HostBridge.hostLog((String)("town board open: " + exception));
        }
        return true;
    }

    private static void maintainBoard(long l) {
        if (!"roa64".equals(System.getProperty("dfhost.clientProfile")) || jej.gcl == null || bvd.cWR == null || l < boardAttempt) {
            return;
        }
        boardAttempt = l + 10000L;
        SFGUID sFGUID = bvd.cWR.getOSGUID();
        if (jej.gcl.bx(sFGUID) == null || jej.gcl.bt(sFGUID) == null) {
            return;
        }
        for (TownProjects.Board board : TownProjects.boards()) {
            DfQuestTargets.Entry entry = boards.get(board.id);
            if (entry != null && jej.gcl.br(entry.guid) != null) continue;
            DfQuestTargets.Entry entry2 = new DfQuestTargets.Entry();
            entry2.resource = "r_Slayer Contract Board";
            entry2.type = hsj.bvJ().getType(entry2.resource);
            if (entry2.type <= 0) {
                return;
            }
            entry2.display = board.name;
            entry2.description = "prop/all/starting_village_props/post_board.xml";
            entry2.pos = new SFVector3(board.x, board.y, board.z);
            entry2.rot = new SFVector3(0.0f, board.yaw, 0.0f);
            String string = DfQuestTargets.create((DfQuestTargets.Entry)entry2, (SFObjectSpaceManager)jej.gcl, (SFGUID)sFGUID);
            if (string != null) {
                HostBridge.hostLog((String)("town board: placement failed: " + board.id + " " + string));
                continue;
            }
            boards.put(board.id, entry2);
            HostBridge.hostLog((String)("town board: placed " + entry2.guid + " id=" + board.id + " model=" + entry2.description + " at " + entry2.pos + " yaw=" + board.yaw));
        }
    }

    static void authoredEvent(beo beo2, String string, String string2, List<String> list) {
        String string3 = UUID.randomUUID().toString();
        for (String string4 : list) {
            DfTownProjects.ui(beo2, "receiptReward|" + string3 + "|" + string4);
        }
        DfTownProjects.ui(beo2, "event|" + string3 + "|" + string + "|" + string2 + "|0|0|0");
    }

    static void validateStanding(beo beo2, int n) throws Exception {
        Math.addExact(DfTownProjects.state((beo)beo2).standing, n);
    }

    static void grantStanding(beo beo2, int n) throws Exception {
        TownProjects.State state = DfTownProjects.state(beo2);
        int n2 = state.standing;
        state.standing = Math.addExact(n2, n);
        try {
            DfTownProjects.save(beo2, state);
        }
        catch (Exception exception) {
            state.standing = n2;
            throw exception;
        }
    }

    static void command(DfChatCommands.Ctx ctx) throws Exception {
        beo beo2 = DfChatCommands.body(ctx.pso);
        if (beo2 == null) {
            return;
        }
        try {
            String string;
            if (ctx.args.length > 2) {
                throw new IllegalArgumentException("Invalid town request");
            }
            if (ctx.args.length == 2 && DfPremiumSkins.command(beo2, ctx.args[0], ctx.args[1])) {
                return;
            }
            DfTownProjects.catalog();
            String string2 = string = ctx.args.length == 0 ? "open" : ctx.args[0];
            if ("list".equals(string) || "open".equals(string)) {
                DfTownProjects.snapshot(beo2, "open".equals(string));
                return;
            }
            if (ctx.args.length != 2) {
                throw new IllegalArgumentException("Choose a town task");
            }
            TownProjects.State state = DfTownProjects.state(beo2);
            if ("bonus".equals(string)) {
                state.chooseOffered(Integer.parseInt(ctx.args[1]));
                DfTownProjects.save(beo2, state);
                DfTownProjects.snapshot(beo2, false);
                return;
            }
            String cfr_ignored_0 = ctx.args[1];
            if (false) {
                return;
            }
            TownProjects.Task task = TownProjects.task((String)ctx.args[1]);
            if ("track".equals(string)) {
                if (!"active".equals(state.status(task))) {
                    throw new IllegalArgumentException("Accept this quest first");
                }
                state.tracked = task.id;
            } else if ("untrack".equals(string)) {
                if (state.tracked.equals(task.id)) {
                    state.tracked = "";
                }
            } else if ("abandon".equals(string)) {
                state.abandon(task);
            } else {
                if (beo2.iH() == null || beo2.iH().LI() == null || !beo2.iH().LI().isAlive()) {
                    throw new IllegalArgumentException("You must be alive");
                }
                if (task.daily) {
                    DfTownProjects.requireBoard(beo2);
                } else if (!DfTownProjects.near(beo2, 4750.5063f, -2628.8965f, 200.0f)) {
                    throw new IllegalArgumentException("Return to the Sanguine councillor");
                }
                if ("accept".equals(string)) {
                    if (!task.daily && "kill".equals(task.kind) && !located.contains(task.id)) {
                        throw new IllegalArgumentException("This hunt has no verified nearby spawn");
                    }
                    state.accept(task);
                } else {
                    if ("claim".equals(string)) {
                        DfTownProjects.claim(beo2, state, task);
                        DfTownProjects.snapshot(beo2, false);
                        return;
                    }
                    throw new IllegalArgumentException("Invalid town action");
                }
            }
            DfTownProjects.save(beo2, state);
            DfTownProjects.snapshot(beo2, false);
            if ("accept".equals(string)) {
                DfTownProjects.event(beo2, "accepted", task, 0, 0, 0);
            }
        }
        catch (Exception exception) {
            states.remove(DfTownProjects.id(beo2));
            DfTownProjects.ui(beo2, "error|" + DfTownProjects.text(exception.getMessage() == null ? "Town task unavailable" : exception.getMessage()));
        }
    }

    private static void event(beo beo2, String string, TownProjects.Task task, int n, int n2, int n3) {
        DfTownProjects.ui(beo2, "event|" + UUID.randomUUID() + "|" + string + "|" + task.id + "|" + n + "|" + n2 + "|" + n3);
    }

    static buk make(beo beo2, String string, int n) {
        int n2 = hsj.bvJ().getType(string);
        if (n2 <= 0 || n < 1) {
            throw new IllegalArgumentException("Invalid reward");
        }
        buk buk2 = new buk();
        buk2.setGUID(beo2.getMessageDelegator().DT());
        buk2.S(n2);
        buk2.a(((cex)hsj.bvJ().pi(n2)).zr());
        buk2.aa(n);
        efr efr2 = new efr();
        efr2.setType(1104);
        efr2.cL(DfTalismans.unitWeight((int)n2) * (float)n);
        buk2.c((dsy)efr2);
        DfTalismans.prepare((jyq)buk2);
        return buk2;
    }

    private static void claim(beo beo2, TownProjects.State state, TownProjects.Task task) throws Exception {
        int n;
        int n2;
        gxu gxu2 = DfLootBoxes.inventory(beo2);
        if (gxu2 == null || gxu2.ccW().aoX().size() > 1850) {
            throw new IllegalArgumentException("Make room in your backpack");
        }
        LinkedHashMap<buk, Integer> linkedHashMap = new LinkedHashMap<buk, Integer>();
        int n3 = task.goal;
        int n4 = hsj.bvJ().getType(task.resource);
        if ("deliver".equals(task.kind)) {
            for (Object v : gxu2.ccW().aoX().values()) {
                buk buk2;
                jyq jyq2 = ((aji)v).xA();
                if (!(jyq2 instanceof buk) || (buk2 = (buk)jyq2).br() != n4 || !gxu2.ccX().ix(buk2.getGUID())) continue;
                n2 = Math.min(n3, Math.max(0, buk2.eo()));
                if (n2 > 0) {
                    linkedHashMap.put(buk2, n2);
                    n3 -= n2;
                }
                if (n3 != 0) continue;
                break;
            }
        }
        int n5 = DfTownProjects.onHand(beo2, task);
        if ("deliver".equals(task.kind) && n3 != 0) {
            throw new IllegalArgumentException("Required materials must be in your backpack");
        }
        int n6 = state.gold(task);
        int n7 = state.renown(task);
        int n8 = state.standing;
        n2 = task.rewardCount + (task.rewardCount > 0 && task.reward.equals("r_Loot Box") && ThreadLocalRandom.current().nextInt(100) < state.extraCasePercent() ? 1 : 0);
        ArrayList<buk> arrayList = new ArrayList<buk>();
        if (n6 > 0) {
            arrayList.add(DfTownProjects.make(beo2, "r_Gold", n6));
        }
        for (n = 0; n < n2; ++n) {
            arrayList.add(DfTownProjects.make(beo2, task.reward, 1));
        }
        state.reserve(task, n5);
        DfTownProjects.save(beo2, state);
        n = 0;
        ArrayList<buk> arrayList2 = new ArrayList<buk>();
        try {
            for (Map.Entry buk3 : linkedHashMap.entrySet()) {
                if (!gxu2.A(((buk)buk3.getKey()).getGUID(), ((Integer)buk3.getValue()).intValue())) {
                    throw new IllegalStateException("Material transfer failed");
                }
                n += ((Integer)buk3.getValue()).intValue();
            }
            for (buk buk2 : arrayList) {
                if (!gxu2.x(buk2) || gxu2.e(buk2.getGUID()) == null) {
                    throw new IllegalStateException("Reward delivery failed");
                }
                arrayList2.add(buk2);
            }
            state.finish(task);
            DfTownProjects.save(beo2, state);
            try {
                DfExperience.credit((beo)beo2, (int)task.xp);
            }
            catch (Exception exception) {
                HostBridge.hostLog((String)("experience: town project award failed " + exception));
            }
            DfTownProjects.event(beo2, "completed", task, n6, n7, n2);
            HostBridge.hostLog((String)("town reward: owner=" + DfTownProjects.id(beo2) + " task=" + task.id + " day=" + state.day + " gold=" + n6));
        }
        catch (Exception exception) {
            int n9;
            boolean bl = true;
            for (buk buk3 : arrayList2) {
                n10 &= gxu2.it(buk3.getGUID());
            }
            if (n > 0) {
                int n10;
                buk buk4 = DfTownProjects.make(beo2, task.resource, n);
                n9 = n10 & (gxu2.x(buk4) && gxu2.e(buk4.getGUID()) != null ? 1 : 0);
            }
            if (n9 != 0) {
                state.statuses.put(task.id, "active");
                state.standing = n8;
                DfTownProjects.save(beo2, state);
            } else {
                HostBridge.hostLog((String)("town reward RECOVERY REQUIRED: owner=" + DfTownProjects.id(beo2) + " task=" + task.id));
            }
            throw exception;
        }
    }

    static void credit(jis jis2, SFGUID sFGUID, int n, SFVector3 sFVector3) {
        if (jis2 == null || sFGUID == null || jis2.bQR() == null) {
            return;
        }
        beo beo2 = jis2.bQR();
        if (!DfSlayerSouls.monster((int)n)) {
            return;
        }
        DfExperience.kill((beo)beo2, (SFGUID)sFGUID, (int)n);
        try {
            boolean bl;
            TownProjects.State state = DfTownProjects.state(beo2);
            boolean bl2 = false;
            for (TownProjects.Task task2 : DfTownProjects.tasks()) {
                if (!"kill".equals(task2.kind) || !"active".equals(state.status(task2))) continue;
                bl2 = true;
            }
            if (!bl2) {
                return;
            }
            DfTownProjects.catalog();
            LinkedHashSet<Long> linkedHashSet = kills.get(DfTownProjects.id(beo2));
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet<Long>();
                kills.put(DfTownProjects.id(beo2), linkedHashSet);
            }
            if (!linkedHashSet.add(sFGUID.getGUID())) {
                return;
            }
            if (linkedHashSet.size() > 128) {
                linkedHashSet.remove(linkedHashSet.iterator().next());
            }
            if (bl = state.killMatching(task -> {
                int n2 = hsj.bvJ().getType(task.resource);
                return n2 > 0 && (n == n2 || hsj.bvJ().isDescendant(n, n2));
            })) {
                DfTownProjects.save(beo2, state);
                DfTownProjects.snapshot(beo2, false);
            }
        }
        catch (Exception exception) {
            HostBridge.hostLog((String)("town kill credit refused: " + exception));
        }
    }

    public static void playerKill(jis jis2, SFGUID sFGUID) {
        if (jis2 == null || jis2.bQR() == null || sFGUID == null) {
            return;
        }
        try {
            beo beo22;
            beo beo3 = jis2.bQR();
            beo beo4 = null;
            for (beo beo22 : DfSkillExt.onlineBodies()) {
                if (beo22.getGUID().getObjectSpaceGUID() != sFGUID.getObjectSpaceGUID() || beo22.getGUID().getNodeID() != sFGUID.getNodeID()) continue;
                beo4 = beo22;
                break;
            }
            if (beo4 == null) {
                return;
            }
            SFGUID sFGUID2 = jis2.nu();
            beo22 = beo4.Kw().nu();
            if (!TownProjects.enemyPlayer((int)DfTownProjects.id(beo3), (int)DfTownProjects.id(beo4), (boolean)DfPartyInfo.sameParty((Object)jis2, (Object)beo4.Kw()), (sFGUID2 != null && !sFGUID2.equals((Object)bvd.cVR) && sFGUID2.equals((Object)beo22) ? 1 : 0) != 0)) {
                return;
            }
            TownProjects.State state = DfTownProjects.state(beo3);
            boolean bl = false;
            for (TownProjects.Task task : DfTownProjects.tasks()) {
                if (!task.kind.equals("pvp") || !state.status(task).equals("active")) continue;
                bl = true;
                break;
            }
            if (!bl) {
                return;
            }
            long l = System.currentTimeMillis();
            Map<Long, Long> map = playerKills.get(DfTownProjects.id(beo3));
            if (map == null) {
                map = new HashMap<Long, Long>();
                playerKills.put(DfTownProjects.id(beo3), map);
            }
            map.values().removeIf(l2 -> l - l2 > 60000L);
            Long l3 = map.put(sFGUID.getGUID(), l);
            if (l3 != null && l - l3 < 2000L) {
                return;
            }
            if (state.playerKill()) {
                DfTownProjects.save(beo3, state);
                DfTownProjects.snapshot(beo3, false);
                HostBridge.hostLog((String)("town PvP: kill credited to " + DfTownProjects.id(beo3)));
            }
        }
        catch (Exception exception) {
            HostBridge.hostLog((String)("town PvP credit refused: " + exception));
        }
    }

    static void tick() {
        try {
            DfTownProjects.tasks();
        }
        catch (Exception exception) {
            if (!configErrorLogged) {
                configErrorLogged = true;
                HostBridge.hostLog((String)("town projects: configuration error: " + exception));
            }
            return;
        }
        long l = System.currentTimeMillis();
        if (l < nextTick) {
            return;
        }
        nextTick = l + 2000L;
        DfTownProjects.maintainBoard(l);
        boardVisits.values().removeIf(visit -> visit.until < l);
        for (beo beo2 : DfSkillExt.onlineBodies()) {
            Long l2;
            if (!states.containsKey(DfTownProjects.id(beo2)) || (l2 = polled.get(DfTownProjects.id(beo2))) != null && l - l2 < 4000L) continue;
            try {
                DfTownProjects.snapshot(beo2, false);
            }
            catch (Exception exception) {
                HostBridge.hostLog((String)("town update: " + exception));
            }
        }
    }

    private DfTownProjects() {
    }
}

