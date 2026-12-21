// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import spenefett.gamelogic.framework.clientcontrol.lawlesstilemanager.SFLawLessTilesConfig;
import spenefett.gamelogic.framework.object.chat.SFChatEntryConfig;
import spenefett.util.SFListItemTree$TreeTypes;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.quest.SFQuestTarget;

public class hsj {
    public static final String ixe = "new_gm";
    public static final String ixf = "new_char";
    public static final String ixg = "all";
    private static final int ixh = 0;
    private static final int ixi = 1;
    private static final int ixj = 2;
    private static final int ixk = 3;
    private static final int ixl = 4;
    private static final int ixm = 5;
    private static final int ixn = 6;
    private static dux[] ixo = new dux[7];
    private static Map ixp = null;
    private static Map alw = null;
    private static Map ixq = null;
    private static Map ixr = null;
    private static Map ixs = null;
    private static Map hEG = null;
    private static Map ixt = null;
    private static Map ixu = null;
    private static Map ixv = null;
    private static Map ixw = null;
    private static Map ixx = null;
    private static Map ixy = null;
    private static Map ixz = null;
    private static Map ixA = null;
    private static Map ixB = null;
    private static Map ixC = null;
    private static Map avm = null;
    private static Map alS = null;
    private static Map ixD = null;
    private static Map WD = null;
    private static Map ixE = null;
    private static Map ixF = null;
    private static Map ixG = null;
    private static List bsb = null;
    private static Map cHv = null;
    private static Map ixH = null;
    private static Map[] ixI = null;
    private static Map hKA = null;
    private static Map hKB = null;
    private static Map ixJ = null;
    private static Map ixK = null;
    private static Map ixL = null;
    private static Map ixM = null;
    private static Map ixN = null;
    private static Map ixO = null;
    private static Map ixP = null;
    private static Map ixQ = null;
    private static Map ixR = null;
    private static Map ixS = null;
    private static SFChatEntryConfig ixT = null;
    public static hbw ixU = null;
    public static List ixV = null;
    private static Map ixW = null;
    private static Map ixX = null;
    private static Map ixY = null;
    private static Map ixZ = null;
    private static Map iya = null;
    private static Map JN = null;
    private static Map iyb = null;
    private static egi iyc = null;
    private static Map iyd = null;
    private static Map iye = null;
    private static Map iyf = null;
    private static Map iyg = null;
    private static Set iyh = null;
    private static Map iyi = null;
    private static Map iyj = null;
    private static Map iyk = null;
    private static SortedMap lJN = null;
    private static SortedMap lJO = null;
    private static Map iyl = null;
    private static Map iym = null;
    private static SFQuestTarget iyn = null;
    private static SFLawLessTilesConfig fYs = null;
    private static final hsj iyo = new hsj();

    public static void aCj() {
        iyc.aCj();
    }

