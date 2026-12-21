// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.HostBridge;
import dfhost.loot.LootBoxTable;
import dfhost.loot.TalismanRolls;
import java.io.ByteArrayInputStream;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.WeakHashMap;
import spenefett.util.SFGUID;

public final class DfTalismans {
    private static TalismanRolls rules;
    private static hdl rewardFactory;
    private static final Random random;
    private static final Map<SFGUID, WeakReference<buk>> inventoryItems;
    private static final Map<SFGUID, WeakReference<gcu>> physicalItems;

    private static boolean enabled() {
        return "roa64".equals(System.getProperty("dfhost.clientProfile"));
    }

    public static int[] clientTypes(int[] nArray) {
        if (!DfTalismans.enabled()) {
            return nArray;
        }
        LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<Integer>();
        for (int n2 : nArray) {
            linkedHashSet.add(n2);
        }
        for (int n2 : TalismanRolls.TYPES) {
            linkedHashSet.add(n2);
        }
        int[] nArray2 = new int[linkedHashSet.size()];
        int n = 0;
        Iterator iterator = linkedHashSet.iterator();
        while (iterator.hasNext()) {
            int n2;
            n2 = (Integer)iterator.next();
            nArray2[n++] = n2;
        }
        return nArray2;
    }

    public static void registerTypes(Map map2, Map map3) {
        Object object;
        int n;
        if (!DfTalismans.enabled()) {
            return;
        }
        if (TalismanRolls.TYPES.length != TalismanRolls.NAMES.length) {
            throw new IllegalStateException("Incomplete talisman metadata");
        }
        for (n = 0; n < TalismanRolls.TYPES.length; ++n) {
            object = map2.get(TalismanRolls.TYPES[n]);
            Object v = map3.get(TalismanRolls.NAMES[n].toLowerCase(Locale.ROOT));
            if (!(object == null || object instanceof emx && ((emx)object).eDf == 2 && ((emx)object).Name.equals(TalismanRolls.NAMES[n]))) {
                throw new IllegalStateException("Talisman attribute ID collision: " + TalismanRolls.TYPES[n]);
            }
            if (v == null || v instanceof emx && ((emx)v).Type == TalismanRolls.TYPES[n]) continue;
            throw new IllegalStateException("Talisman attribute name collision: " + TalismanRolls.NAMES[n]);
        }
        for (n = 0; n < TalismanRolls.TYPES.length; ++n) {
            if (map2.containsKey(TalismanRolls.TYPES[n])) continue;
            object = new emx(TalismanRolls.TYPES[n], TalismanRolls.NAMES[n], 2, false, false);
            map2.put(((emx)object).Type, object);
            map3.put(((emx)object).Name.toLowerCase(Locale.ROOT), object);
        }
    }

