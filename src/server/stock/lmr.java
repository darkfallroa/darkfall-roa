// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;

public class lmr {
    public static int lnE;
    public static int lnF;
    public static int lnG;
    public static int lnH;
    public static int lnI;
    public static int lnJ;
    public static int lnK;
    public static int lnL;
    public static int lnM;
    public static int lnN;
    public static int lnO;
    public static int lnP;
    public static int lnQ;
    public static int lnR;
    public static int lnS;
    public static int lnT;
    public static int lnU;
    public static int lnV;
    public static int lnW;
    public static int lnX;
    public static int lnY;
    public static int lnZ;
    public static int loa;
    public static int lob;
    public static int loc;
    public static int lod;
    public static int loe;
    public static int lof;
    public static int log;
    public static int loh;
    private static dux Oz;

    private lmr() {
    }

    public static final void iu() {
        lnE = lmr.rQ("f_Gank Creature");
        lnF = lmr.rQ("f_Perform Advanced Effect");
        lnG = lmr.rQ("f_Revive Creature");
        lnH = lmr.rQ("f_Start Area Infinite Effect");
        lnI = lmr.rQ("f_Start AreaInstantEffect");
        lnJ = lmr.rQ("f_Start Area Timed Effect");
        lnK = lmr.rQ("f_Start FlameThrower Effect");
        lnL = lmr.rQ("f_Start LineInstantEffect");
        lnM = lmr.rQ("f_Trigger GuardTower");
        lnN = lmr.rQ("f_Remove InventoryItem");
        lnO = lmr.rQ("f_Use Object");
        lnP = lmr.rQ("f_Change Visual Feature");
        lnQ = lmr.rQ("f_Create Construct");
        lnR = lmr.rQ("f_Create Corpse");
        lnS = lmr.rQ("f_Create Equipment");
        lnT = lmr.rQ("f_Create Resource");
        lnU = lmr.rQ("f_Create Skill");
        lnV = lmr.rQ("f_Resource Functions");
        lnW = lmr.rQ("f_Spawn Resource Mesh");
        lnX = lmr.rQ("f_Start Area Pickup Spawner");
        lnY = lmr.rQ("f_Start Monster Session");
        lnZ = lmr.rQ("f_Start Player Session");
        loa = lmr.rQ("f_Start Wildlife Session");
        lob = lmr.rQ("f_Play Monster");
        loc = lmr.rQ("f_Recall of Player");
        lod = lmr.rQ("f_Set GodMode of Player");
        loe = lmr.rQ("f_Set Player Access Level");
        lof = lmr.rQ("f_Summon Player");
        log = lmr.rQ("f_Teleport to Player");
        loh = lmr.rQ("f_Teleport to Position");
    }

    private static int rQ(String string) {
        assert (string != null);
        int n2 = Oz.getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFFunctionConstants", "getFunctionType() FunctionName '" + string + "' is invalid.");
            assert (false);
            return -1;
        }
        return n2;
    }

    public static String[] cnB() {
        ArrayList arrayList = kvs.cgy();
        lmr.a(Oz.awh(), arrayList);
        return arrayList.toArray(new String[arrayList.size()]);
    }

    private static void a(fcv fcv2, List list) {
        fcv fcv3 = Oz.d(fcv2);
        while (fcv3 != null) {
            list.add(fcv3.getName());
            lmr.a(fcv3, list);
            fcv3 = Oz.e(fcv3);
        }
    }

    static {
        Oz = hsj.bvH();
    }
}

