// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.HostBridge;
import dfhost.services.GmSpawnSupport;
import dfhost.terrain.WorldEditNavigation;
import dfhost.world.SpawnGenerator;
import dfhost.world.WorldEditStore;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator;
import spenefett.gamelogic.framework.objectspace.SFSystemObjectSpace;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class DfWorldSpawns {
    private static long checked;
    private static long stamp;
    private static final Map<String, List<DfWorldSpawnpoint>> points;
    private static final Map<String, String> specs;
    private static final Properties status;
    private static final Map<String, Long> retry;
    private static final Map<String, String> refused;
    private static final Map<String, String> refusedSpecs;

    static boolean monsterType(int n) {
        if (n <= 0 || !hsj.bvJ().isDescendant(n, lft.kYd) || hsj.bvJ().isDescendant(n, lft.kXT)) {
            return false;
        }
        for (String string : new String[]{"r_Pets", "r_Pets Flying"}) {
            int n2 = hsj.bvJ().getType(string);
            if (n2 <= 0 || n != n2 && !hsj.bvJ().isDescendant(n, n2)) continue;
            return false;
        }
        return true;
    }

    private static void retire(String string) {
        List<DfWorldSpawnpoint> list = points.remove(string);
        if (list != null) {
            for (DfWorldSpawnpoint dfWorldSpawnpoint : list) {
                dfWorldSpawnpoint.retire();
            }
        }
        specs.remove(string);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    public static void tick() throws Exception {
        Serializable serializable;
        Object object;
        void var9_14;
        Object object22;
        Object object32;
        if (!"roa64".equals(System.getProperty("dfhost.clientProfile"))) {
            return;
        }
        String string = System.getProperty("dfhost.worldEdit.file");
        if (string == null) {
            return;
        }
        long l = System.currentTimeMillis();
        if (l < checked) {
            return;
        }
        checked = l + 500L;
        if (jej.gcl == null || jej.gcl.bx(bvd.cVt) == null) {
            return;
        }
        guv guv2 = jej.gcl.bx(bvd.cUN);
        if (!(guv2 instanceof ipe) || ((ipe)guv2).kxp != SFSystemObjectSpace.States.STATE_SYNCHRONIZING) {
            return;
        }
        DfWorldAirProbe.tick();
        try {
            DfWorldGeneratorLoot.flush();
        }
        catch (IOException iOException) {
            HostBridge.hostLog("world-edit: generator loot registry could not be written: " + iOException);
        }
        File file = new File(string);
        long l2 = file.lastModified();
        if (l2 == stamp) {
            boolean bl = false;
            for (List<DfWorldSpawnpoint> object4 : points.values()) {
                for (Object object32 : object4) {
                    if (jej.gcl != null && jej.gcl.br(object32.getGUID()) == object32) continue;
                    bl = true;
                }
            }
            if (!bl) {
                return;
            }
            stamp = -1L;
            for (String string2 : new HashSet<String>(points.keySet())) {
                boolean bl2 = false;
                for (Object object22 : points.get(string2)) {
                    if (jej.gcl.br(object22.getGUID()) == object22) continue;
                    bl2 = true;
                }
                if (!bl2) continue;
                DfWorldSpawns.retire(string2);
            }
        }
        WorldEditStore worldEditStore = new WorldEditStore(file);
        worldEditStore.load();
        Iterator<String> iterator = worldEditStore.ids("spawn");
        for (String string3 : new HashSet<String>(points.keySet())) {
            if (iterator.contains(string3) && worldEditStore.data.getProperty("spawn." + string3).equals(specs.get(string3))) continue;
            DfWorldSpawns.retire(string3);
        }
        status.clear();
        boolean bl = false;
        Iterator iterator2 = iterator.iterator();
        while (iterator2.hasNext()) {
            object32 = (String)iterator2.next();
            object22 = new SpawnGenerator(worldEditStore.data.getProperty("spawn." + (String)object32));
            if (!((SpawnGenerator)object22).enabled) continue;
            var9_14 += ((SpawnGenerator)object22).count;
        }
        if (var9_14 > 256) {
            throw new IllegalArgumentException("Custom generator population exceeds 256 monsters");
        }
        boolean bl3 = false;
        object32 = iterator.iterator();
        while (object32.hasNext()) {
            Object object4;
            Object object5;
            object22 = (String)object32.next();
            if (points.containsKey(object22)) continue;
            object = worldEditStore.data.getProperty("spawn." + (String)object22);
            if (((String)object).equals(refusedSpecs.get(object22)) && retry.containsKey(object22) && l < retry.get(object22)) {
                status.setProperty((String)object22, refused.get(object22));
                bl3 = true;
                continue;
            }
            serializable = new ArrayList();
            try {
                SpawnGenerator throwable = new SpawnGenerator((String)object);
                object5 = null;
                if (throwable.enabled) {
                    int n;
                    object4 = new float[throwable.count][];
                    for (n = 0; n < ((DfWorldSpawnpoint)object4).length; ++n) {
                        object4[n] = (DfWorldSpawnpoint)throwable.candidate(n);
                    }
                    n = hsj.bvJ().getType(throwable.resource);
                    if (!DfWorldSpawns.monsterType(n)) {
                        throw new IllegalArgumentException("Choose a hostile monster, not a pet or aquatic creature");
                    }
                    if (hsj.bvJ().isDescendant(n, lft.kXX)) {
                        object5 = GmSpawnSupport.prepareAir(throwable.position[0], throwable.position[1], throwable.position[2], throwable.radius);
                    } else {
                        GmSpawnSupport.prepareAuthoring(throwable.position[0], throwable.position[1], throwable.position[2], throwable.radius, (float[][])object4);
                    }
                }
                if (throwable.enabled) {
                    for (int i = 0; i < throwable.count; ++i) {
                        float[] fArray = throwable.candidate(i);
                        String string4 = (String)object22 + "_" + i;
                        DfWorldSpawnpoint dfWorldSpawnpoint = DfWorldSpawns.create(string4, WorldEditStore.position(fArray[0], fArray[1], fArray[2]) + "|" + throwable.seconds + "|" + throwable.resource, (String)object5);
                        dfWorldSpawnpoint.lootGenerator = object22;
                        dfWorldSpawnpoint.lootSlot = string4;
                        serializable.add(dfWorldSpawnpoint);
                    }
                }
                points.put((String)object22, (List<DfWorldSpawnpoint>)((Object)serializable));
                specs.put((String)object22, (String)object);
                retry.remove(object22);
                refused.remove(object22);
                refusedSpecs.remove(object22);
                status.setProperty((String)object22, throwable.enabled ? "Active: " + serializable.size() + " monster slots, " + throwable.seconds + "s respawn" : "Disabled");
                HostBridge.hostLog("world-edit: AI generator active " + (String)object22 + " slots=" + serializable.size());
            }
            catch (WorldEditNavigation.Preparing preparing) {
                status.setProperty((String)object22, "Preparing terrain navigation...");
                bl3 = true;
            }
            catch (Exception exception) {
                object5 = serializable.iterator();
                while (object5.hasNext()) {
                    object4 = (DfWorldSpawnpoint)((Object)object5.next());
                    object4.retire();
                }
                object5 = "Refused: " + String.valueOf(exception.getMessage()).replace('|', ' ');
                status.setProperty((String)object22, (String)object5);
                refused.put((String)object22, (String)object5);
                refusedSpecs.put((String)object22, (String)object);
                retry.put((String)object22, l + 30000L);
                HostBridge.hostLog("world-edit: AI spawn refused " + (String)object22 + ": " + exception);
                bl3 = true;
            }
        }
        object32 = iterator.iterator();
        while (object32.hasNext()) {
            object22 = (String)object32.next();
            if (status.containsKey(object22) || !points.containsKey(object22)) continue;
            status.setProperty((String)object22, points.get(object22).isEmpty() ? "Disabled" : "Active: " + points.get(object22).size() + " monster slots");
        }
        status.setProperty("updated", Long.toString(l));
        status.setProperty("source.modified", Long.toString(l2));
        object32 = new File(file.getParentFile(), "world_edit_status.properties").toPath();
        object22 = Files.createTempFile(object32.getParent(), "world-ai-", ".tmp", new FileAttribute[0]);
        try {
            object = Files.newOutputStream((Path)object22, new OpenOption[0]);
            serializable = null;
            try {
                status.store((OutputStream)object, "AI generator validation");
            }
            catch (Throwable throwable) {
                serializable = throwable;
                throw throwable;
            }
            finally {
                if (object != null) {
                    if (serializable != null) {
                        try {
                            ((OutputStream)object).close();
                        }
                        catch (Throwable throwable) {
                            ((Throwable)serializable).addSuppressed(throwable);
                        }
                    } else {
                        ((OutputStream)object).close();
                    }
                }
            }
            Files.move((Path)object22, (Path)object32, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        }
        finally {
            Files.deleteIfExists((Path)object22);
        }
        stamp = bl3 ? -1L : l2;
    }

    static DfWorldSpawnpoint create(String string, String string2) throws Exception {
        return DfWorldSpawns.create(string, string2, null);
    }

    static DfWorldSpawnpoint create(String string, String string2, String string3) throws Exception {
        Object object;
        String string4;
        auo auo2;
        String[] stringArray = string2.split("\\|", -1);
        if (stringArray.length != 3) {
            throw new IllegalArgumentException("Invalid spawn record");
        }
        float[] fArray = WorldEditStore.coordinates(stringArray[0]);
        SFVector3 sFVector3 = new SFVector3(fArray[0], fArray[1], fArray[2]);
        int n = Integer.parseInt(stringArray[1]);
        if (n < 60 || n > 86400) {
            throw new IllegalArgumentException("Invalid respawn interval");
        }
        String string5 = stringArray[2];
        int n2 = hsj.bvJ().getType(string5);
        if (!DfWorldSpawns.monsterType(n2)) {
            throw new IllegalArgumentException("Not a supported hostile land or flying monster");
        }
        boolean bl = hsj.bvJ().isDescendant(n2, lft.kXX);
        if (!hsj.bwl().containsKey(n2)) {
            keo.qg((String)string5);
        }
        if ((auo2 = (auo)hsj.bwl().get(n2)) == null || !auo2.isValid()) {
            throw new IllegalArgumentException("Missing monster server definition");
        }
        if (bl) {
            string4 = string3 == null ? GmSpawnSupport.prepareAir(sFVector3.x, sFVector3.y, sFVector3.z, 0.0f) : string3;
            sFVector3.y += 35.0f;
        } else {
            object = GmSpawnSupport.authoringGround(sFVector3.x, sFVector3.y, sFVector3.z);
            if (object == null) {
                throw new IllegalArgumentException("No exact navigation ground at saved position; no monster created");
            }
            string4 = object[0];
            sFVector3.y = Float.parseFloat(object[1]);
            if (((String[])object).length >= 4) {
                sFVector3.x = Float.parseFloat(object[2]);
                sFVector3.z = Float.parseFloat(object[3]);
            }
        }
        object = new DfWorldSpawnpoint(sFVector3);
        fro fro2 = jej.gcl.bt(bvd.cVt);
        SFGUID sFGUID = fro2.DT();
        fro2.ho(sFGUID);
        object.setGUID(sFGUID);
        object.setName("worldedit_dungeon_" + string);
        object.setObjectDescriptionFilename("worldedit_" + string);
        object.setPosition(sFVector3);
        object.setRadius(bl ? 500.0f : 100.0f);
        object.fr((float)n / 60.0f);
        object.fq((float)n / 60.0f);
        object.an(0.1);
        object.pI(1);
        object.pH(1);
        HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
        hashMap.put(string5, 100);
        object.k(hashMap);
        object.hI(string4);
        object.b(bl ? SFAINavMeshGenerator.SFAINavMeshType.AIR : SFAINavMeshGenerator.SFAINavMeshType.NORMAL);
        jej.gcl.bx(bvd.cVt).a((kof)object);
        return object;
    }

    static {
        stamp = -1L;
        points = new HashMap<String, List<DfWorldSpawnpoint>>();
        specs = new HashMap<String, String>();
        status = new Properties();
        retry = new HashMap<String, Long>();
        refused = new HashMap<String, String>();
        refusedSpecs = new HashMap<String, String>();
    }
}