    private static TalismanRolls rules() throws Exception {
        if (rules == null) {
            try (ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream("<SlayerConfig><TalismanBands>0|1,4|2,6|4,9|6,12|9,18;1|2,5|4,9|7,14|11,20|16,28;2|1,4|2,6|4,9|6,12|9,18;3|3,6|3,9|6,12|9,15|12,18;4|1,2|2,4|3,6|5,9|7,13;5|1,3|2,5|4,8|6,11|9,15;6|2,4|3,6|5,8|7,11|9,15;7|2,4|3,6|5,8|7,11|9,15;8|2,4|3,6|5,8|7,11|9,15;9|2,4|3,6|5,8|7,11|9,15;10|3,6|5,10|8,15|12,21|16,28;11|1,4|2,7|4,11|7,15|11,20;12|1,1|1,2|1,3|2,4|2,5;13|1,2|1,3|2,4|3,5|4,7;14|1,2|1,3|2,4|3,5|4,6;15|5,15|8,22|15,28|22,34|28,40;16|0,0|0,0|1,1|1,2|1,3;17|0,0|0,0|0,0|0,0|1,3;18|0.3,1|0.5,1.5|1,2.2|1.5,3|2.2,4;19|1,2|1,3|2,4|2,5|3,6;20|5,15|8,22|15,28|22,34|28,40;21|2,8|4,12|8,17|12,22|17,30;22|1,3|2,4|3,6|4,8|6,12;23|1,1|1,1|1,2|1,2|1,2;24|5,15|8,22|15,28|22,34|28,40;25|3,10|5,14|10,19|14,24|19,30;26|1,1|1,1|1,1|1,1|1,2;27|1,1|1,2|1,2|1,3|2,3;28|1,2|1,3|2,4|3,5|4,6;29|5,15|8,22|15,28|22,34|28,40;30|1,1|1,2|1,2|1,3|2,4;31|0.2,0.7|0.4,1.1|0.7,1.6|1.1,2.3|1.6,3.2;32|0.2,0.7|0.4,1.1|0.7,1.6|1.1,2.3|1.6,3.2;33|0.2,0.7|0.4,1.1|0.7,1.6|1.1,2.3|1.6,3.2;34|0.2,0.7|0.4,1.1|0.7,1.6|1.1,2.3|1.6,3.2;35|0.2,0.7|0.4,1.1|0.7,1.6|1.1,2.3|1.6,3.2;36|0.4,1.3|0.7,2|1.3,2.9|2,4.1|2.9,5.8;37|0.4,1.3|0.7,2|1.3,2.9|2,4.1|2.9,5.8;38|0.3,0.9|0.5,1.5|0.9,2.1|1.5,3.1|2.1,4.3;39|0.4,1.3|0.7,2|1.3,2.9|2,4.1|2.9,5.8;40|0.4,1.3|0.7,2|1.3,2.9|2,4.1|2.9,5.8;41|0.4,1.3|0.7,2|1.3,2.9|2,4.1|2.9,5.8;42|0.4,1.3|0.7,2|1.3,2.9|2,4.1|2.9,5.8;43|0.2,0.7|0.4,1.1|0.7,1.6|1.1,2.3|1.6,3.2;44|0.2,0.7|0.4,1.1|0.7,1.6|1.1,2.3|1.6,3.2;45|0.2,0.7|0.4,1.1|0.7,1.6|1.1,2.3|1.6,3.2;46|0.2,0.7|0.4,1.1|0.7,1.6|1.1,2.3|1.6,3.2;47|0.2,0.7|0.4,1.1|0.7,1.6|1.1,2.3|1.6,3.2;48|0.2,0.7|0.4,1.1|0.7,1.6|1.1,2.3|1.6,3.2;49|0.2,0.7|0.4,1.1|0.7,1.6|1.1,2.3|1.6,3.2;50|0.4,1.3|0.7,2|1.3,2.9|2,4.1|2.9,5.8;51|0.4,1.3|0.7,2|1.3,2.9|2,4.1|2.9,5.8;52|0.3,0.9|0.5,1.5|0.9,2.1|1.5,3.1|2.1,4.3;53|0.4,1.3|0.7,2|1.3,2.9|2,4.1|2.9,5.8;54|0.4,1.3|0.7,2|1.3,2.9|2,4.1|2.9,5.8;55|0.4,1.3|0.7,2|1.3,2.9|2,4.1|2.9,5.8;56|0.4,1.3|0.7,2|1.3,2.9|2,4.1|2.9,5.8;57|0.2,0.7|0.4,1.1|0.7,1.6|1.1,2.3|1.6,3.2;58|0.2,0.7|0.4,1.1|0.7,1.6|1.1,2.3|1.6,3.2;59|1,3|2,4|3,6|4,8|6,12;60|2,3|3,4|4,6|5,7|6,8;61|1,1|1,2|2,3|2,4|3,5;62|5,8|6,10|8,12|10,15|12,18</TalismanBands><TalismanStatRules>0|1|10|2;2|1|10|2;3|1|10|2;11|1|10|2;12|1|10|2;13|1|10|2;14|1|10|2;15|1|10|2;16|4|3|2;17|5|1|5;18|1|10|2;19|4|10|2;20|1|10|2;21|1|10|2;22|1|10|2;23|5|10|2;24|1|10|2;25|1|10|2;26|4|10|2;27|3|10|2;28|2|10|2;29|1|10|2;30|4|10|2;31|1|10|2;32|1|10|2;33|1|10|2;34|1|10|2;35|1|10|2;36|1|10|2;37|1|10|2;38|1|10|2;39|1|10|2;40|1|10|2;41|1|10|2;42|1|10|2;43|1|10|2;44|1|10|2;45|1|10|2;46|1|10|2;47|1|10|2;48|1|10|2;49|1|10|2;50|1|10|2;51|1|10|2;52|1|10|2;53|1|10|2;54|1|10|2;55|1|10|2;56|1|10|2;57|1|10|2;58|1|10|2;59|1|10|2;60|1|10|2;61|2|10|2;62|3|10|2</TalismanStatRules></SlayerConfig>".getBytes(StandardCharsets.UTF_8));){
                rules = new TalismanRolls(byteArrayInputStream);
            }
        }
        return rules;
    }

