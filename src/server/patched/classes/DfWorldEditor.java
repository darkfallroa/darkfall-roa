// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.HostBridge;
import dfhost.world.SpawnGenerator;
import dfhost.world.WorldEditStore;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class DfWorldEditor {
    private static boolean registered;
    private static WorldEditStore store;
    private static long checked;
    private static long stamp;
    private static final Map<String, dqt> portals;
    private static final Map<String, String> active;
    private static final Map<String, String> errors;
    private static hdl factory;

    public static void register() {
        if (registered || !"roa64".equals(System.getProperty("dfhost.clientProfile"))) {
            return;
        }
        DfChatCommands.register("world", "help | mark NAME | portal NAME FROM TO | spawn NAME SECONDS RESOURCE | list | delete KIND NAME", "admin-only persistent portal and land/flying-monster editing", new String[]{"Type !world commands in Local chat; no client or Unity addon is needed.", "!world mark home   saves your actual position including height (overwrites that mark).", "!world portal gate home cave   creates a one-way gate; create a reverse gate separately.", "!world spawn goblins 60 r_Goblin Fighter   one recurring ground monster at your feet; 60-86400 second respawn.", "!world list   saved marks/portals/spawns. !world delete portal gate / !world delete spawn goblins.", "Portals/spawns are saved immediately. Land and flying monsters use validated navigation; aquatic placement still requires underwater navigation."}, 2, new DfChatCommands.Handler(){

            @Override
            public void run(DfChatCommands.Ctx ctx) throws Exception {
                DfWorldEditor.command(ctx);
            }
        });
        if (System.getProperty("dfhost.worldClock.file") != null) {
            DfWorldClockSync.register();
        }
        registered = true;
    }

    static WorldEditStore store() throws Exception {
        if (store == null) {
            String string = System.getProperty("dfhost.worldEdit.file");
            if (string == null) {
                throw new IllegalStateException("World edit state path is not configured");
            }
            store = new WorldEditStore(new File(string));
            store.load();
        }
        return store;
    }

    static SFVector3 vector(String string) {
        float[] fArray = WorldEditStore.coordinates(string);
        return new SFVector3(fArray[0], fArray[1], fArray[2]);
    }

    static String position(beo beo2) {
        SFVector3 sFVector3 = beo2.bu().getPosition();
        return WorldEditStore.position(sFVector3.x, sFVector3.y, sFVector3.z);
    }

    /*
     * WARNING - void declaration
     */
    static void command(DfChatCommands.Ctx ctx) throws Exception {
        boolean bl;
        if (ctx.level < 15) {
            throw new SecurityException("GM access required");
        }
        WorldEditStore worldEditStore = DfWorldEditor.store();
        String[] stringArray = ctx.args;
        boolean bl2 = bl = stringArray.length > 0 && stringArray[0].equals("ui");
        if (bl) {
            ctx.args = stringArray = Arrays.copyOfRange(stringArray, 1, stringArray.length);
            if (stringArray.length == 0) {
                DfWorldEditor.snapshot(ctx, worldEditStore);
                return;
            }
        }
        if (stringArray.length == 0 || stringArray[0].equalsIgnoreCase("help")) {
            void var6_10;
            String[] stringArray2 = DfChatCommands.COMMANDS.get((Object)"world").details;
            int n = stringArray2.length;
            boolean bl3 = false;
            while (var6_10 < n) {
                String string = stringArray2[var6_10];
                ctx.say(string);
                ++var6_10;
            }
            return;
        }
        String string = stringArray[0].toLowerCase(Locale.ROOT);
        if (string.equals("status")) {
            DfWorldEditor.spawnStatus(ctx, worldEditStore);
            return;
        }
        if (string.equals("list")) {
            for (String string5 : new String[]{"mark", "portal", "spawn"}) {
                ctx.say(string5 + ": " + worldEditStore.ids(string5));
            }
            for (Map.Entry string3 : errors.entrySet()) {
                ctx.error((String)string3.getKey() + ": " + (String)string3.getValue());
            }
            return;
        }
        beo beo2 = DfChatCommands.body(ctx.pso);
        if (beo2 == null || beo2.bu() == null) {
            throw new IllegalArgumentException("Enter the world first");
        }
        if (string.equals("mark") && stringArray.length == 2) {
            worldEditStore.put("mark", stringArray[1], DfWorldEditor.position(beo2));
            ctx.say("Saved mark " + stringArray[1] + " at " + DfWorldEditor.position(beo2));
        } else if ((string.equals("portal") || string.equals("portalpair")) && stringArray.length == 4 || (string.equals("portalnamed") || string.equals("portalpairnamed")) && stringArray.length == 5) {
            String string7 = WorldEditStore.id(stringArray[1]);
            String string8 = worldEditStore.data.getProperty("mark." + WorldEditStore.id(stringArray[2]));
            String spawnGenerator = worldEditStore.data.getProperty("mark." + WorldEditStore.id(stringArray[3]));
            String n = stringArray.length == 5 ? WorldEditStore.decodeLabel(stringArray[4]) : string7;
            SFVector3 sFVector3 = DfWorldEditor.vector(string8);
            SFVector3 string9 = DfWorldEditor.vector(spawnGenerator);
            double spawnGenerator2 = sFVector3.x - string9.x;
            double string12 = sFVector3.y - string9.y;
            double d = sFVector3.z - string9.z;
            if (spawnGenerator2 * spawnGenerator2 + string12 * string12 + d * d < 4.0) {
                throw new IllegalArgumentException("Portal endpoints must be at least two metres apart");
            }
            if (string.startsWith("portalpair")) {
                worldEditStore.putPortalPair(string7, string8 + "|" + spawnGenerator + "|" + n, spawnGenerator + "|" + string8 + "|" + n);
            } else {
                worldEditStore.put("portal", string7, string8 + "|" + spawnGenerator + "|" + n);
            }
            ctx.say("Saved portal " + n + ". Applying on the game thread.");
        } else if (string.equals("enabled") && stringArray.length == 3) {
            String n = WorldEditStore.id(stringArray[1]);
            String bl3 = worldEditStore.data.getProperty("spawn." + n);
            if (bl3 == null) {
                throw new IllegalArgumentException("Choose a saved monster generator");
            }
            if (!stringArray[2].equals("true") && !stringArray[2].equals("false")) {
                throw new IllegalArgumentException("Invalid generator state");
            }
            SpawnGenerator string10 = new SpawnGenerator(bl3).enabled(Boolean.parseBoolean(stringArray[2]));
            int n2 = string10.enabled ? string10.count : 0;
            for (String spawnGenerator : worldEditStore.ids("spawn")) {
                if (spawnGenerator.equals(n)) continue;
                SpawnGenerator n3 = new SpawnGenerator(worldEditStore.data.getProperty("spawn." + spawnGenerator));
                if (!n3.enabled) continue;
                n2 += n3.count;
            }
            if (n2 > 256) {
                throw new IllegalArgumentException("Custom population limit is 256 monsters");
            }
            worldEditStore.put("spawn", n, string10.encode());
            ctx.say((string10.enabled ? "Resumed " : "Paused ") + n + " at its saved position.");
        } else if (string.equals("spawn") && stringArray.length >= 4 || string.equals("generator") && stringArray.length >= 7) {
            int n = Integer.parseInt(stringArray[2]);
            if (n < 60 || n > 86400) {
                throw new IllegalArgumentException("Respawn must be 60-86400 seconds");
            }
            boolean bl4 = string.equals("generator");
            String string2 = ctx.rest(bl4 ? 6 : 3);
            int n2 = hsj.bvJ().getType(string2);
            if (!DfWorldSpawns.monsterType(n2)) {
                throw new IllegalArgumentException("Use a hostile land or flying monster, not a pet; aquatic placement requires underwater navigation");
            }
            string2 = hsj.bvJ().getName(n2);
            String string3 = DfWorldEditor.position(beo2) + "|" + n + "|" + string2;
            if (bl4) {
                string3 = string3 + "|" + stringArray[3] + "|" + stringArray[4] + "|" + stringArray[5];
            }
            SpawnGenerator spawnGenerator = new SpawnGenerator(string3);
            int n3 = spawnGenerator.enabled ? spawnGenerator.count : 0;
            for (String string4 : worldEditStore.ids("spawn")) {
                if (string4.equals(WorldEditStore.id(stringArray[1]))) continue;
                SpawnGenerator spawnGenerator2 = new SpawnGenerator(worldEditStore.data.getProperty("spawn." + string4));
                if (!spawnGenerator2.enabled) continue;
                n3 += spawnGenerator2.count;
            }
            if (n3 > 256) {
                throw new IllegalArgumentException("Custom population limit is 256 monsters");
            }
            worldEditStore.put("spawn", stringArray[1], spawnGenerator.encode());
            ctx.say("Saved spawn " + stringArray[1] + ". Preparing its navigation; activation status appears in the editor.");
        } else if (string.equals("delete") && stringArray.length == 3 && (stringArray[1].equals("portal") || stringArray[1].equals("spawn") || stringArray[1].equals("mark"))) {
            worldEditStore.remove(stringArray[1], stringArray[2]);
            ctx.say("Removed " + stringArray[1] + " " + stringArray[2]);
        } else {
            throw new IllegalArgumentException("Use !world help for syntax");
        }
        DfChatCommands.audit("world edit by " + ctx.pso.kQ() + ": " + ctx.line);
        stamp = -1L;
        if (bl) {
            DfWorldEditor.snapshot(ctx, worldEditStore);
        }
    }

    static void snapshot(DfChatCommands.Ctx ctx, WorldEditStore worldEditStore) {
        ctx.say("[world-ui] begin");
        for (String string : new String[]{"mark", "portal", "spawn"}) {
            for (String object : worldEditStore.ids(string)) {
                ctx.say("[world-ui] " + string + "|" + object + "|" + worldEditStore.data.getProperty(string + "." + object));
            }
        }
        File file = new File(System.getProperty("dfhost.dataRoot"), "xml-files/server/resource");
        File[] fileArray = file.listFiles();
        if (fileArray != null) {
            for (File file2 : fileArray) {
                int n;
                String string = file2.getName();
                if (!string.endsWith(".xml") || !DfWorldSpawns.monsterType(n = hsj.bvJ().getType(string.substring(0, string.length() - 4)))) continue;
                ctx.say("[world-ui] monster|" + n + "|" + hsj.bvJ().getName(n));
            }
        }
        ctx.say("[world-ui] end");
        DfWorldEditor.spawnStatus(ctx, worldEditStore);
    }

    static void spawnStatus(DfChatCommands.Ctx ctx, WorldEditStore worldEditStore) {
        Properties properties;
        block9: {
            properties = new Properties();
            File file = new File(worldEditStore.file.getParentFile(), "world_edit_status.properties");
            try {
                if (!file.isFile() || file.length() >= 131072L) break block9;
                try (FileInputStream fileInputStream = new FileInputStream(file);){
                    properties.load(fileInputStream);
                }
            }
            catch (Exception exception) {
                HostBridge.hostLog("world-edit: status unavailable: " + exception);
            }
        }
        if (!Long.toString(worldEditStore.file.lastModified()).equals(properties.getProperty("source.modified"))) {
            properties.clear();
        }
        for (String string : worldEditStore.ids("spawn")) {
            ctx.say("[world-ui] spawnstatus|" + string + "|" + properties.getProperty(string, "Pending AI validation"));
        }
        ctx.say("[world-ui] statusdone");
    }

    public static void tick() throws Exception {
        String string;
        DfRoa64Wallet.tick();
        if (!"roa64".equals(System.getProperty("dfhost.clientProfile")) || System.getProperty("dfhost.worldEdit.file") == null) {
            return;
        }
        if (System.getProperty("dfhost.worldClock.file") != null) {
            DfWorldClockSync.tick();
        }
        DfContentValidation.tick();
        DfPortalGem.tick();
        DfPortableWorkbench.tick();
        DfWorldPortalTravel.tick();
        long l = System.currentTimeMillis();
        if (l < checked) {
            return;
        }
        checked = l + 2000L;
        WorldEditStore worldEditStore = DfWorldEditor.store();
        long l2 = worldEditStore.file.lastModified();
        if (l2 == stamp) {
            if (jej.gcl != null) {
                DfWorldItems.tick(worldEditStore, l);
            }
            return;
        }
        worldEditStore.load();
        if (jej.gcl == null || jej.gcl.bx(bvd.cWR.getOSGUID()) == null) {
            return;
        }
        Set<String> set = worldEditStore.ids("portal");
        boolean bl = false;
        for (String string2 : new HashSet<String>(portals.keySet())) {
            string = worldEditStore.data.getProperty("portal." + string2);
            if (set.contains(string2) && string.equals(active.get(string2))) continue;
            portals.remove(string2).selfDestruct();
            active.remove(string2);
            bl = true;
        }
        for (String string2 : set) {
            if (portals.containsKey(string2)) continue;
            try {
                string = worldEditStore.data.getProperty("portal." + string2);
                dqt dqt2 = DfWorldEditor.createPortal(string2, string);
                portals.put(string2, dqt2);
                active.put(string2, string);
                bl = true;
                errors.remove(string2);
                HostBridge.hostLog("world-edit: portal active " + string2 + " " + string);
            }
            catch (Exception exception) {
                errors.put(string2, exception.toString());
                HostBridge.hostLog("world-edit: portal refused " + string2 + ": " + exception);
            }
        }
        if (bl) {
            DfWorldEditor.refreshTravel();
        }
        DfWorldItems.tick(worldEditStore, l);
        stamp = l2;
    }

    static void refreshTravel() {
        DfWorldPortalTravel.refresh(portals);
    }

    static dqt createPortal(String string, String string2) throws Exception {
        gcu gcu2;
        String[] stringArray = string2.split("\\|", -1);
        if (stringArray.length != 2 && stringArray.length != 3) {
            throw new IllegalArgumentException("Invalid portal endpoints");
        }
        SFVector3 sFVector3 = DfWorldEditor.vector(stringArray[0]);
        SFVector3 sFVector32 = DfWorldEditor.vector(stringArray[1]);
        String string3 = WorldEditStore.label(stringArray.length == 3 ? stringArray[2] : string);
        if (factory == null) {
            factory = new hdl(true);
        }
        if (!((gcu2 = factory.E(hsj.bvJ().getType("r_Portal Vortex"), true)) instanceof dqt) || gcu2.baX() == null) {
            throw new IllegalStateException("Portal factory/template unavailable");
        }
        dqt dqt2 = (dqt)gcu2;
        SFGUID sFGUID = bvd.cWR.getOSGUID();
        fro fro2 = jej.gcl.bt(sFGUID);
        SFGUID sFGUID2 = fro2.DT();
        fro2.ho(sFGUID2);
        dqt2.setGUID(sFGUID2);
        SFGUID sFGUID3 = fro2.DT();
        fro2.ho(sFGUID3);
        dqt2.baX().setGUID(sFGUID3);
        dqt2.baX().setFileName("prop/all/portals/local_portal_effect.xml");
        dqt2.baX().setPosition(sFVector3);
        dqt2.baX().setRotation(new jei());
        bdf bdf2 = dqt2.bbb();
        if (bdf2 == null) {
            throw new IllegalStateException("Portal mesh unavailable");
        }
        bdf2.setPosition(sFVector3);
        bdf2.setRotation(new jei());
        dqt2.b(bdf2);
        dqt2.oU(string3);
        eme eme2 = dqt2.aup().lE(1328);
        if (eme2 == null) {
            throw new IllegalStateException("Portal display-name attribute unavailable");
        }
        eme2.ib(string3);
        dqt2.fz(false);
        dqt2.oz(-1);
        ArrayList<SFVector3> arrayList = new ArrayList<SFVector3>();
        arrayList.add(sFVector32);
        dqt2.Y(arrayList);
        jej.gcl.bx(sFGUID).a((kof)dqt2);
        if (jej.gcl.br(sFGUID2) != dqt2) {
            throw new IllegalStateException("Portal was not registered");
        }
        return dqt2;
    }

    static {
        stamp = -1L;
        portals = new HashMap<String, dqt>();
        active = new HashMap<String, String>();
        errors = new HashMap<String, String>();
    }
}

