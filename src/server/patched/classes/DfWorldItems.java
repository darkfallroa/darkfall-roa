// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.HostBridge;
import dfhost.world.WorldEditStore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class DfWorldItems {
    private static final Map<String, Drop> drops = new HashMap<String, Drop>();
    private static final Map<String, Drop> chests = new HashMap<String, Drop>();
    private static hdl factory;

    static void tick(WorldEditStore worldEditStore, long l) {
        guv guv2 = jej.gcl.bx(bvd.cVs.getOSGUID());
        if (guv2 == null) {
            return;
        }
        DfWorldItems.refresh(guv2, worldEditStore, l, "item", drops);
        DfWorldItems.refresh(guv2, worldEditStore, l, "chest", chests);
    }

    private static void refresh(guv guv2, WorldEditStore worldEditStore, long l, String string, Map<String, Drop> map2) {
        Object object;
        for (String string2 : new HashSet<String>(map2.keySet())) {
            object = map2.get(string2);
            if (((Drop)object).spec.equals(worldEditStore.data.getProperty(string + "." + string2))) continue;
            DfWorldItems.retire((exv)guv2, ((Drop)object).bag);
            map2.remove(string2);
        }
        if (worldEditStore.ids(string).size() > 128) {
            return;
        }
        for (String string2 : worldEditStore.ids(string)) {
            object = worldEditStore.data.getProperty(string + "." + string2);
            Drop drop = map2.get(string2);
            if (drop == null) {
                drop = new Drop();
                drop.spec = object;
                map2.put(string2, drop);
            }
            if (drop.bag != null) {
                if (jej.gcl.br(drop.bag) != null) continue;
                drop.bag = null;
                drop.ready = l + (long)Integer.parseInt(((String)object).split("\\|", -1)[1]) * 1000L;
            }
            if (drop.ready > l) continue;
            try {
                String[] stringArray = ((String)object).split("\\|", -1);
                boolean bl = "chest".equals(string);
                if (!(stringArray.length == 5 || bl && stringArray.length == 6)) {
                    throw new IllegalArgumentException("Invalid item placement");
                }
                if (!Boolean.parseBoolean(stringArray[stringArray.length - 1])) continue;
                int n = Integer.parseInt(stringArray[1]);
                if (n < 60 || n > 86400) {
                    throw new IllegalArgumentException("Item count or respawn out of bounds");
                }
                int n2 = DfWorldItems.rollQuantity(stringArray[3], bl);
                float[] fArray = WorldEditStore.coordinates(stringArray[0]);
                drop.bag = bl ? DfWorldItems.createChest((exv)guv2, string2, stringArray[2], n2, fArray, stringArray.length == 6 ? stringArray[4] : "selentine") : DfWorldItems.create((exv)guv2, stringArray[2], n2, fArray);
                HostBridge.hostLog("world-edit: " + string + " active " + string2 + " " + stringArray[2] + " x" + n2);
            }
            catch (RuntimeException runtimeException) {
                drop.ready = l + 60000L;
                HostBridge.hostLog("world-edit: " + string + " refused " + string2 + ": " + runtimeException);
            }
        }
    }

    static int rollQuantity(String string, boolean bl) {
        if (!string.matches(bl ? "[0-9]{1,3}(-[0-9]{1,3})?" : "[0-9]{1,3}")) {
            throw new IllegalArgumentException("Invalid item quantity");
        }
        String[] stringArray = string.split("-", -1);
        int n = Integer.parseInt(stringArray[0]);
        int n2 = Integer.parseInt(stringArray[stringArray.length - 1]);
        if (n < 1 || n2 < n) {
            throw new IllegalArgumentException("Invalid item quantity range");
        }
        return n == n2 ? n : ThreadLocalRandom.current().nextInt(n, n2 + 1);
    }

    private static SFGUID createChest(exv exv2, String string, String string2, int n, float[] fArray, String string3) {
        if (!string3.matches("selentine|veilron|neithal|leenspar|theyril|archaeus")) {
            throw new IllegalArgumentException("Unknown chest model");
        }
        int n2 = hsj.bvJ().getType(string2);
        if (n2 <= 0 || lft.Km(n2)) {
            throw new IllegalArgumentException("Chest reward is not lootable");
        }
        duc duc2 = new duc();
        duc2.setGUID(exv2.bk(bvd.cVs));
        duc2.ad(86400.0);
        duc2.S(lft.kYc);
        duc2.gn(true);
        eme eme2 = new eme();
        eme2.setType(1328);
        eme2.ib(string.replace('_', ' '));
        duc2.aup().d((dsy)eme2);
        kbz kbz2 = (kbz)jqf.a((SFMeshObjectConstants.MeshTypes)SFMeshObjectConstants.MeshTypes.MESH_FOR_CORPSE);
        kbz2.setGUID(exv2.bk(duc2.getGUID()));
        kbz2.setFileName("prop/all/chests_metal/chest_interactive_" + string3 + "_01.xml");
        kbz2.setPosition(new SFVector3(fArray[0], fArray[1], fArray[2]));
        kbz2.nw(true);
        duc2.b((bdf)kbz2);
        le le2 = new le();
        le2.setGUID(exv2.bk(duc2.getGUID()));
        le2.setObjectType(95);
        le2.ya(1);
        le2.d(SFInventoryConstants.InventoryType.INVENTORY_LOOT_MONSTER);
        duc2.eR().setGUID(exv2.bk(duc2.getGUID()));
        duc2.eR().a((kna)le2);
        ArrayList<ft> arrayList = new ArrayList<ft>();
        DfWorldGeneratorLoot.append(arrayList, n2, n, lft.Kr(n2));
        duc2.b(arrayList.toArray(new ft[arrayList.size()]));
        try {
            exv2.a((kof)duc2);
            if (exv2.br(duc2.getGUID()) != duc2 || duc2.eR().rK() == null) {
                throw new IllegalStateException("Chest inventory failed to initialize");
            }
            return duc2.getGUID();
        }
        catch (RuntimeException runtimeException) {
            DfWorldItems.retire(exv2, duc2.getGUID());
            throw runtimeException;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static SFGUID create(exv exv2, String string, int n, float[] fArray) {
        gcu gcu2;
        int n2 = hsj.bvJ().getType(string);
        if (n2 <= 0 || !(hsj.bvJ().pi(n2) instanceof cex)) {
            throw new IllegalArgumentException("Unknown item");
        }
        if (factory == null) {
            factory = new hdl(true);
        }
        if ((gcu2 = factory.E(n2, true)) == null || gcu2.baX() == null || gcu2.baX().Jq() != SFMeshObjectConstants.MeshTypes.MESH_FOR_ITEM || gcu2.aup().jt(1104) == null) {
            throw new IllegalArgumentException("No inventory item template");
        }
        DfRoa64DroppedItem dfRoa64DroppedItem = DfRoa64DroppedItem.create(exv2, string);
        dfRoa64DroppedItem.ad(86400.0);
        dfRoa64DroppedItem.bu().setPosition(new SFVector3(fArray[0], fArray[1], fArray[2]));
        buk buk2 = new buk();
        buk2.setGUID(exv2.DT());
        buk2.S(n2);
        buk2.aa(n);
        buk2.a(((cex)hsj.bvJ().pi(n2)).zr());
        efr efr2 = new efr();
        efr2.setType(1104);
        efr2.cL(DfTalismans.unitWeight(n2) * (float)n);
        buk2.c((dsy)efr2);
        DfTalismans.prepare((jyq)buk2);
        gcu gcu3 = DfTalismans.rewardPhysical(buk2);
        boolean bl = false;
        try {
            exv2.a((kof)dfRoa64DroppedItem);
            if (!(dfRoa64DroppedItem.eR().rK() instanceof gxu) || !dfRoa64DroppedItem.eR().rK().isInitialized()) {
                throw new IllegalStateException("Pickup inventory failed to initialize");
            }
            DfTalismans.registerReward(exv2, gcu3);
            gxu gxu2 = (gxu)dfRoa64DroppedItem.eR().rK();
            gxu2.x(buk2);
            boolean bl2 = bl = gxu2.e(buk2.getGUID()) != null;
            if (!bl) {
                throw new IllegalStateException("Pickup inventory rejected item");
            }
            SFGUID sFGUID = dfRoa64DroppedItem.getGUID();
            return sFGUID;
        }
        finally {
            if (!bl) {
                DfTalismans.discardReward(exv2, gcu3);
                DfWorldItems.retire(exv2, dfRoa64DroppedItem.getGUID());
            }
        }
    }

    private static void retire(exv exv2, SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        kof kof2 = jej.gcl.br(sFGUID);
        if (kof2 instanceof duc) {
            duc duc2 = (duc)kof2;
            if (duc2.eR() != null) {
                exv2.bv(duc2.eR().getGUID());
            }
            exv2.bv(sFGUID);
        }
    }

    private DfWorldItems() {
    }

    private static final class Drop {
        String spec;
        SFGUID bag;
        long ready;

        private Drop() {
        }
    }
}