    public static void prepare(jyq jyq2) {
        Object object;
        if (!DfTalismans.enabled() || !(jyq2 instanceof buk)) {
            return;
        }
        buk buk2 = (buk)jyq2;
        if (buk2.br() < 905570 || buk2.br() > 905574) {
            return;
        }
        if (buk2.getGUID() != null) {
            gcu gcu2;
            inventoryItems.put(buk2.getGUID(), new WeakReference<buk>(buk2));
            object = physicalItems.get(buk2.getGUID());
            gcu gcu3 = gcu2 = object == null ? null : (gcu)((Object)((Reference)object).get());
            if (gcu2 != null && gcu2.br() == buk2.br() && DfTalismans.hasStats(gcu2)) {
                DfTalismans.copyToInventory(gcu2, buk2);
                return;
            }
        }
        for (int n : TalismanRolls.TYPES) {
            if (buk2.js(n) == null) continue;
            return;
        }
        try {
            object = DfTalismans.rules().roll(buk2.br() - 905569, random);
            for (Map.Entry entry : object.entrySet()) {
                efr efr2 = new efr();
                efr2.setType(((Integer)entry.getKey()).intValue());
                efr2.cL(((Float)entry.getValue()).floatValue());
                buk2.c((dsy)efr2);
            }
        }
        catch (Exception exception) {
            throw new IllegalStateException("Talisman creation needs its recovered stat rules", exception);
        }
    }

    private static boolean hasStats(gcu gcu2) {
        for (int n : TalismanRolls.TYPES) {
            if (gcu2.aup().js(n) == null) continue;
            return true;
        }
        return false;
    }

    private static void copyToInventory(gcu gcu2, buk buk2) {
        for (int n : TalismanRolls.TYPES) {
            dsy dsy2;
            if (buk2.js(n) != null) {
                buk2.removeAttribute(n);
            }
            if ((dsy2 = gcu2.aup().js(n)) == null) continue;
            buk2.c(dsy2.FE());
        }
    }

    public static void preparePhysical(gcu gcu2) {
        buk buk2;
        if (!DfTalismans.enabled() || gcu2 == null || !gcu2.isServerObject() || gcu2.br() < 905570 || gcu2.br() > 905574) {
            return;
        }
        SFGUID sFGUID = gcu2.getGUID();
        WeakReference<buk> weakReference = sFGUID == null ? null : inventoryItems.get(sFGUID);
        buk buk3 = buk2 = weakReference == null ? null : (buk)weakReference.get();
        if (buk2 != null && buk2.br() != gcu2.br()) {
            throw new IllegalStateException("Talisman identity changed");
        }
        try {
            if (!DfTalismans.hasStats(gcu2)) {
                if (buk2 != null) {
                    DfTalismans.prepare((jyq)buk2);
                    for (int n : TalismanRolls.TYPES) {
                        dsy dsy2 = buk2.js(n);
                        if (dsy2 == null) continue;
                        gcu2.aup().d(dsy2.FE());
                    }
                } else {
                    for (Map.Entry<Integer, Float> entry : DfTalismans.rules().roll(gcu2.br() - 905569, random).entrySet()) {
                        efr efr2 = new efr();
                        efr2.setType(entry.getKey().intValue());
                        efr2.cL(entry.getValue().floatValue());
                        gcu2.aup().d((dsy)efr2);
                    }
                }
            }
            if (sFGUID != null) {
                physicalItems.put(sFGUID, new WeakReference<gcu>(gcu2));
            }
            if (buk2 != null) {
                DfTalismans.copyToInventory(gcu2, buk2);
            }
        }
        catch (Exception exception) {
            throw new IllegalStateException("Talisman physical stats could not initialize", exception);
        }
    }

    public static boolean sealed(int n) {
        return DfTalismans.enabled() && n >= 905575 && n <= 905579;
    }