    private hsj() {
        hsj.ixo[0] = new dux(SFListItemTree$TreeTypes.ACTION_TREE, true);
        hsj.ixo[1] = new dux(SFListItemTree$TreeTypes.EFFECT_TREE, true);
        hsj.ixo[2] = new dux(SFListItemTree$TreeTypes.FUNCTION_TREE, true);
        hsj.ixo[3] = new dux(SFListItemTree$TreeTypes.OBJECT_TREE, true);
        hsj.ixo[4] = new dux(SFListItemTree$TreeTypes.RESOURCE_TREE, true);
        hsj.ixo[5] = new dux(SFListItemTree$TreeTypes.SKILL_TREE, true);
        hsj.ixo[6] = new dux(SFListItemTree$TreeTypes.SKILL_LAYOUT_TREE, true);
        ixp = kvs.cgz();
        alw = kvs.cgz();
        ixq = kvs.cgz();
        ixr = kvs.cgz();
        ixs = kvs.cgz();
        hEG = kvs.cgz();
        ixt = kvs.cgz();
        ixu = kvs.cgz();
        ixv = kvs.cgz();
        ixw = kvs.cgz();
        ixx = kvs.cgz();
        ixy = kvs.cgz();
        ixz = kvs.cgz();
        ixA = kvs.cgz();
        ixB = kvs.cgz();
        ixC = kvs.cgz();
        avm = kvs.cgz();
        alS = kvs.cgz();
        ixD = kvs.cgz();
        WD = kvs.cgz();
        ixE = kvs.cgz();
        ixF = kvs.cgz();
        ixG = kvs.cgz();
        azx azx2 = azx.Hp();
        bsb = azx2.Hr();
        cHv = kvs.cgz();
        ixH = kvs.cgz();
        ixI = new Map[18];
        int n2 = ixI.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            hsj.ixI[i2] = kvs.cgz();
        }
        hKA = kvs.cgz();
        hKB = kvs.cgz();
        ixJ = kvs.cgz();
        ixK = kvs.cgz();
        ixL = kvs.cgz();
        ixM = kvs.cgz();
        ixN = kvs.cgz();
        ixO = kvs.cgz();
        ixP = kvs.cgz();
        ixQ = kvs.cgz();
        ixR = kvs.cgz();
        ixS = kvs.cgz();
        ixW = kvs.cgz();
        ixT = new SFChatEntryConfig();
        ixU = new hbw();
        ixV = kvs.cgy();
        ixX = kvs.cgz();
        ixY = kvs.cgz();
        ixZ = kvs.cgz();
        iya = kvs.cgz();
        JN = kvs.cgz();
        iyb = kvs.cgz();
        fYs = new SFLawLessTilesConfig();
        iyc = new egi();
        iyd = kvs.cgz();
        iye = kvs.cgz();
        iyf = kvs.cgz();
        iyg = kvs.cgz();
        iyh = kvs.cgA();
        iyi = kvs.cgz();
        iyj = kvs.cgz();
        iyk = kvs.cgz();
        lJN = kvs.cgG();
        lJO = kvs.cgG();
        iyn = new SFQuestTarget();
        iyl = kvs.cgz();
        iym = kvs.cgz();
    }

    public static dux bvF() {
        return ixo[0];
    }

    public static dux bvG() {
        return ixo[1];
    }

    public static dux bvH() {
        return ixo[2];
    }

    public static dux bvI() {
        return ixo[3];
    }

    public static dux bvJ() {
        return ixo[4];
    }

    public static dux bvK() {
        return ixo[5];
    }

    public static dux bvL() {
        return ixo[6];
    }

    public static Map bvM() {
        return ixp;
    }

    public static Map bvN() {
        return alw;
    }

    public static Map bvO() {
        return ixq;
    }

    public static Map bvP() {
        return ixr;
    }

    public static Map bvQ() {
        return ixs;
    }

    public static Map bvR() {
        return hEG;
    }

    public static Map bvS() {
        return ixt;
    }

    public static Map bvT() {
        return ixC;
    }

    public static Map bvU() {
        return avm;
    }

    public static Map bvV() {
        return alS;
    }

    public static Map bvW() {
        return iyl;
    }

    public static Map bvX() {
        return iym;
    }

    public static Map bvY() {
        return ixD;
    }

    public static Map bvZ() {
        return WD;
    }

    public static Map bwa() {
        return ixE;
    }

    public static Map bwb() {
        return ixF;
    }

    public static Map bwc() {
        return ixG;
    }

    public static List Hr() {
        return bsb;
    }

    public static Map bwd() {
        return cHv;
    }

    public static Map bwe() {
        return ixH;
    }

    public static Map[] bwf() {
        return ixI;
    }

    public static Map AL(int n2) {
        int n3 = lft.Jy(n2);
        if (n3 < 0 || n3 >= ixI.length) {
            return null;
        }
        if (ixI[n3] == null) {
            return null;
        }
        return ixI[n3];
    }

    public static Map bwg() {
        return hKA;
    }

    public static Map bwh() {
        return hKB;
    }

    public static Map bwi() {
        return ixJ;
    }

    public static Map bwj() {
        return ixK;
    }

    public static Map bwk() {
        return ixL;
    }

    public static Map bwl() {
        return ixM;
    }

    public static Map bwm() {
        return ixN;
    }

    public static Map bwn() {
        return ixO;
    }

    public static Map bwo() {
        return ixP;
    }

    public static Map bwp() {
        return ixQ;
    }

    public static Map bwq() {
        return ixR;
    }

    public static Map bwr() {
        return ixS;
    }

    public static Map bws() {
        return ixW;
    }

    public static SFChatEntryConfig bwt() {
        return ixT;
    }

    public static Map bwu() {
        return ixX;
    }

    public static Map bwv() {
        return ixY;
    }

    public static Map bww() {
        return ixZ;
    }

    public static amb AM(int n2) {
        return (amb)((Object)ixo[4].pi(n2));
    }

    public static gau AN(int n2) {
        return (gau)((Object)ixo[5].pi(n2));
    }

    public static Map bwx() {
        return ixu;
    }

    public static Map bwy() {
        return iyd;
    }

    public static Map bwz() {
        return ixw;
    }

    public static Map bwA() {
        return ixv;
    }

    public static Map bwB() {
        return iya;
    }

    public static Map bwC() {
        return JN;
    }

    public static String ch(SFVector3 sFVector3) {
        o o2 = hip.bX(sFVector3);
        ezr ezr2 = hsj.k(o2);
        return ezr2.getDisplayName();
    }

    public static ezr k(o o2) {
        String string = hip.i(o2);
        String string2 = (String)JN.get(hip.i(o2).toLowerCase());
        ezr ezr2 = new ezr();
        ezr2.setDisplayName(string2);
        ezr2.d(o2);
        return ezr2;
    }

    public static Map bwD() {
        return iyb;
    }

    public static hek mD(String string) {
        for (hek hek2 : hEG.values()) {
            if (!hek2.Name.equalsIgnoreCase(string)) continue;
            return hek2;
        }
        return null;
    }

    public static egi bwE() {
        return iyc;
    }

    public static Map bwF() {
        return iye;
    }

    public static Map bwG() {
        return iyf;
    }

    public static Map bwH() {
        return iyg;
    }

    public static Set bwI() {
        return iyh;
    }

    public static Map bwJ() {
        return iyi;
    }

    public static final Map bwK() {
        return ixx;
    }

    public static Map bwL() {
        return iyj;
    }

    public static Map bwM() {
        return lJN;
    }

    public static Map cwo() {
        return lJO;
    }

    public static Map bwN() {
        return iyk;
    }

    public static final Map bwO() {
        return ixy;
    }

    public static final Map bwP() {
        return ixz;
    }

    public static final Map bwQ() {
        return ixA;
    }

    public static SFQuestTarget bwR() {
        return iyn;
    }

    public static SFLawLessTilesConfig cwG() {
        return fYs;
    }

    public static final Map bwS() {
        return ixB;
    }
}

