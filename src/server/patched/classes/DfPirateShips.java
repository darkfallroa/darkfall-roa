// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.HostBridge;
import dfhost.cluster.Router;
import dfhost.services.DeployProbe;
import dfhost.services.FallProbe;
import dfhost.services.PirateDecks;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Random;
import java.util.TreeMap;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class DfPirateShips {
    static final boolean MASTER = !"false".equalsIgnoreCase(System.getProperty("dfhost.pirates", "true"));
    static final String FILE = System.getProperty("dfhost.pirates.file", "../pirate_ships.properties");
    static final float SEA = 214.84f;
    static final Random rnd = new Random();
    static Cfg cfg = new Cfg();
    static long cfgStamp = -1L;
    static long nextCfg = 0L;
    static String cfgNote = "defaults (no file)";
    static final int SEARCH = 0;
    static final int WAIT_HULL = 1;
    static final int SAILING = 2;
    static final int DISABLED = 3;
    static final int FIGHT = 4;
    static final int LOOTED = 5;
    static final String[] STATE = new String[]{"search", "launching", "sailing", "disabled", "fight", "looted"};
    static final List<Pirate> pirates = new ArrayList<Pirate>();
    static int nextId = 1;
    static double nextSpawnAt = -1.0;
    static double lastTick = -1.0;
    static boolean registered = false;
    static boolean swept = false;
    static int spawned;
    static int killedCaptains;
    static int removed;
    static int refusedSpots;
    static int cvqs;
    static int totalShots;
    static int frames;
    static final Map<kls, Pirate> captainSessions;
    static boolean broken;
    static final Map<Object, Pirate> hullsOfPirates;
    static int droppedEffects;
    static final LinkedList<Runnable> jobs;
    static Thread worker;
    static boolean diagSessions;
    static final Map<String, Integer> hist;

    private DfPirateShips() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static void readConfig(boolean bl) {
        long l;
        long l2 = System.currentTimeMillis();
        if (!bl && l2 < nextCfg) {
            return;
        }
        nextCfg = l2 + 10000L;
        File file = new File(FILE);
        long l3 = l = file.isFile() ? file.lastModified() : 0L;
        if (!bl && l == cfgStamp) {
            return;
        }
        cfgStamp = l;
        Cfg cfg2 = new Cfg();
        if (l != 0L) {
            Properties properties = new Properties();
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    properties.load(fileInputStream);
                }
                finally {
                    fileInputStream.close();
                }
                cfg2.enabled = DfPirateShips.bool(properties, "enabled", cfg2.enabled);
                cfg2.maxShips = Math.max(0, Math.min(20, (int)DfPirateShips.num(properties, "maxShips", cfg2.maxShips)));
                cfg2.ships = DfPirateShips.list(properties, "ships", cfg2.ships);
                cfg2.shipName = properties.getProperty("shipName", cfg2.shipName).trim();
                String[] stringArray = DfPirateShips.list(properties, "area", null);
                if (stringArray != null && stringArray.length == 4) {
                    for (int i = 0; i < 4; ++i) {
                        cfg2.area[i] = Float.parseFloat(stringArray[i]);
                    }
                }
                cfg2.minDepth = DfPirateShips.num(properties, "minDepth", cfg2.minDepth);
                cfg2.shoreClearance = DfPirateShips.num(properties, "shoreClearance", cfg2.shoreClearance);
                cfg2.speed = DfPirateShips.num(properties, "speed", cfg2.speed);
                cfg2.turnRateDeg = DfPirateShips.num(properties, "turnRateDeg", cfg2.turnRateDeg);
                cfg2.legMin = DfPirateShips.num(properties, "legMin", cfg2.legMin);
                cfg2.legMax = DfPirateShips.num(properties, "legMax", cfg2.legMax);
                cfg2.aggroRadius = DfPirateShips.num(properties, "aggroRadius", cfg2.aggroRadius);
                cfg2.broadsideDistance = DfPirateShips.num(properties, "broadsideDistance", cfg2.broadsideDistance);
                cfg2.cannons = DfPirateShips.bool(properties, "cannons", cfg2.cannons);
                cfg2.cannonRange = DfPirateShips.num(properties, "cannonRange", cfg2.cannonRange);
                cfg2.cannonReload = Math.max(3.0f, DfPirateShips.num(properties, "cannonReload", cfg2.cannonReload));
                cfg2.cannonArcDeg = DfPirateShips.num(properties, "cannonArcDeg", cfg2.cannonArcDeg);
                cfg2.cannonSpreadDeg = DfPirateShips.num(properties, "cannonSpreadDeg", cfg2.cannonSpreadDeg);
                cfg2.cannonMuzzleSpeed = DfPirateShips.num(properties, "cannonMuzzleSpeed", cfg2.cannonMuzzleSpeed);
                cfg2.cannonSalvoGap = Math.max(0.0f, DfPirateShips.num(properties, "cannonSalvoGap", cfg2.cannonSalvoGap));
                cfg2.disabledAtHull = DfPirateShips.num(properties, "disabledAtHull", cfg2.disabledAtHull);
                cfg2.stopDeceleration = Math.max(0.05f, DfPirateShips.num(properties, "stopDeceleration", cfg2.stopDeceleration));
                cfg2.crewSpawnDelay = DfPirateShips.num(properties, "crewSpawnDelay", cfg2.crewSpawnDelay);
                cfg2.boardTimeoutMinutes = DfPirateShips.num(properties, "boardTimeoutMinutes", cfg2.boardTimeoutMinutes);
                cfg2.cannonDamageMultiplier = Math.max(0.0f, DfPirateShips.num(properties, "cannonDamageMultiplier", cfg2.cannonDamageMultiplier));
                cfg2.wreckModule = properties.getProperty("wreck.module", cfg2.wreckModule).trim();
                for (String string : properties.stringPropertyNames()) {
                    String[] stringArray2 = properties.getProperty(string).trim().split("-");
                    try {
                        int n;
                        int n2 = Integer.parseInt(stringArray2[0].trim());
                        int n3 = n = stringArray2.length > 1 ? Integer.parseInt(stringArray2[1].trim()) : n2;
                        if (string.startsWith("crew.")) {
                            cfg2.crewBy.put(string.substring(5).toLowerCase(Locale.ROOT), new int[]{n2, Math.max(n2, n)});
                        }
                        if (!string.startsWith("wreck.") || string.equals("wreck.module")) continue;
                        cfg2.wreckBy.put(string.substring(6).toLowerCase(Locale.ROOT), new int[]{n2, Math.max(n2, n)});
                    }
                    catch (NumberFormatException numberFormatException) {}
                }
                cfg2.crew = DfPirateShips.list(properties, "crew", cfg2.crew);
                cfg2.crewSize = Math.max(0, Math.min(16, (int)DfPirateShips.num(properties, "crewSize", cfg2.crewSize)));
                cfg2.captain = properties.getProperty("captain", cfg2.captain).trim();
                cfg2.captainHealthMultiplier = DfPirateShips.num(properties, "captainHealthMultiplier", cfg2.captainHealthMultiplier);
                cfg2.captainName = properties.getProperty("captainName", cfg2.captainName).trim();
                cfg2.lootGold = (int)DfPirateShips.num(properties, "loot.gold", cfg2.lootGold);
                cfg2.goldResource = properties.getProperty("loot.goldResource", cfg2.goldResource).trim();
                cfg2.treasureMaps = DfPirateShips.list(properties, "loot.treasureMaps", cfg2.treasureMaps);
                cfg2.deedChance = DfPirateShips.num(properties, "loot.deedChance", cfg2.deedChance);
                cfg2.deeds = DfPirateShips.list(properties, "loot.deeds", cfg2.deeds);
                cfg2.furnitureRolls = (int)DfPirateShips.num(properties, "loot.furnitureRolls", cfg2.furnitureRolls);
                cfg2.furnitureChance = DfPirateShips.num(properties, "loot.furnitureChance", cfg2.furnitureChance);
                cfg2.furniture = DfPirateShips.list(properties, "loot.furniture", cfg2.furniture);
                cfg2.respawnMinutes = DfPirateShips.num(properties, "respawnMinutes", cfg2.respawnMinutes);
                cfg2.cleanupMinutes = DfPirateShips.num(properties, "cleanupMinutes", cfg2.cleanupMinutes);
                cfg2.firstSpawnSeconds = DfPirateShips.num(properties, "firstSpawnSeconds", cfg2.firstSpawnSeconds);
                cfg2.frameHz = Math.max(2.0f, DfPirateShips.num(properties, "frameHz", cfg2.frameHz));
                cfgNote = file.getPath();
            }
            catch (Throwable throwable) {
                cfgNote = file.getPath() + " UNREADABLE (" + throwable + "), defaults";
            }
        } else {
            cfgNote = file.getPath() + " missing, defaults (enabled=false)";
        }
        boolean bl2 = DfPirateShips.cfg.enabled;
        cfg = cfg2;
        DfPirateShips.log("config " + cfgNote + ": enabled=" + cfg2.enabled + " maxShips=" + cfg2.maxShips + " ships=" + DfPirateShips.join(cfg2.ships) + " crew=" + cfg2.crewSize + " captain=" + cfg2.captain + " x" + cfg2.captainHealthMultiplier + " speed=" + cfg2.speed + " aggro=" + cfg2.aggroRadius + " cannons=" + cfg2.cannons + " range=" + cfg2.cannonRange + " reload=" + cfg2.cannonReload + " gap=" + cfg2.cannonSalvoGap + " damage x" + cfg2.cannonDamageMultiplier + " disabled<=" + cfg2.disabledAtHull + " boardTimeout=" + cfg2.boardTimeoutMinutes + "min");
        if (bl2 && !cfg2.enabled) {
            DfPirateShips.clearAll("feature switched off");
        }
    }

    static boolean bool(Properties properties, String string, boolean bl) {
        String string2 = properties.getProperty(string);
        return string2 == null ? bl : "true".equalsIgnoreCase(string2.trim()) || "on".equalsIgnoreCase(string2.trim());
    }

    static float num(Properties properties, String string, float f) {
        String string2 = properties.getProperty(string);
        try {
            return string2 == null ? f : Float.parseFloat(string2.trim());
        }
        catch (NumberFormatException numberFormatException) {
            return f;
        }
    }

    static String[] list(Properties properties, String string, String[] stringArray) {
        String string2 = properties.getProperty(string);
        if (string2 == null || string2.trim().length() == 0) {
            return stringArray;
        }
        String[] stringArray2 = string2.split(",");
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string3 : stringArray2) {
            if (string3.trim().length() <= 0) continue;
            arrayList.add(string3.trim());
        }
        return arrayList.toArray(new String[arrayList.size()]);
    }

    public static synchronized void register() {
        if (registered) {
            return;
        }
        registered = true;
        DfChatCommands.register("pirates", "[status | spawn [here] | disable | hull <percent> | killcrew | killcaptain | board | timeout | sink | clear | reload]", "pirate ships: status and GM test controls", new String[]{"Pirate warships roam the open sea with a crew of monsters and a captain at the helm (pirate_ships.properties).", "!pirates = status; spawn = one more ship on open water near you (here = at your position); clear = remove all;", "disable / hull <percent> / killcrew / killcaptain / board / timeout / sink = test shortcuts on the nearest pirate ship; reload = re-read the file."}, 2, new DfChatCommands.Handler(){

            @Override
            public void run(DfChatCommands.Ctx ctx) throws Exception {
                DfPirateShips.command(ctx);
            }
        });
        DfPirateShips.readConfig(true);
    }

    static double now() {
        dog dog2 = DfPirateShips.mgr();
        try {
            return dog2 == null ? (double)System.currentTimeMillis() / 1000.0 : dog2.getMessageDelegator().yx().TotalTime;
        }
        catch (Throwable throwable) {
            return (double)System.currentTimeMillis() / 1000.0;
        }
    }

    public static void tick() {
        if (!MASTER || broken) {
            return;
        }
        try {
            int n;
            DfPirateShips.readConfig(false);
            dog dog2 = DfPirateShips.mgr();
            if (dog2 == null) {
                return;
            }
            double d = DfPirateShips.now();
            float f = lastTick < 0.0 ? 0.0f : (float)Math.max(0.0, Math.min(0.25, d - lastTick));
            lastTick = d;
            if (!swept && d > 20.0) {
                swept = true;
                DfPirateShips.sweepOrphans(dog2, "start");
            }
            if (!DfPirateShips.cfg.enabled) {
                return;
            }
            if (nextSpawnAt < 0.0) {
                nextSpawnAt = d + (double)DfPirateShips.cfg.firstSpawnSeconds;
            }
            if ((n = pirates.size()) < DfPirateShips.cfg.maxShips && d >= nextSpawnAt && !DfPirateShips.searching()) {
                Pirate pirate = new Pirate(nextId++);
                pirate.res = DfPirateShips.cfg.ships[rnd.nextInt(DfPirateShips.cfg.ships.length)];
                pirate.t0 = d;
                pirate.stateT = d;
                pirates.add(pirate);
                DfPirateShips.findSpawn(pirate, null);
                nextSpawnAt = d + 20.0;
            }
            for (Pirate pirate : new ArrayList<Pirate>(pirates)) {
                try {
                    DfPirateShips.step(dog2, pirate, d, f);
                }
                catch (Throwable throwable) {
                    DfPirateShips.log("ship " + pirate.id + " step failed: " + throwable);
                    throwable.printStackTrace();
                }
            }
        }
        catch (Throwable throwable) {
            broken = true;
            DfPirateShips.log("STOPPED after " + throwable);
            throwable.printStackTrace();
        }
    }

    static boolean searching() {
        for (Pirate pirate : pirates) {
            if (pirate.state != 0) continue;
            return true;
        }
        return false;
    }

    static void setState(Pirate pirate, int n, double d, String string) {
        DfPirateShips.log("ship " + pirate.id + " (" + pirate.res + ") " + STATE[pirate.state] + " -> " + STATE[n] + ": " + string + " at " + DfPirateShips.f(pirate.x) + "," + DfPirateShips.f(pirate.z));
        pirate.state = n;
        pirate.stateT = d;
    }

    static void step(dog dog2, Pirate pirate, double d, float f) {
        switch (pirate.state) {
            case 0: {
                if (Float.isNaN(pirate.wx)) {
                    return;
                }
                if (pirate.wx == Float.NEGATIVE_INFINITY) {
                    pirates.remove(pirate);
                    DfPirateShips.log("ship " + pirate.id + ": no open sea found, retry later");
                    nextSpawnAt = d + 60.0;
                    return;
                }
                pirate.x = pirate.wx;
                pirate.z = pirate.wz;
                pirate.yaw = (float)((double)rnd.nextFloat() * Math.PI * 2.0);
                pirate.wx = Float.NaN;
                DfPirateShips.launch(dog2, pirate);
                DfPirateShips.setState(pirate, 1, d, "fja sent");
                return;
            }
            case 1: {
                if (pirate.hull == null) {
                    pirate.hull = DfPirateShips.findHull(dog2, pirate);
                }
                if (pirate.hull != null && pirate.hull.bu() != null && pirate.hull.bu().isReadyToRun()) {
                    hullsOfPirates.put((Object)pirate.hull, pirate);
                    DfPirateShips.setState(pirate, 2, d, "hull " + pirate.hull.getGUID() + ", no crew aboard while she sails");
                    return;
                }
                if (d - pirate.stateT > 60.0) {
                    pirates.remove(pirate);
                    DfPirateShips.log("ship " + pirate.id + ": hull never appeared, dropped");
                    nextSpawnAt = d + 60.0;
                }
                return;
            }
        }
        if (pirate.hull == null || !DfPirateShips.alive(dog2, pirate.hull)) {
            DfPirateShips.log("ship " + pirate.id + ": hull gone in state " + STATE[pirate.state] + " (last hull " + (int)(pirate.lastHp * 100.0f) + "%" + (pirate.scuttled ? ", scuttled" : "") + ")");
            if (!pirate.scuttled && !pirate.captainDead && pirate.lastHp <= 0.02f) {
                DfPirateShips.wreck(dog2, pirate);
            }
            DfPirateShips.finish(pirate, d, false);
            return;
        }
        DfPirateShips.keepFresh(pirate.hull, d);
        float f2 = DfPirateShips.hullFraction(pirate.hull);
        if (f2 >= 0.0f) {
            pirate.lastHp = f2;
        }
        if (pirate.state == 2 && !pirate.cannonsTuned) {
            DfPirateShips.tuneCannons(pirate);
        }
        if (pirate.state == 2 && f2 >= 0.0f && f2 <= DfPirateShips.cfg.disabledAtHull) {
            DfPirateShips.disable(pirate, d, f2);
        }
        if (pirate.state >= 3 && pirate.state <= 4) {
            if (pirate.crewRequested == 0 && d - pirate.stateT >= (double)DfPirateShips.cfg.crewSpawnDelay) {
                DfPirateShips.requestCrew(dog2, pirate);
            }
            if (d >= pirate.nextCensus) {
                pirate.nextCensus = d + 1.0;
                DfPirateShips.census(pirate, d);
            }
            if (!pirate.boardedEver && DfPirateShips.boarded(pirate)) {
                pirate.boardedEver = true;
                DfPirateShips.log("ship " + pirate.id + ": boarded - the sinking clock stops");
            }
            if (!pirate.boardedEver && pirate.state == 3 && d - pirate.stateT > (double)DfPirateShips.cfg.boardTimeoutMinutes * 60.0) {
                DfPirateShips.scuttle(pirate, d, "nobody boarded within " + (int)DfPirateShips.cfg.boardTimeoutMinutes + " min");
            }
            if (pirate.state == 3) {
                DfPirateShips.keepCaptainAlive(pirate);
            }
        }
        DfPirateShips.sail(dog2, pirate, d, f);
        if (pirate.state == 2 && DfPirateShips.cfg.cannons) {
            DfPirateShips.cannons(dog2, pirate, d);
        }
        if (d >= pirate.nextFrame) {
            pirate.nextFrame = d + 1.0 / (double)DfPirateShips.cfg.frameHz;
            DfPirateShips.frame(pirate);
        }
        if (pirate.state == 5 && d - pirate.stateT > (double)DfPirateShips.cfg.cleanupMinutes * 60.0) {
            DfPirateShips.finish(pirate, d, true);
        }
    }

    static void disable(Pirate pirate, double d, float f) {
        if (pirate.disabled) {
            return;
        }
        pirate.disabled = true;
        DfPirateShips.setState(pirate, 3, d, "hull at " + (int)(f * 100.0f) + "% (<= " + (int)(DfPirateShips.cfg.disabledAtHull * 100.0f) + "%): coming to a stop, cannons broken, crew + captain spawn in " + DfPirateShips.cfg.crewSpawnDelay + " s");
        DfPirateShips.breakCannons(pirate);
        DfPirateShips.tell(pirate, 400.0f, "The pirate warship is crippled! Her guns are wrecked and she drifts to a stop - her crew swarms the decks.");
    }

    static void scuttle(Pirate pirate, double d, String string) {
        if (pirate.scuttled) {
            return;
        }
        pirate.scuttled = true;
        DfPirateShips.log("ship " + pirate.id + " SINKS: " + string + " (no loot)");
        DfPirateShips.tell(pirate, 400.0f, "The pirate warship takes on water and sinks - her treasure is lost.");
        DfPirateShips.sendGone(pirate);
        try {
            pirate.hull.aup().jt(352).cL(-1.0f);
        }
        catch (Throwable throwable) {
            DfPirateShips.log("scuttle failed: " + throwable);
        }
        pirate.stateT = d;
        pirate.state = 5;
        pirate.captainDead = true;
    }

    static void wreck(dog dog2, Pirate pirate) {
        try {
            int[] nArray = cfg.wreckOf(pirate.res);
            int n = nArray[0] + rnd.nextInt(nArray[1] - nArray[0] + 1);
            int n2 = hsj.bvJ().getType(DfPirateShips.cfg.wreckModule);
            Method method = dog.class.getDeclaredMethod("a", exv.class);
            method.setAccessible(true);
            duc duc2 = (duc)((Object)method.invoke(null, dog2.getMessageDelegator()));
            duc2.oP(pirate.resType);
            duc2.bu().setPosition(new SFVector3(pirate.x, 214.84f, pirate.z));
            duc2.bu().setRotation(new jei(0.0f, (float)Math.sin(pirate.yaw / 2.0f), 0.0f, (float)Math.cos(pirate.yaw / 2.0f)));
            ft ft2 = new ft();
            ft2.ResourceType = n2;
            ft2.jW = n;
            ft2.jX = false;
            duc2.b(new ft[]{ft2});
            dog2.getMessageDelegator().a((kof)duc2);
            DfPirateShips.log("ship " + pirate.id + " DESTROYED: wreck at " + DfPirateShips.f(pirate.x) + "," + DfPirateShips.f(pirate.z) + " with " + n + " x " + DfPirateShips.cfg.wreckModule);
            DfPirateShips.tell(pirate, 500.0f, "The pirate warship is destroyed! Her wreck floats where she went down.");
        }
        catch (Throwable throwable) {
            DfPirateShips.log("wreck failed: " + throwable);
        }
    }

    static void keepCaptainAlive(Pirate pirate) {
        if (pirate.captain == null) {
            return;
        }
        try {
            efr efr2 = pirate.captain.aup().jt(352);
            if (efr2 instanceof cbw) {
                float f = ((cbw)efr2).abn();
                if (efr2.OX() < f) {
                    efr2.cL(f);
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    static void tuneCannons(Pirate pirate) {
        List<Object> list = DfPirateShips.cannonsOf(pirate.hull);
        if (list.isEmpty()) {
            return;
        }
        int n = 0;
        for (Object object : list) {
            try {
                Field field = guh.class.getDeclaredField("hGq");
                field.setAccessible(true);
                Object object2 = field.get(object);
                if (object2 == null) {
                    return;
                }
                cvt cvt2 = new cvt();
                for (Class clazz = cvt.class; clazz != null && clazz != Object.class; clazz = clazz.getSuperclass()) {
                    for (Field field2 : clazz.getDeclaredFields()) {
                        if (Modifier.isStatic(field2.getModifiers())) continue;
                        field2.setAccessible(true);
                        field2.set(cvt2, field2.get(object2));
                    }
                }
                cvt2.ed(((cvt)object2).akh() * DfPirateShips.cfg.cannonDamageMultiplier);
                field.set(object, cvt2);
                ++n;
            }
            catch (Throwable throwable) {
                DfPirateShips.log("cannon tuning failed: " + throwable);
                return;
            }
        }
        pirate.cannonsTuned = true;
        DfPirateShips.log("ship " + pirate.id + ": " + n + " cannons, damage x" + DfPirateShips.cfg.cannonDamageMultiplier);
    }

    public static boolean filterHullEffects(Object object, Object object2) {
        try {
            if (!(object2 instanceof knr) || hullsOfPirates.get(object) == null) {
                return false;
            }
            knr knr2 = (knr)object2;
            if (knr2.kCX == null) {
                return false;
            }
            ArrayList<igd> arrayList = new ArrayList<igd>();
            for (igd igd2 : knr2.kCX) {
                if (igd2 == null || !DfPirateShips.isCannon(igd2.bDD())) continue;
                arrayList.add(igd2);
            }
            if (arrayList.size() == knr2.kCX.length) {
                return false;
            }
            droppedEffects += knr2.kCX.length - arrayList.size();
            if (arrayList.isEmpty()) {
                return true;
            }
            knr2.kCX = arrayList.toArray(new igd[arrayList.size()]);
            return false;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    static boolean isCannon(int n) {
        try {
            return n > 0 && (hsj.bvJ().isDescendant(n, lft.lcW) || n == lft.lel);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    static void finish(Pirate pirate, double d, boolean bl) {
        if (bl && pirate.hull != null) {
            DfPirateShips.removeHull(pirate.hull);
            ++removed;
        }
        DfPirateShips.sendGone(pirate);
        if (pirate.hull != null) {
            hullsOfPirates.remove((Object)pirate.hull);
        }
        if (pirate.captainSession != null) {
            captainSessions.remove((Object)pirate.captainSession);
        }
        pirates.remove(pirate);
        nextSpawnAt = Math.max(nextSpawnAt, d + (double)DfPirateShips.cfg.respawnMinutes * 60.0);
        DfPirateShips.log("ship " + pirate.id + " finished (" + (bl ? "cleanup" : "lost") + "); next pirate ship in " + (int)DfPirateShips.cfg.respawnMinutes + " min or later");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static void submit(Runnable runnable) {
        LinkedList<Runnable> linkedList = jobs;
        synchronized (linkedList) {
            jobs.add(runnable);
            if (worker == null) {
                worker = new Thread(new Runnable(){

                    /*
                     * WARNING - Removed try catching itself - possible behaviour change.
                     */
                    @Override
                    public void run() {
                        while (true) {
                            Runnable runnable;
                            LinkedList<Runnable> linkedList = jobs;
                            synchronized (linkedList) {
                                while (jobs.isEmpty()) {
                                    try {
                                        jobs.wait();
                                    }
                                    catch (InterruptedException interruptedException) {
                                        return;
                                    }
                                }
                                runnable = jobs.removeFirst();
                            }
                            try {
                                runnable.run();
                                continue;
                            }
                            catch (Throwable throwable) {
                                DfPirateShips.log("worker: " + throwable);
                                continue;
                            }
                            break;
                        }
                    }
                }, "dfhost-pirates");
                worker.setDaemon(true);
                worker.setPriority(1);
                worker.start();
            }
            jobs.notifyAll();
        }
    }

    static boolean sea(float f, float f2, float f3) {
        float f4 = FallProbe.liquidTop(f, f2);
        if (Float.isNaN(f4) || Math.abs(f4 - 214.84f) > 1.0f) {
            return false;
        }
        float f5 = FallProbe.terrainTop(f, f2);
        return Float.isNaN(f5) || f5 < f4 - f3;
    }

    static boolean openSea(float f, float f2) {
        if (!DfPirateShips.sea(f, f2, DfPirateShips.cfg.minDepth)) {
            return false;
        }
        float f3 = DfPirateShips.cfg.shoreClearance;
        for (int i = 0; i < 8; ++i) {
            double d = (double)i * Math.PI / 4.0;
            if (!DfPirateShips.sea(f + (float)((double)f3 * Math.sin(d)), f2 + (float)((double)f3 * Math.cos(d)), DfPirateShips.cfg.minDepth * 0.5f)) {
                return false;
            }
            if (i % 2 != 0 || DfPirateShips.sea(f + (float)((double)f3 * 0.5 * Math.sin(d)), f2 + (float)((double)f3 * 0.5 * Math.cos(d)), DfPirateShips.cfg.minDepth)) continue;
            return false;
        }
        return true;
    }

    static boolean legClear(float f, float f2, float f3, float f4, float f5) {
        float f6 = f3 - f;
        float f7 = f4 - f2;
        float f8 = (float)Math.hypot(f6, f7);
        if (f8 < 1.0f) {
            return true;
        }
        float f9 = f6 / f8;
        float f10 = f7 / f8;
        float f11 = f5 + 20.0f;
        for (float f12 = 0.0f; f12 <= f8; f12 += 25.0f) {
            float f13 = f + f9 * f12;
            float f14 = f2 + f10 * f12;
            if (!DfPirateShips.sea(f13, f14, DfPirateShips.cfg.minDepth)) {
                return false;
            }
            if (DfPirateShips.sea(f13 + f10 * f11, f14 - f9 * f11, DfPirateShips.cfg.minDepth * 0.6f) && DfPirateShips.sea(f13 - f10 * f11, f14 + f9 * f11, DfPirateShips.cfg.minDepth * 0.6f)) continue;
            return false;
        }
        return DfPirateShips.openSea(f3, f4);
    }

    static void findSpawn(final Pirate pirate, final float[] fArray) {
        DfPirateShips.submit(new Runnable(){

            @Override
            public void run() {
                Cfg cfg2 = cfg;
                for (int i = 0; i < (fArray != null ? 300 : 4000); ++i) {
                    boolean bl;
                    float f;
                    float f2;
                    if (fArray != null && fArray.length == 3) {
                        f2 = fArray[0];
                        f = fArray[2];
                    } else if (fArray != null) {
                        double d = rnd.nextDouble() * Math.PI * 2.0;
                        double d2 = 200.0 + rnd.nextDouble() * 700.0;
                        f2 = fArray[0] + (float)(d2 * Math.sin(d));
                        f = fArray[1] + (float)(d2 * Math.cos(d));
                    } else {
                        f2 = cfg2.area[0] + rnd.nextFloat() * (cfg2.area[2] - cfg2.area[0]);
                        f = cfg2.area[1] + rnd.nextFloat() * (cfg2.area[3] - cfg2.area[1]);
                    }
                    boolean bl2 = bl = fArray != null && fArray.length == 3 ? DfPirateShips.sea(f2, f, 9.0f) : DfPirateShips.openSea(f2, f);
                    if (bl) {
                        pirate.wz = f;
                        pirate.wx = f2;
                        DfPirateShips.log("ship " + pirate.id + ": open sea at " + DfPirateShips.f(f2) + "," + DfPirateShips.f(f) + " after " + (i + 1) + " tries");
                        return;
                    }
                    if (fArray != null && fArray.length == 3) break;
                }
                ++refusedSpots;
                pirate.wx = Float.NEGATIVE_INFINITY;
            }
        });
    }

    static void findLeg(final Pirate pirate) {
        if (pirate.legPending) {
            return;
        }
        pirate.legPending = true;
        final float f = pirate.x;
        final float f2 = pirate.z;
        final float f3 = pirate.yaw;
        final float f4 = pirate.box() == null ? 9.0f : Math.max(-pirate.box()[0], pirate.box()[1]);
        DfPirateShips.submit(new Runnable(){

            @Override
            public void run() {
                Cfg cfg2 = cfg;
                for (int i = 0; i < 60; ++i) {
                    float f5 = cfg2.legMin + rnd.nextFloat() * (cfg2.legMax - cfg2.legMin);
                    if (i > 30) {
                        f5 *= 0.4f;
                    }
                    double d = (double)f3 + (i < 40 ? (rnd.nextDouble() - 0.5) * Math.toRadians(200.0) : rnd.nextDouble() * Math.PI * 2.0);
                    float f22 = f + (float)((double)f5 * Math.sin(d));
                    float f32 = f2 + (float)((double)f5 * Math.cos(d));
                    if (f22 < cfg2.area[0] || f22 > cfg2.area[2] || f32 < cfg2.area[1] || f32 > cfg2.area[3] || !DfPirateShips.legClear(f, f2, f22, f32, f4)) continue;
                    pirate.wz = f32;
                    pirate.wx = f22;
                    pirate.legPending = false;
                    return;
                }
                pirate.wx = Float.NaN;
                pirate.legPending = false;
            }
        });
    }

    static dog mgr() {
        try {
            kof kof2 = jej.gcl == null ? null : jej.gcl.br(bvd.cWt);
            return kof2 instanceof dog ? (dog)kof2 : null;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    static Object field(Object object, Class<?> clazz, String string) throws Exception {
        Field field = clazz.getDeclaredField(string);
        field.setAccessible(true);
        return field.get(object);
    }

    static void launch(dog dog2, Pirate pirate) {
        pirate.resType = hsj.bvJ().getType(pirate.res);
        fja fja2 = (fja)dog2.getMessageDelegator().a(3073, dog2.getGUID(), dog2.getGUID());
        fja2.ResourceType = pirate.resType;
        fja2.geU = 50;
        fja2.Position = new SFVector3(pirate.x, 214.84f, pirate.z);
        fja2.Rotation = new jei(0.0f, (float)Math.sin(pirate.yaw / 2.0f), 0.0f, (float)Math.cos(pirate.yaw / 2.0f));
        fja2.Lf = DfPirateShips.cfg.shipName;
        fja2.Ld = 0.0f;
        fja2.vK = null;
        dog2.receiveMessage((SFMessageBase)fja2);
        ++spawned;
        DfPirateShips.log("ship " + pirate.id + ": launching " + pirate.res + " (type " + pirate.resType + ") at " + DfPirateShips.f(pirate.x) + "," + DfPirateShips.f(pirate.z) + " yaw " + (int)Math.toDegrees(pirate.yaw));
    }

    static Map<SFGUID, feg> hulls(dog dog2) {
        try {
            return (Map)DfPirateShips.field((Object)dog2, dog.class, "exz");
        }
        catch (Throwable throwable) {
            return new HashMap<SFGUID, feg>();
        }
    }

    static String name(feg feg2) {
        try {
            dsy dsy2 = feg2.aup().js(1360);
            return dsy2 == null ? "" : dsy2.toString();
        }
        catch (Throwable throwable) {
            return "";
        }
    }

    static boolean tracked(feg feg2) {
        for (Pirate pirate : pirates) {
            if (pirate.hull != feg2) continue;
            return true;
        }
        return false;
    }

    static feg findHull(dog dog2, Pirate pirate) {
        for (feg feg2 : new ArrayList<feg>(DfPirateShips.hulls(dog2).values())) {
            SFVector3 sFVector3;
            if (feg2 == null || feg2.bu() == null || DfPirateShips.tracked(feg2) || feg2.br() != pirate.resType || (sFVector3 = feg2.bu().getPosition()) == null || !(Math.hypot(sFVector3.x - pirate.x, sFVector3.z - pirate.z) < 40.0)) continue;
            return feg2;
        }
        return null;
    }

    static boolean alive(dog dog2, feg feg2) {
        if (!DfPirateShips.hulls(dog2).containsValue((Object)feg2)) {
            return false;
        }
        try {
            if (((List)DfPirateShips.field((Object)dog2, dog.class, "exG")).contains((Object)feg2) || ((List)DfPirateShips.field((Object)dog2, dog.class, "exI")).contains((Object)feg2)) {
                return false;
            }
            if (((List)DfPirateShips.field((Object)dog2, dog.class, "exJ")).contains((Object)feg2)) {
                return false;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return feg2.bu() != null;
    }

    static void keepFresh(feg feg2, double d) {
        try {
            Field field = mp.class.getDeclaredField("vH");
            field.setAccessible(true);
            field.setDouble((Object)feg2, d);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    static float hullFraction(feg feg2) {
        try {
            efr efr2 = feg2.aup().jt(352);
            float f = feg2.aup().ps(352);
            return efr2 == null || f <= 0.0f ? -1.0f : efr2.OX() / f;
        }
        catch (Throwable throwable) {
            return -1.0f;
        }
    }

    static void sail(dog dog2, Pirate pirate, double d, float f) {
        float f2 = 0.0f;
        float f3 = pirate.yaw;
        pirate.target = "";
        if (pirate.state == 2) {
            float f4;
            float f5;
            f2 = DfPirateShips.cfg.speed;
            float[] fArray = DfPirateShips.nearestTarget(dog2, pirate, DfPirateShips.cfg.aggroRadius);
            if (fArray != null) {
                f5 = fArray[0] - pirate.x;
                f4 = fArray[2] - pirate.z;
                float f6 = (float)Math.hypot(f5, f4);
                float f7 = (float)Math.atan2(f5, f4);
                if (f6 > DfPirateShips.cfg.broadsideDistance * 1.4f) {
                    f3 = f7;
                } else {
                    float f8 = DfPirateShips.wrap(f7 + 1.5707964f);
                    float f9 = DfPirateShips.wrap(f7 - 1.5707964f);
                    f3 = Math.abs(DfPirateShips.wrap(f8 - pirate.yaw)) < Math.abs(DfPirateShips.wrap(f9 - pirate.yaw)) ? f8 : f9;
                }
                pirate.target = (fArray[3] > 0.0f ? "ship" : "player") + " at " + (int)f6 + " m";
                pirate.wx = Float.NaN;
            } else if (Float.isNaN(pirate.wx)) {
                DfPirateShips.findLeg(pirate);
                f2 *= 0.3f;
            } else {
                f5 = pirate.wx - pirate.x;
                f4 = pirate.wz - pirate.z;
                if (Math.hypot(f5, f4) < 40.0) {
                    pirate.wx = Float.NaN;
                    DfPirateShips.findLeg(pirate);
                } else {
                    f3 = (float)Math.atan2(f5, f4);
                }
            }
            if (d >= pirate.nextSafety) {
                pirate.nextSafety = d + 2.0;
                f5 = pirate.x + (float)Math.sin(pirate.yaw) * 90.0f;
                if (!DfPirateShips.sea(f5, f4 = pirate.z + (float)Math.cos(pirate.yaw) * 90.0f, DfPirateShips.cfg.minDepth * 0.6f)) {
                    pirate.wx = Float.NaN;
                    DfPirateShips.findLeg(pirate);
                    f2 = 0.5f;
                    pirate.lastYawRate = (float)Math.toRadians(DfPirateShips.cfg.turnRateDeg);
                    f3 = pirate.yaw + 1.5f;
                    DfPirateShips.log("ship " + pirate.id + ": shallows ahead at " + DfPirateShips.f(f5) + "," + DfPirateShips.f(f4) + ", turning");
                }
            }
        }
        if (pirate.hull.iG() != null) {
            DfPirateShips.followPilot(pirate);
            return;
        }
        int n = dgt.ab((double)dog2.getMessageDelegator().yx().TotalTime);
        if (pirate.stepNo == 0 || pirate.stepNo < n - 25 || pirate.stepNo > n + 10) {
            pirate.stepNo = n;
        }
        int n2 = n + 2;
        while (pirate.stepNo < n2) {
            ++pirate.stepNo;
            DfPirateShips.integrate(pirate, 0.04f, f2, f3);
            DfPirateShips.pilot(pirate, pirate.stepNo);
        }
    }

    static void integrate(Pirate pirate, float f, float f2, float f3) {
        float f4 = (pirate.state == 2 ? 0.5f : DfPirateShips.cfg.stopDeceleration) * f;
        pirate.speed += Math.max(-f4, Math.min(f4, f2 - pirate.speed));
        float f5 = (float)Math.toRadians(DfPirateShips.cfg.turnRateDeg) * f * Math.max(0.3f, Math.min(1.0f, pirate.speed / Math.max(0.1f, DfPirateShips.cfg.speed)));
        float f6 = Math.max(-f5, Math.min(f5, DfPirateShips.wrap(f3 - pirate.yaw)));
        pirate.yaw = DfPirateShips.wrap(pirate.yaw + f6);
        float f7 = (float)Math.sin(pirate.yaw) * pirate.speed;
        float f8 = (float)Math.cos(pirate.yaw) * pirate.speed;
        pirate.x += f7 * f;
        pirate.z += f8 * f;
        pirate.lastVx = f7;
        pirate.lastVz = f8;
        pirate.lastYawRate = f6 / f;
    }

    static float wrap(float f) {
        while ((double)f > Math.PI) {
            f = (float)((double)f - Math.PI * 2);
        }
        while ((double)f < -Math.PI) {
            f = (float)((double)f + Math.PI * 2);
        }
        return f;
    }

    static void followPilot(Pirate pirate) {
        feg feg2 = pirate.hull;
        SFVector3 sFVector3 = feg2.bu().getPosition();
        if (sFVector3 != null) {
            pirate.x = sFVector3.x;
            pirate.z = sFVector3.z;
            jei jei2 = feg2.bu().getRotation();
            if (jei2 != null) {
                pirate.yaw = (float)Math.atan2(2.0f * (jei2.x * jei2.z + jei2.jxk * jei2.y), 1.0f - 2.0f * (jei2.x * jei2.x + jei2.y * jei2.y));
            }
        }
        pirate.speed = 0.0f;
        pirate.stepNo = 0;
    }

    static void pilot(Pirate pirate, int n) {
        feg feg2 = pirate.hull;
        try {
            gmq gmq2 = (gmq)DfPirateShips.field((Object)feg2, feg.class, "fYt");
            if (((Boolean)DfPirateShips.field(gmq2, gmq.class, "hsZ")).booleanValue()) {
                gmq2.start();
            }
            jei jei2 = new jei(0.0f, (float)Math.sin(pirate.yaw / 2.0f), 0.0f, (float)Math.cos(pirate.yaw / 2.0f));
            gmq2.l(new mq(n, new SFVector3(pirate.x, 214.84f, pirate.z), jei2, false));
        }
        catch (Throwable throwable) {
            DfPirateShips.log("ship " + pirate.id + ": pilot failed: " + throwable);
        }
    }

    static void removeHull(feg feg2) {
        try {
            dog dog2 = DfPirateShips.mgr();
            SFVector3 sFVector3 = feg2.bu().getPosition();
            try {
                feg2.b(feg2.Tc().buT(), new SFVector3(sFVector3.x, sFVector3.y + 1.0f, sFVector3.z), feg2.bu().getRotation());
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            feg2.aNH();
            feg2.aNI();
            DfPirateShips.hulls(dog2).remove(feg2.getGUID());
            dog2.getMessageDelegator().bv(feg2.getGUID());
            dct dct2 = (dct)dog2.getMessageDelegator().a(6159, dog2.getGUID(), bvd.cXA);
            dct2.eoz = false;
            dct2.ResourceType = feg2.br();
            dog2.getMessageDelegator().w((SFMessageBase)dct2);
            DfPirateShips.log("hull " + feg2.getGUID() + " (" + feg2.getResourceName() + ") removed at " + DfPirateShips.f(sFVector3.x) + "," + DfPirateShips.f(sFVector3.z));
        }
        catch (Throwable throwable) {
            DfPirateShips.log("hull removal failed: " + throwable);
        }
    }

    static void sweepOrphans(dog dog2, String string) {
        int n = 0;
        for (feg feg2 : new ArrayList<feg>(DfPirateShips.hulls(dog2).values())) {
            if (feg2 == null || feg2.bu() == null || DfPirateShips.tracked(feg2) || !DfPirateShips.name(feg2).equals(DfPirateShips.cfg.shipName)) continue;
            SFGUID sFGUID = null;
            try {
                sFGUID = feg2.jG();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            if (sFGUID != null) continue;
            DfPirateShips.removeHull(feg2);
            ++n;
        }
        if (n > 0) {
            DfPirateShips.log("orphan sweep (" + string + "): " + n + " pirate hull(s) from an earlier run removed");
        }
    }

    static void clearAll(String string) {
        double d = DfPirateShips.now();
        for (Pirate pirate : new ArrayList<Pirate>(pirates)) {
            DfPirateShips.killSessions(pirate, true);
            DfPirateShips.finish(pirate, d, true);
        }
        DfPirateShips.log("all pirate ships cleared: " + string);
    }

    static int aiNode() {
        return Integer.getInteger("dfhost.gmSpawnNode", 400);
    }

    static void frame(Pirate pirate) {
        int n = pirate.state == 4 ? 2 : (pirate.state == 5 ? 3 : 1);
        SFVector3 sFVector3 = null;
        try {
            sFVector3 = pirate.hull.aNL();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (sFVector3 == null) {
            sFVector3 = new SFVector3(0.0f, 6.0f, (pirate.box() == null ? -30.0f : pirate.box()[2]) * 0.8f);
        }
        int n2 = hsj.bvJ().getType(DfPirateShips.cfg.captain);
        boolean bl = pirate.speed > 0.01f;
        DfPirateShips.send(PirateDecks.encode(pirate.id, n, pirate.resType, n2, pirate.x, 214.84f, pirate.z, pirate.yaw, bl ? pirate.lastVx : 0.0f, bl ? pirate.lastVz : 0.0f, bl ? pirate.lastYawRate : 0.0f, sFVector3.x, sFVector3.y, sFVector3.z));
    }

    static boolean boarded(Pirate pirate) {
        for (beo beo2 : DfSkillExt.onlineBodies()) {
            try {
                if (!DfPirateShips.onDeck(pirate, beo2.bu().getPosition(), 0.5f)) continue;
                return true;
            }
            catch (Throwable throwable) {
            }
        }
        return false;
    }

    static void sendGone(Pirate pirate) {
        DfPirateShips.send(PirateDecks.encode(pirate.id, 4, pirate.resType, 0, pirate.x, 214.84f, pirate.z, pirate.yaw, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    static void send(byte[] byArray) {
        block3: {
            try {
                Router router = HostBridge.routerIfAny();
                if (router != null && router.sendFrame(32515, new SFGUID(DfPirateShips.mgr() == null ? 300 : DfPirateShips.mgr().getGUID().getNodeID(), 0, 0).getGUID(), new SFGUID(DfPirateShips.aiNode(), 0, 0).getGUID(), byArray)) {
                    ++frames;
                }
            }
            catch (Throwable throwable) {
                if (frames != 0) break block3;
                DfPirateShips.log("frame failed: " + throwable);
            }
        }
    }

    static void requestCrew(dog dog2, Pirate pirate) {
        int n;
        ArrayList<String> arrayList = new ArrayList<String>();
        int[] nArray = cfg.crewOf(pirate.res);
        int n2 = nArray[0] + rnd.nextInt(nArray[1] - nArray[0] + 1);
        for (n = 0; n < n2; ++n) {
            arrayList.add(DfPirateShips.cfg.crew[n % DfPirateShips.cfg.crew.length]);
        }
        for (n = 0; n < arrayList.size(); ++n) {
            DfPirateShips.cvq(dog2, pirate, (String)arrayList.get(n), n);
        }
        DfPirateShips.cvq(dog2, pirate, DfPirateShips.cfg.captain, -1);
        pirate.crewRequested = arrayList.size();
        DfPirateShips.log("ship " + pirate.id + ": crew of " + arrayList.size() + " (" + DfPirateShips.join(DfPirateShips.cfg.crew) + ") + captain " + DfPirateShips.cfg.captain + " requested from AI node " + DfPirateShips.aiNode());
    }

    static void cvq(dog dog2, Pirate pirate, String string, int n) {
        int n2 = hsj.bvJ().getType(string);
        if (n2 <= 0) {
            DfPirateShips.log("unknown monster resource '" + string + "'");
            return;
        }
        SFGUID sFGUID = bvd.f((SFGUID)bvd.cUM, (int)DfPirateShips.aiNode(), (int)bvd.cUM.getObjectSpaceGUID());
        cvq cvq2 = (cvq)dog2.getMessageDelegator().a(11015, dog2.getGUID(), sFGUID);
        cvq2.ecV = false;
        cvq2.dD = dog2.getGUID();
        cvq2.ecW = n2;
        cvq2.rH = "pirate|" + pirate.id + "|" + n;
        cvq2.ecX = new SFVector3(pirate.x, 220.84f, pirate.z);
        cvq2.ecY = new jei();
        DfGmSpawn.stamp(cvq2);
        dog2.getMessageDelegator().w((SFMessageBase)cvq2);
        ++cvqs;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    static List<kls> sessions() {
        ArrayList<kls> arrayList = new ArrayList<kls>();
        if (arrayList.isEmpty() && hist.isEmpty() && pirates.size() > 0 && DfPirateShips.pirates.get((int)0).crewRequested > 0 && DfPirateShips.now() - DfPirateShips.pirates.get((int)0).stateT > 20.0) {
            diagSessions = true;
        }
        try {
            Object[] objectArray = ((List)DfPirateShips.field(jej.gcl, SFObjectSpaceManager.class, "aFw")).toArray();
            Field field = guv.class.getDeclaredField("hJm");
            field.setAccessible(true);
            Object[] objectArray2 = objectArray;
            int n = objectArray2.length;
            int n2 = 0;
            while (true) {
                if (n2 >= n) {
                    if (!diagSessions) return arrayList;
                    diagSessions = false;
                    DfPirateShips.log("session scan: " + objectArray.length + " spaces, objects of monster session spaces: " + hist);
                    return arrayList;
                }
                Object[] objectArray3 = objectArray2[n2];
                if (objectArray3 instanceof guv) {
                    Object[] objectArray4 = objectArray3;
                    // MONITORENTER : objectArray3
                    Object[] objectArray5 = ((Map)field.get(objectArray3)).values().toArray();
                    // MONITOREXIT : objectArray4
                    for (Object object : objectArray5) {
                        String string;
                        if (object instanceof kls) {
                            arrayList.add((kls)((Object)object));
                            continue;
                        }
                        if (!diagSessions || ((guv)objectArray3).getGUID() == null || ((guv)objectArray3).getGUID().getObjectSpaceGUID() < 1100000) continue;
                        Integer n3 = hist.get(string = object.getClass().getName());
                        hist.put(string, n3 == null ? 1 : n3 + 1);
                    }
                }
                ++n2;
            }
        }
        catch (Throwable throwable) {
            DfPirateShips.log("session scan failed: " + throwable);
        }
        return arrayList;
    }

    static boolean onDeck(Pirate pirate, SFVector3 sFVector3, float f) {
        float[] fArray = pirate.box();
        if (sFVector3 == null || fArray == null) {
            return false;
        }
        if (sFVector3.y < 206.84f || sFVector3.y > 244.84f) {
            return false;
        }
        float[] fArray2 = PirateDecks.toLocal(pirate.x, pirate.z, pirate.yaw, sFVector3.x, sFVector3.z);
        return fArray2[0] >= fArray[0] - f && fArray2[0] <= fArray[1] + f && fArray2[1] >= fArray[2] - f && fArray2[1] <= fArray[3] + f;
    }

    static float hp(drx drx2) {
        try {
            efr efr2 = drx2.aup().jt(352);
            return efr2 == null ? -1.0f : efr2.OX();
        }
        catch (Throwable throwable) {
            return -1.0f;
        }
    }

    static boolean alive(drx drx2) {
        return DfPirateShips.hp(drx2) > 0.0f;
    }

    static boolean isCrewType(int n) {
        for (String string : DfPirateShips.cfg.crew) {
            if (hsj.bvJ().getType(string) != n) continue;
            return true;
        }
        return false;
    }

    static void census(Pirate pirate, double d) {
        if (pirate.state < 3 || pirate.state == 5) {
            return;
        }
        int n = hsj.bvJ().getType(DfPirateShips.cfg.captain);
        int n2 = 0;
        int n3 = 0;
        boolean bl = false;
        boolean bl2 = d >= pirate.nextDiag;
        String string = "";
        float f = 1.0E9f;
        for (kls kls2 : DfPirateShips.sessions()) {
            float f2;
            ++n3;
            drx drx2 = kls2.dfMonster();
            if (drx2 == null || drx2.bu() == null || !DfPirateShips.alive(drx2)) continue;
            SFVector3 sFVector3 = drx2.bu().getPosition();
            if (bl2 && sFVector3 != null && (f2 = (float)Math.hypot(sFVector3.x - pirate.x, sFVector3.z - pirate.z)) < f) {
                f = f2;
                float[] fArray = PirateDecks.toLocal(pirate.x, pirate.z, pirate.yaw, sFVector3.x, sFVector3.z);
                string = drx2.getResourceName() + " at " + DfPirateShips.f(sFVector3.x) + "," + DfPirateShips.f(sFVector3.y) + "," + DfPirateShips.f(sFVector3.z) + " local " + DfPirateShips.f(fArray[0]) + "," + DfPirateShips.f(fArray[1]) + " hp " + (int)DfPirateShips.hp(drx2);
            }
            if (kls2 == pirate.captainSession) {
                bl = true;
            }
            if (!DfPirateShips.onDeck(pirate, sFVector3, 1.5f)) continue;
            int n4 = drx2.br();
            if (n4 == n && (pirate.captainSession == null || pirate.captainSession == kls2)) {
                bl = true;
                if (pirate.captainSession == null) {
                    pirate.captainSession = kls2;
                    pirate.captain = drx2;
                    captainSessions.put(kls2, pirate);
                    DfPirateShips.log("ship " + pirate.id + ": captain " + drx2.getGUID() + " at the helm (" + DfPirateShips.f(sFVector3.x) + "," + DfPirateShips.f(sFVector3.y) + "," + DfPirateShips.f(sFVector3.z) + ")");
                }
                if (pirate.captainBuffed) continue;
                DfPirateShips.buffCaptain(pirate, drx2);
                continue;
            }
            if (!DfPirateShips.isCrewType(n4)) continue;
            ++n2;
        }
        pirate.crewAlive = n2;
        if (n2 > pirate.crewSeen) {
            pirate.crewSeen = n2;
        }
        if (bl2) {
            pirate.nextDiag = d + 30.0;
            DfPirateShips.log("ship " + pirate.id + " census: " + n3 + " monster session(s), crew on deck " + n2 + ", captain " + bl + "; nearest " + string + " (" + (int)f + " m)");
        }
        if (pirate.state == 3 && pirate.crewRequested > 0) {
            boolean bl3 = pirate.crewSeen > 0 ? n2 == 0 : d - pirate.stateT > 60.0;
            int n5 = pirate.censusZero = bl3 ? pirate.censusZero + 1 : 0;
            if (pirate.censusZero >= 2) {
                DfPirateShips.setState(pirate, 4, d, "all " + pirate.crewSeen + " crew dead: the ship stops, the captain leaves the helm");
                DfPirateShips.tell(pirate, 300.0f, "The last of the crew falls - the pirate captain releases the helm and draws his blade!");
            }
        }
        int n6 = pirate.captainMissing = pirate.captainSession != null && !bl ? pirate.captainMissing + 1 : 0;
        if (!(pirate.captainMissing < 5 || pirate.captainDead || pirate.state != 4 && pirate.state != 3)) {
            DfPirateShips.captainDied(pirate, d, "captain session gone");
        }
    }

    static void buffCaptain(Pirate pirate, drx drx2) {
        pirate.captainBuffed = true;
        try {
            dsy dsy2;
            efr efr2 = drx2.aup().jt(352);
            if (efr2 instanceof cbw && DfPirateShips.cfg.captainHealthMultiplier > 1.0f) {
                dsy2 = ((cbw)efr2).abj();
                float f = ((cbw)efr2).abn();
                float f2 = f * DfPirateShips.cfg.captainHealthMultiplier;
                if (dsy2 != null) {
                    dsy2.cL(f2);
                    DfPirateShips.setRaw((efr)dsy2, f2);
                }
                efr2.cL(f2);
                if (efr2.OX() < f2 - 1.0f) {
                    DfPirateShips.setRaw(efr2, f2);
                }
                DfPirateShips.log("ship " + pirate.id + ": captain health " + (int)f + " -> " + (int)efr2.OX() + " (max " + (int)((cbw)efr2).abn() + ")");
            }
            if ((dsy2 = drx2.aup().js(1328)) instanceof eme && DfPirateShips.cfg.captainName.length() > 0) {
                ((eme)dsy2).ib(DfPirateShips.cfg.captainName);
            }
        }
        catch (Throwable throwable) {
            DfPirateShips.log("captain buff failed: " + throwable);
        }
    }

    static void setRaw(efr efr2, float f) {
        for (Class<?> clazz = efr2.getClass(); clazz != null; clazz = clazz.getSuperclass()) {
            try {
                Field field = clazz.getDeclaredField("ake");
                field.setAccessible(true);
                field.setFloat(efr2, f);
                return;
            }
            catch (NoSuchFieldException noSuchFieldException) {
                continue;
            }
            catch (Throwable throwable) {
                return;
            }
        }
    }

    static void captainDied(Pirate pirate, double d, String string) {
        if (pirate.captainDead) {
            return;
        }
        pirate.captainDead = true;
        ++killedCaptains;
        DfPirateShips.setState(pirate, 5, d, "captain dead (" + string + "); hull removed in " + (int)DfPirateShips.cfg.cleanupMinutes + " min");
        DfPirateShips.tell(pirate, 300.0f, "The pirate captain is slain! His corpse holds the ship's treasure.");
    }

    static Pirate captainOf(kls kls2) {
        Pirate pirate = captainSessions.get((Object)kls2);
        if (pirate != null) {
            return pirate;
        }
        try {
            drx drx2 = kls2.dfMonster();
            if (drx2 == null || drx2.br() != hsj.bvJ().getType(DfPirateShips.cfg.captain)) {
                return null;
            }
            for (Pirate pirate2 : pirates) {
                if (pirate2.state < 3 || !DfPirateShips.onDeck(pirate2, drx2.bu().getPosition(), 3.0f) || pirate2.captainSession != null && pirate2.captainSession != kls2) continue;
                return pirate2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    public static boolean alwaysCorpse(kls kls2) {
        try {
            Pirate pirate = DfPirateShips.captainOf(kls2);
            if (pirate == null) {
                return false;
            }
            DfPirateShips.captainDied(pirate, DfPirateShips.now(), "killed");
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static void addLoot(kls kls2, List list) {
        try {
            Pirate pirate = DfPirateShips.captainOf(kls2);
            if (pirate == null) {
                return;
            }
            ArrayList<String> arrayList = new ArrayList<String>();
            DfPirateShips.add(list, DfPirateShips.cfg.goldResource, DfPirateShips.cfg.lootGold, arrayList);
            for (String string : DfPirateShips.cfg.treasureMaps) {
                DfPirateShips.add(list, string, 1, arrayList);
            }
            if (DfPirateShips.cfg.deeds.length > 0 && rnd.nextFloat() < DfPirateShips.cfg.deedChance) {
                DfPirateShips.add(list, DfPirateShips.cfg.deeds[rnd.nextInt(DfPirateShips.cfg.deeds.length)], 1, arrayList);
            }
            for (int i = 0; i < DfPirateShips.cfg.furnitureRolls && DfPirateShips.cfg.furniture.length > 0; ++i) {
                if (!(rnd.nextFloat() < DfPirateShips.cfg.furnitureChance)) continue;
                DfPirateShips.add(list, DfPirateShips.cfg.furniture[rnd.nextInt(DfPirateShips.cfg.furniture.length)], 1, arrayList);
            }
            DfPirateShips.log("ship " + pirate.id + ": captain's corpse holds " + arrayList + " plus his own loot (" + (list.size() - arrayList.size()) + " item(s))");
        }
        catch (Throwable throwable) {
            DfPirateShips.log("loot failed: " + throwable);
        }
    }

    static void add(List list, String string, int n, List<String> list2) {
        int n2 = hsj.bvJ().getType(string);
        if (n2 <= 0 || n <= 0) {
            DfPirateShips.log("loot: unknown resource '" + string + "' skipped");
            return;
        }
        ft ft2 = new ft();
        ft2.ResourceType = n2;
        ft2.jW = n;
        ft2.jX = false;
        list.add(ft2);
        list2.add(string + (n > 1 ? " x" + n : ""));
    }

    static List<Object> cannonsOf(feg feg2) {
        try {
            return new ArrayList<Object>((List)DfPirateShips.field((Object)feg2, feg.class, "fYp"));
        }
        catch (Throwable throwable) {
            return new ArrayList<Object>();
        }
    }

    static float[] nearestTarget(dog dog2, Pirate pirate, float f) {
        float f2;
        SFVector3 sFVector3;
        float[] fArray = null;
        float f3 = f;
        for (beo object : DfSkillExt.onlineBodies()) {
            try {
                sFVector3 = object.bu().getPosition();
                if (sFVector3 == null || DfPirateShips.onDeck(pirate, sFVector3, 4.0f) || !((f2 = (float)Math.hypot(sFVector3.x - pirate.x, sFVector3.z - pirate.z)) < f3)) continue;
                f3 = f2;
                fArray = new float[]{sFVector3.x, sFVector3.y, sFVector3.z, 0.0f};
            }
            catch (Throwable throwable) {}
        }
        for (feg feg2 : new ArrayList<feg>(DfPirateShips.hulls(dog2).values())) {
            if (feg2 == null || feg2.bu() == null || DfPirateShips.tracked(feg2) || (sFVector3 = feg2.bu().getPosition()) == null || !((f2 = (float)Math.hypot(sFVector3.x - pirate.x, sFVector3.z - pirate.z)) < f3)) continue;
            f3 = f2;
            fArray = new float[]{sFVector3.x, sFVector3.y + 2.0f, sFVector3.z, 1.0f};
        }
        return fArray;
    }

    static void cannons(dog dog2, Pirate pirate, double d) {
        List<Object> list = DfPirateShips.cannonsOf(pirate.hull);
        if (list.isEmpty()) {
            return;
        }
        ArrayList<float[]> arrayList = new ArrayList<float[]>();
        for (beo object2 : DfSkillExt.onlineBodies()) {
            try {
                SFVector3 sFVector3 = object2.bu().getPosition();
                if (sFVector3 == null || DfPirateShips.onDeck(pirate, sFVector3, 4.0f) || !(Math.hypot(sFVector3.x - pirate.x, sFVector3.z - pirate.z) < (double)(DfPirateShips.cfg.cannonRange + 60.0f))) continue;
                arrayList.add(new float[]{sFVector3.x, sFVector3.y + 1.0f, sFVector3.z});
            }
            catch (Throwable throwable) {}
        }
        for (feg feg2 : new ArrayList<feg>(DfPirateShips.hulls(dog2).values())) {
            SFVector3 sFVector3;
            if (feg2 == null || feg2.bu() == null || DfPirateShips.tracked(feg2) || (sFVector3 = feg2.bu().getPosition()) == null || !(Math.hypot(sFVector3.x - pirate.x, sFVector3.z - pirate.z) < (double)(DfPirateShips.cfg.cannonRange + 60.0f))) continue;
            arrayList.add(new float[]{sFVector3.x, sFVector3.y + 2.0f, sFVector3.z});
        }
        if (arrayList.isEmpty()) {
            return;
        }
        float f = (float)Math.toRadians(DfPirateShips.cfg.cannonArcDeg);
        if (DfPirateShips.cfg.cannonSalvoGap > 0.0f && d < pirate.nextGun) {
            return;
        }
        Collections.rotate(list, pirate.shots % Math.max(1, list.size()));
        for (Object object : list) {
            aje aje2;
            Double d2;
            if (!(object instanceof aje) || (d2 = pirate.reload.get(aje2 = (aje)object)) != null && d < d2) continue;
            try {
                float f2;
                float f3;
                float f4;
                if (DfPirateShips.field(aje2, guh.class, "hGq") == null || aje2.bu() == null) continue;
                SFVector3 sFVector3 = aje2.bu().getPosition();
                jei jei2 = aje2.bu().getRotation();
                if (sFVector3 == null || jei2 == null) continue;
                float[] fArray = DfPirateShips.rot(jei2, 0.0f, 0.0f, 1.0f);
                float f5 = (float)Math.atan2(fArray[0], fArray[2]);
                float[] fArray2 = null;
                float f6 = DfPirateShips.cfg.cannonRange;
                for (float[] fArray3 : arrayList) {
                    f4 = fArray3[0] - sFVector3.x;
                    f2 = (float)Math.hypot(f4, f3 = fArray3[2] - sFVector3.z);
                    if (f2 > f6 || f2 < 15.0f || Math.abs(DfPirateShips.wrap((float)Math.atan2(f4, f3) - f5)) > f) continue;
                    f6 = f2;
                    fArray2 = fArray3;
                }
                if (fArray2 == null) continue;
                void var17_28 = fArray2[0] - sFVector3.x;
                void var18_30 = fArray2[2] - sFVector3.z;
                f4 = (float)Math.hypot((double)var17_28, (double)var18_30);
                f3 = fArray2[1] - sFVector3.y;
                f2 = DfPirateShips.cfg.cannonMuzzleSpeed;
                float f7 = (float)Math.min(1.0, 9.81 * (double)f4 / (double)(f2 * f2));
                float f8 = 0.5f * (float)Math.asin(f7) + (float)Math.atan2(f3, f4);
                float f9 = (float)Math.toRadians(DfPirateShips.cfg.cannonSpreadDeg);
                float f10 = (float)Math.atan2((double)var17_28, (double)var18_30) + (rnd.nextFloat() - 0.5f) * 2.0f * f9;
                jqs jqs2 = (jqs)aje2.getMessageDelegator().a(8452, aje2.getGUID(), aje2.getGUID());
                jqs2.Position = sFVector3.createCopy();
                jqs2.Rotation = DfPirateShips.aim(f10, f8 += (rnd.nextFloat() - 0.5f) * f9);
                aje2.receiveMessage((SFMessageBase)jqs2);
                pirate.reload.put(aje2, d + (double)DfPirateShips.cfg.cannonReload + (double)(rnd.nextFloat() * DfPirateShips.cfg.cannonReload * 0.5f));
                ++pirate.shots;
                ++totalShots;
                pirate.nextGun = d + (double)DfPirateShips.cfg.cannonSalvoGap;
                if (pirate.shots <= 12 || pirate.shots % 50 == 0) {
                    DfPirateShips.log("ship " + pirate.id + ": cannon " + aje2.getGUID() + " fires at " + (int)f4 + " m (yaw " + (int)Math.toDegrees(f10) + ", pitch " + DfPirateShips.f((float)Math.toDegrees(f8)) + "), shot " + pirate.shots);
                }
                if (!(DfPirateShips.cfg.cannonSalvoGap > 0.0f)) continue;
                break;
            }
            catch (Throwable throwable) {
                pirate.reload.put(aje2, d + 30.0);
                DfPirateShips.log("cannon fire failed: " + throwable);
            }
        }
    }

    static void breakCannons(Pirate pirate) {
        if (pirate.cannonsBroken) {
            return;
        }
        pirate.cannonsBroken = true;
        int n = 0;
        for (Object object : DfPirateShips.cannonsOf(pirate.hull)) {
            try {
                Method method = mp.class.getDeclaredMethod("M", Float.TYPE);
                method.setAccessible(true);
                method.invoke(object, Float.valueOf(-1.0f));
                ++n;
            }
            catch (Throwable throwable) {
                DfPirateShips.log("break cannon failed: " + throwable);
            }
        }
        DfPirateShips.log("ship " + pirate.id + ": " + n + " cannon(s) broken");
    }

    static float[] rot(jei jei2, float f, float f2, float f3) {
        float f4 = jei2.x;
        float f5 = jei2.y;
        float f6 = jei2.z;
        float f7 = jei2.jxk;
        float f8 = 2.0f * (f5 * f3 - f6 * f2);
        float f9 = 2.0f * (f6 * f - f4 * f3);
        float f10 = 2.0f * (f4 * f2 - f5 * f);
        return new float[]{f + f7 * f8 + (f5 * f10 - f6 * f9), f2 + f7 * f9 + (f6 * f8 - f4 * f10), f3 + f7 * f10 + (f4 * f9 - f5 * f8)};
    }

    static jei aim(float f, float f2) {
        float f3 = (float)Math.sin(f / 2.0f);
        float f4 = (float)Math.cos(f / 2.0f);
        float f5 = (float)Math.sin(-f2 / 2.0f);
        float f6 = (float)Math.cos(-f2 / 2.0f);
        return new jei(f4 * f5, f6 * f3, -f3 * f5, f4 * f6);
    }

    static void tell(Pirate pirate, float f, String string) {
        for (beo beo2 : DfSkillExt.onlineBodies()) {
            try {
                SFVector3 sFVector3 = beo2.bu().getPosition();
                if (sFVector3 == null || !(Math.hypot(sFVector3.x - pirate.x, sFVector3.z - pirate.z) < (double)f) || beo2.Kw() == null) continue;
                DfChatCommands.say(beo2.Kw(), string, false);
            }
            catch (Throwable throwable) {}
        }
    }

    static Pirate nearest(jis jis2) {
        beo beo2 = DfChatCommands.body(jis2);
        SFVector3 sFVector3 = beo2 == null || beo2.bu() == null ? null : beo2.bu().getPosition();
        Pirate pirate = null;
        double d = Double.MAX_VALUE;
        for (Pirate pirate2 : pirates) {
            double d2;
            double d3 = d2 = sFVector3 == null ? 0.0 : Math.hypot(sFVector3.x - pirate2.x, sFVector3.z - pirate2.z);
            if (pirate2.state < 2 || !(d2 < d)) continue;
            d = d2;
            pirate = pirate2;
        }
        return pirate;
    }

    static int killSessions(Pirate pirate, boolean bl) {
        int n = hsj.bvJ().getType(DfPirateShips.cfg.captain);
        int n2 = 0;
        for (kls kls2 : DfPirateShips.sessions()) {
            boolean bl2;
            drx drx2 = kls2.dfMonster();
            if (drx2 == null || drx2.bu() == null || !DfPirateShips.alive(drx2) || !DfPirateShips.onDeck(pirate, drx2.bu().getPosition(), 2.0f)) continue;
            boolean bl3 = bl2 = drx2.br() == n;
            if (bl2 != bl && (!bl || !DfPirateShips.isCrewType(drx2.br())) || !bl2 && !DfPirateShips.isCrewType(drx2.br())) continue;
            try {
                drx2.aup().jt(352).cL(-1.0f);
                ++n2;
            }
            catch (Throwable throwable) {
                DfPirateShips.log("kill failed: " + throwable);
            }
        }
        return n2;
    }

    static void command(DfChatCommands.Ctx ctx) {
        String string;
        String string2 = string = ctx.args.length > 0 ? ctx.args[0].toLowerCase(Locale.ROOT) : "status";
        if (string.equals("reload")) {
            DfPirateShips.readConfig(true);
            DfChatCommands.say(ctx.pso, "pirates: " + cfgNote + " enabled=" + DfPirateShips.cfg.enabled, false);
            return;
        }
        if (string.equals("spawn")) {
            float[] fArray;
            boolean bl;
            SFVector3 sFVector3;
            if (!DfPirateShips.cfg.enabled) {
                DfChatCommands.say(ctx.pso, "pirates: the feature is off (enabled=false in " + FILE + ").", true);
                return;
            }
            beo beo2 = DfChatCommands.body(ctx.pso);
            SFVector3 sFVector32 = sFVector3 = beo2 == null || beo2.bu() == null ? null : beo2.bu().getPosition();
            if (sFVector3 == null) {
                DfChatCommands.say(ctx.pso, "pirates: no position.", true);
                return;
            }
            Pirate pirate = new Pirate(nextId++);
            pirate.res = ctx.args.length > 2 ? ctx.args[2] : DfPirateShips.cfg.ships[rnd.nextInt(DfPirateShips.cfg.ships.length)];
            pirate.t0 = pirate.stateT = DfPirateShips.now();
            pirates.add(pirate);
            boolean bl2 = bl = ctx.args.length > 1 && ctx.args[1].equalsIgnoreCase("here");
            if (bl) {
                float[] fArray2 = new float[3];
                fArray2[0] = sFVector3.x;
                fArray2[1] = sFVector3.y;
                fArray = fArray2;
                fArray2[2] = sFVector3.z;
            } else {
                float[] fArray3 = new float[2];
                fArray3[0] = sFVector3.x;
                fArray = fArray3;
                fArray3[1] = sFVector3.z;
            }
            DfPirateShips.findSpawn(pirate, fArray);
            DfChatCommands.say(ctx.pso, "pirates: ship " + pirate.id + " (" + pirate.res + ") is being launched " + (bl ? "at your position" : "on open water 200-900 m from you") + ".", false);
            return;
        }
        if (string.equals("clear")) {
            int n = pirates.size();
            DfPirateShips.clearAll("GM " + ctx.pso.kQ());
            DfChatCommands.say(ctx.pso, "pirates: " + n + " ship(s) cleared.", false);
            return;
        }
        Pirate pirate = DfPirateShips.nearest(ctx.pso);
        if (string.equals("killcrew") || string.equals("killcaptain")) {
            if (pirate == null) {
                DfChatCommands.say(ctx.pso, "pirates: no pirate ship.", true);
                return;
            }
            int n = DfPirateShips.killSessions(pirate, string.equals("killcaptain"));
            DfChatCommands.say(ctx.pso, "pirates: ship " + pirate.id + ": " + n + " " + (string.equals("killcaptain") ? "captain" : "crew") + " killed.", false);
            return;
        }
        if (string.equals("disable") || string.equals("sink") || string.equals("board") || string.equals("timeout")) {
            if (pirate == null) {
                DfChatCommands.say(ctx.pso, "pirates: no pirate ship.", true);
                return;
            }
            try {
                if (string.equals("disable")) {
                    pirate.hull.aup().jt(352).cL(Math.max(1.0f, (DfPirateShips.cfg.disabledAtHull - 0.01f) * pirate.hull.aup().ps(352)));
                }
                if (string.equals("sink")) {
                    pirate.hull.aup().jt(352).cL(-1.0f);
                }
                if (string.equals("board")) {
                    pirate.boardedEver = true;
                }
                if (string.equals("timeout")) {
                    DfPirateShips.scuttle(pirate, DfPirateShips.now(), "GM timeout");
                }
                DfChatCommands.say(ctx.pso, "pirates: ship " + pirate.id + ": " + string + " done (" + DfPirateShips.line(pirate, ctx.pso) + ").", false);
            }
            catch (Throwable throwable) {
                DfChatCommands.say(ctx.pso, "pirates: " + throwable, true);
            }
            return;
        }
        if (string.equals("hull")) {
            if (pirate == null || ctx.args.length < 2) {
                DfChatCommands.say(ctx.pso, "pirates: hull <percent> (nearest pirate ship).", true);
                return;
            }
            try {
                float f = Float.parseFloat(ctx.args[1]) / 100.0f;
                pirate.hull.aup().jt(352).cL(Math.max(1.0f, f * pirate.hull.aup().ps(352)));
                DfChatCommands.say(ctx.pso, "pirates: ship " + pirate.id + " hull at " + (int)(DfPirateShips.hullFraction(pirate.hull) * 100.0f) + "%.", false);
            }
            catch (Throwable throwable) {
                DfChatCommands.say(ctx.pso, "pirates: " + throwable, true);
            }
            return;
        }
        DfChatCommands.say(ctx.pso, "pirates: " + (DfPirateShips.cfg.enabled ? "ON" : "OFF") + ", " + pirates.size() + "/" + DfPirateShips.cfg.maxShips + " ship(s), " + cfgNote, false);
        for (Pirate pirate2 : pirates) {
            DfChatCommands.say(ctx.pso, DfPirateShips.line(pirate2, ctx.pso), false);
        }
    }

    static String line(Pirate pirate, jis jis2) {
        beo beo2 = jis2 == null ? null : DfChatCommands.body(jis2);
        SFVector3 sFVector3 = beo2 == null || beo2.bu() == null ? null : beo2.bu().getPosition();
        String string = sFVector3 == null ? "" : ", " + (int)Math.hypot(sFVector3.x - pirate.x, sFVector3.z - pirate.z) + " m away";
        return "#" + pirate.id + " " + pirate.res + " " + STATE[pirate.state] + " at [" + (int)pirate.x + ", " + (int)pirate.z + "]" + string + ", " + DfPirateShips.f(pirate.speed) + " m/s, crew " + pirate.crewAlive + "/" + pirate.crewSeen + ", hull " + (pirate.hull == null ? "-" : (int)(DfPirateShips.hullFraction(pirate.hull) * 100.0f) + "%") + (pirate.disabled ? " DISABLED" : "") + ", shots " + pirate.shots + (pirate.target.length() > 0 ? ", engaging " + pirate.target : "") + (pirate.boardedEver ? ", boarded" : "");
    }

    public static String report() {
        StringBuilder stringBuilder = new StringBuilder("pirates: " + (DfPirateShips.cfg.enabled ? "on" : "off") + " ships=" + pirates.size() + " spawned=" + spawned + " captainsKilled=" + killedCaptains + " removed=" + removed + " cvqs=" + cvqs + " shots=" + totalShots + " nonCannonEffectsDropped=" + droppedEffects + " frames=" + frames + (broken ? " BROKEN" : ""));
        for (Pirate pirate : pirates) {
            stringBuilder.append(" | ").append(DfPirateShips.line(pirate, null));
        }
        return stringBuilder.toString();
    }

    static String join(String[] stringArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (String string : stringArray) {
            stringBuilder.append(stringBuilder.length() > 0 ? "," : "").append(string);
        }
        return stringBuilder.toString();
    }

    static String f(float f) {
        return String.format(Locale.ROOT, "%.1f", Float.valueOf(f));
    }

    static void log(String string) {
        HostBridge.hostLog("pirates: " + string);
    }

    static {
        captainSessions = new IdentityHashMap<kls, Pirate>();
        broken = false;
        hullsOfPirates = new IdentityHashMap<Object, Pirate>();
        droppedEffects = 0;
        jobs = new LinkedList();
        diagSessions = true;
        hist = new TreeMap<String, Integer>();
    }

    static final class Pirate {
        final int id;
        int state = 0;
        String res;
        int resType;
        float x;
        float z;
        float yaw;
        float speed;
        float wx = Float.NaN;
        float wz;
        boolean legPending = false;
        double t0;
        double stateT;
        double nextSafety;
        double nextFrame;
        double nextCensus;
        double nextDiag;
        double nextGun;
        int stepNo;
        feg hull;
        boolean disabled = false;
        boolean cannonsBroken = false;
        boolean boardedEver = false;
        boolean cannonsTuned = false;
        boolean scuttled = false;
        float lastHp = 1.0f;
        int crewSeen = 0;
        int crewAlive = 0;
        int crewRequested = 0;
        int censusZero = 0;
        int captainMissing = 0;
        kls captainSession;
        drx captain;
        boolean captainBuffed = false;
        boolean captainDead = false;
        String target = "";
        int shots = 0;
        final Map<Object, Double> reload = new IdentityHashMap<Object, Double>();
        float lastVx;
        float lastVz;
        float lastYawRate;

        Pirate(int n) {
            this.id = n;
        }

        float[] box() {
            return DeployProbe.hullBox(this.res);
        }
    }

    static final class Cfg {
        boolean enabled = false;
        int maxShips = 4;
        String[] ships = new String[]{"r_Warship_01", "r_Warship_02", "r_Warship_03", "r_Warship_04"};
        String shipName = "Pirate Warship";
        float[] area = new float[]{-16384.0f, -16384.0f, 16384.0f, 16384.0f};
        float minDepth = 12.0f;
        float shoreClearance = 150.0f;
        float speed = 4.0f;
        float turnRateDeg = 4.0f;
        float legMin = 300.0f;
        float legMax = 1200.0f;
        float aggroRadius = 250.0f;
        float broadsideDistance = 110.0f;
        boolean cannons = true;
        float cannonSalvoGap = 0.35f;
        float cannonRange = 250.0f;
        float cannonReload = 6.0f;
        float cannonArcDeg = 40.0f;
        float cannonSpreadDeg = 1.2f;
        float cannonMuzzleSpeed = 180.0f;
        float disabledAtHull = 0.5f;
        float stopDeceleration = 0.3f;
        float crewSpawnDelay = 2.0f;
        float boardTimeoutMinutes = 20.0f;
        float cannonDamageMultiplier = 0.5f;
        final Map<String, int[]> crewBy = new HashMap<String, int[]>();
        final Map<String, int[]> wreckBy = new HashMap<String, int[]>();
        String wreckModule = "r_Module Ship";
        String[] crew = new String[]{"r_Bonecrew Mariner", "r_Bonecrew Mutineer"};
        int crewSize = 6;
        String captain = "r_Shroud Knight";
        float captainHealthMultiplier = 8.0f;
        String captainName = "Pirate Captain";
        int lootGold = 50000;
        String goldResource = "r_Gold";
        String[] treasureMaps = new String[]{"r_Small Treasure Map Item", "r_Treasure Map Item", "r_Large Treasure Map Item"};
        float deedChance = 0.35f;
        String[] deeds = new String[]{"r_House Deed_01", "r_House Deed_02", "r_House Deed_03", "r_House Deed_04", "r_House Deed_05"};
        int furnitureRolls = 3;
        float furnitureChance = 0.5f;
        String[] furniture = new String[]{"r_Bookshelf Item", "r_Large Bookshelf Item", "r_Bar Counter Item", "r_Large Bar Counter Item", "r_Cupboard Item", "r_Oak Cupboard Item", "r_Oak Table and Chairs Item", "r_Small Table and Chairs Item", "r_Carpet_01 Item", "r_Carpet_02 Item", "r_Carpet_03 Item", "r_Carpet_04 Item", "r_Tapestry Big_01 Item", "r_Tapestry Big_02 Item", "r_Tapestry Big_03 Item", "r_Tapestry Big_04 Item", "r_Mounted Bear Head Item", "r_Mounted Lion Head Item", "r_Mounted Minotaur Head Item", "r_Mounted Wolf Head Item", "r_Potted Palm Item", "r_Small Anvil Item", "r_Small Oven Item", "r_Small Workbench Item", "r_Small Enchantment Station Item", "r_Player House Safe Item", "r_Fountain Item", "r_Dragon Pillar Item", "r_Flame Carrier Statue Item", "r_Solar Sphere Item", "r_Weather Vane Item", "r_Small Golden Spire Item"};
        float respawnMinutes = 30.0f;
        float cleanupMinutes = 15.0f;
        float firstSpawnSeconds = 60.0f;
        float frameHz = 10.0f;

        Cfg() {
            this.crewBy.put("r_warship_04", new int[]{20, 25});
            this.crewBy.put("r_warship_01", new int[]{14, 18});
            this.crewBy.put("r_warship_02", new int[]{12, 16});
            this.crewBy.put("r_warship_03", new int[]{10, 13});
            this.wreckBy.put("r_warship_04", new int[]{30, 40});
            this.wreckBy.put("r_warship_01", new int[]{22, 30});
            this.wreckBy.put("r_warship_02", new int[]{20, 27});
            this.wreckBy.put("r_warship_03", new int[]{15, 21});
        }

        int[] crewOf(String string) {
            int[] nArray;
            int[] nArray2 = this.crewBy.get(string.toLowerCase(Locale.ROOT));
            if (nArray2 != null) {
                nArray = nArray2;
            } else {
                int[] nArray3 = new int[2];
                nArray3[0] = this.crewSize;
                nArray = nArray3;
                nArray3[1] = this.crewSize;
            }
            return nArray;
        }

        int[] wreckOf(String string) {
            int[] nArray;
            int[] nArray2 = this.wreckBy.get(string.toLowerCase(Locale.ROOT));
            if (nArray2 != null) {
                nArray = nArray2;
            } else {
                int[] nArray3 = new int[2];
                nArray3[0] = 15;
                nArray = nArray3;
                nArray3[1] = 20;
            }
            return nArray;
        }
    }
}