    static gcu rewardPhysical(buk buk2) {
        gcu gcu2;
        if (!DfTalismans.enabled() || buk2.br() < 905570 || buk2.br() > 905574) {
            return null;
        }
        if (rewardFactory == null) {
            rewardFactory = new hdl(true);
        }
        if ((gcu2 = rewardFactory.E(buk2.br(), true)) == null) {
            throw new IllegalStateException("Talisman resource template unavailable");
        }
        DfTalismans.prepareReward(gcu2, buk2);
        return gcu2;
    }

    static void prepareReward(gcu gcu2, buk buk2) {
        if (gcu2 == null || !gcu2.isServerObject() || gcu2.isInitialized() || gcu2.br() != buk2.br() || buk2.br() < 905570 || buk2.br() > 905574 || buk2.getGUID() == null || buk2.eo() != 1) {
            throw new IllegalArgumentException("Invalid talisman reward resource");
        }
        DfTalismans.prepare((jyq)buk2);
        gcu2.setGUID(buk2.getGUID());
        gcu2.aa(1);
        for (int n : TalismanRolls.TYPES) {
            dsy dsy2 = buk2.js(n);
            if (dsy2 == null) continue;
            gcu2.aup().d(dsy2.FE());
        }
        DfTalismans.preparePhysical(gcu2);
    }

    static void registerReward(exv exv2, gcu gcu2) {
        if (gcu2 == null) {
            return;
        }
        if (exv2.br(gcu2.getGUID()) != null) {
            throw new IllegalStateException("Reward resource GUID already registered");
        }
        exv2.a((kof)gcu2);
        if (exv2.br(gcu2.getGUID()) != gcu2) {
            throw new IllegalStateException("Reward resource registration failed");
        }
    }

    static void discardReward(exv exv2, gcu gcu2) {
        if (gcu2 != null && exv2.br(gcu2.getGUID()) == gcu2) {
            exv2.bv(gcu2.getGUID());
        }
    }

    public static fln wireParams(int n) {
        if (n == 990470) {
            int[] nArray = new int[]{1328, 1104, 1232, 1234, 4100};
            return new fln(nArray, (int[])nArray.clone(), false, false);
        }
        if (!DfTalismans.enabled() || n < 905570 || n > 905574) {
            return null;
        }
        int[] nArray = new int[TalismanRolls.TYPES.length + 3];
        nArray[0] = 1328;
        nArray[1] = 1104;
        nArray[2] = 4100;
        System.arraycopy(TalismanRolls.TYPES, 0, nArray, 3, TalismanRolls.TYPES.length);
        return new fln(nArray, (int[])nArray.clone(), false, false);
    }

    public static float unitWeight(int n) {
        return DfTalismans.enabled() && n >= 905570 && n <= 905579 ? 0.1f : lft.yb(n);
    }

    public static boolean identify(beo beo2, gxu gxu2, buk buk2) {
        keb keb2;
        keb keb3 = keb2 = beo2.iH() == null ? null : beo2.iH().LI();
        if (keb2 == null || !keb2.isAlive() || beo2.Kw() == null || buk2.eo() != 1 || !gxu2.ccX().ix(buk2.getGUID())) {
            return false;
        }
        try {
            DfTalismans.rules();
            int n = buk2.br() - 5;
            String string = hsj.bvJ().getName(n);
            if (string == null) {
                throw new IllegalStateException("Missing identified talisman");
            }
            LootBoxTable.Reward reward = new LootBoxTable.Reward(string, 1);
            boolean bl = DfLootBoxes.exchange(beo2, gxu2, buk2, new LootBoxTable.Reward[]{reward});
            DfFigurinePlacement.say((Object)beo2, bl ? "The seal breaks: " + string.substring(2) + "." : "The talisman could not be delivered. Its seal was kept.");
            return bl;
        }
        catch (Exception exception) {
            HostBridge.hostLog("talisman: identification failed: " + exception);
            DfFigurinePlacement.say((Object)beo2, "The talisman could not be identified. Its seal was kept.");
            return false;
        }
    }

    private DfTalismans() {
    }

    static {
        random = new SecureRandom();
        inventoryItems = new WeakHashMap<SFGUID, WeakReference<buk>>();
        physicalItems = new WeakHashMap<SFGUID, WeakReference<gcu>>();
    }
}

