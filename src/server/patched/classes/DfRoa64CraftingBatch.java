// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import spenefett.gamelogic.framework.object.session.SFSessionConstants;

public final class DfRoa64CraftingBatch {
    private static Map<String, Float> times;
    private static int traces;

    private DfRoa64CraftingBatch() {
    }

    public static boolean active() {
        return "roa64".equals(System.getProperty("dfhost.clientProfile"));
    }

    public static int count(kor kor2) {
        if (!DfRoa64CraftingBatch.active() || !(kor2 instanceof lzt)) {
            return 1;
        }
        int n = ((loa)kor2).cnW().dBE;
        if (n < 0 || n > 100) {
            throw new IllegalArgumentException("Invalid craft batch count");
        }
        return n + 1;
    }

    public static int units(int n, kor kor2) {
        long l = (long)n * (long)DfRoa64CraftingBatch.count(kor2);
        if (l < 0L || l > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("Craft ingredient overflow");
        }
        return (int)l;
    }

    public static float xp(float f, kor kor2) {
        return f * (float)DfRoa64CraftingBatch.count(kor2);
    }

    public static hou[] ingredients(hou[] houArray, kor kor2) {
        if (DfRoa64CraftingBatch.count(kor2) == 1 || houArray == null) {
            return houArray;
        }
        hou[] houArray2 = new hou[houArray.length];
        for (int i = 0; i < houArray2.length; ++i) {
            houArray2[i] = houArray[i].btL();
            houArray2[i].jW = DfRoa64CraftingBatch.units(houArray2[i].jW, kor2);
        }
        return houArray2;
    }

    public static void completed(kor kor2) {
        if (!DfRoa64CraftingBatch.active()) {
            return;
        }
        int n = DfRoa64CraftingBatch.count(kor2);
        if (kor2.aty().bWI() instanceof beo) {
            aax aax2 = euj.aN((int)kor2.gQ(), (int)((loa)kor2).cnW().dBD);
            if (aax2 != null) {
                DfTownProjects.action((beo)((Object)kor2.aty().bWI()), "craft", aax2.getResourceName(), aax2.eo() * n);
            }
            if (aax2 != null) {
                for (hou hou2 : aax2.Ingredients) {
                    if (hou2.ResourceType != hsj.bvJ().getType("r_Gold")) continue;
                    DfRoa64Wallet.reply((beo)((Object)kor2.aty().bWI()));
                    break;
                }
            }
        }
        ((loa)kor2).cnW().dBE = 0;
        if (traces++ < 24) {
            dkh.c((int)3, (String)"Roa64CraftingBatch", (String)("Completed " + n + " recipe executions for " + kor2.getName()));
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static synchronized Map<String, Float> times() {
        if (times != null) {
            return times;
        }
        HashMap<String, Float> hashMap = new HashMap<String, Float>();
        File file = new File(System.getProperty("dfhost.dataRoot"), "roa64-crafting-durations.tsv");
        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader((InputStream)new FileInputStream(file), "UTF-8"));){
            String string;
            while ((string = bufferedReader.readLine()) != null) {
                String[] stringArray = string.split("\t");
                if (stringArray.length != 3) {
                    throw new IOException("Invalid duration record");
                }
                float f = Float.parseFloat(stringArray[2]);
                if (!(f > 0.0f) || Float.isInfinite(f)) {
                    throw new IOException("Invalid duration");
                }
                hashMap.put(DfRoa64CraftingBatch.key(stringArray[0], stringArray[1]), Float.valueOf(f));
            }
        }
        catch (IOException iOException) {
            throw new IllegalStateException("Missing validated RoA crafting durations", iOException);
        }
        times = hashMap;
        return times;
    }

    public static float timer(float f, kor kor2, boolean bl) {
        if (!DfRoa64CraftingBatch.active() || !(kor2 instanceof lzt)) {
            return f;
        }
        aax aax2 = euj.aN((int)kor2.gQ(), (int)((loa)kor2).cnW().dBD);
        if (aax2 == null) {
            return f;
        }
        return DfRoa64CraftingBatch.instantTicket();
    }

    public static float estimate(float f, kor kor2, aax aax2) {
        return !DfRoa64CraftingBatch.active() || !(kor2 instanceof lzt) ? f : 0.0f;
    }

    static float instantTicket() {
        return 0.001f;
    }

    private static float timer(float f, kor kor2, aax aax2, boolean bl) {
        Float f2 = DfRoa64CraftingBatch.times().get(DfRoa64CraftingBatch.key(kor2.getName(), hsj.bvJ().getName(aax2.br())));
        float f3 = f2 == null ? aax2.rn() : f2.floatValue();
        boolean bl2 = false;
        if (kor2.aty().bWI() instanceof beo) {
            cbg cbg2 = ((beo)((Object)kor2.aty().bWI())).Kv().c(SFSessionConstants.SessionTypes.SESSION_CRAFTING);
            bl2 = cbg2 instanceof cgf && !((cgf)cbg2).akj;
        }
        int n = bl ? DfRoa64CraftingBatch.count(kor2) : 1;
        float f4 = DfRoa64CraftingBatch.duration(f, aax2.rn(), f3, bl2, n);
        if (bl && traces++ < 24) {
            dkh.c((int)3, (String)"Roa64CraftingBatch", (String)("Timer " + kor2.getName() + " old=" + f + " native=" + f4 + " executions=" + n + " portable=" + bl2));
        }
        return f4;
    }

    static float duration(float f, float f2, float f3, boolean bl, int n) {
        return f / f2 * f3 * 0.125f * (bl ? 5.0f : 1.0f) * (float)n;
    }

    static String key(String string, String string2) {
        return (string + "\t" + string2).toLowerCase(Locale.ROOT);
    }
}

